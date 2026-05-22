package com.beybladeX.app.data

import android.app.Application
import android.content.Context
import android.util.Log
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import kotlinx.coroutines.flow.Flow
import androidx.room.withTransaction
import java.io.InputStreamReader

class BeyRepository(private val app: Application) {
    private val db = AppDatabase.getInstance(app)
    private val partDao = db.beyPartDao()
    private val ownedDao = db.ownedPartDao()
    private val beyDao = db.beybladeDao()
    private val prefs = app.getSharedPreferences("beyx_prefs", Context.MODE_PRIVATE)
    private val scraper = WikiScraper()
    private val brewScraper = BeyBrewScraper()

    companion object {
        // Bump this whenever the data source or ID format changes to force a full re-sync
        private const val CATALOG_SOURCE_VERSION = 18
        private const val PREF_LAST_SYNC_TIME   = "last_wiki_sync_time"
        private const val DAILY_SYNC_INTERVAL_MS = 24 * 60 * 60 * 1000L // 24 hours

        /**
         * Known reskin / alternative names for parts whose wiki name differs from the
         * commercial name. Used only for parts NOT already covered by the wiki's AKA field.
         * Key   = wiki path ID (e.g. "Blade_-_TyrannoBeat")
         * Value = comma-separated list of alternative names
         *
         * NOTE: most Hasbro names are now scraped automatically from the wiki AKA field.
         * Add entries here only for regional/promo names not present on the wiki.
         */
        val KNOWN_ALIASES = mapOf<String, String>(
            // Example: "Blade_-_SomeName" to "RegionalName1,RegionalName2",
        )

        // Wiki uses slightly different names than BeyBrew for a handful of blades.
        // Keys and values are already normalized (lowercase, alphanumeric only).
        private val BLADE_ALIASES = mapOf(
            "croccrunch"                  to "crococrunch",      // wiki: CrocCrunch / BeyBrew: CROCOCRUNCH
            "lightningldragorapidhittype" to "lightningldrago",  // variant suffix
            "lightningldragouppertype"    to "lightningldrago",  // variant suffix
        )
        private val MAIN_BLADE_ALIASES = mapOf(
            "fort"    to "gfortress",  // wiki: Main Blade - Fort    / BeyBrew: GFORTRESS
            "wriggle" to "bblitz",     // wiki: Main Blade - Wriggle / BeyBrew: BBLITZ
        )
    }

    // ── Catalog ────────────────────────────────────────────────────────────────

    fun getAllParts(): Flow<List<BeyPart>> = partDao.getAll()
    fun getPartsByType(type: PartType): Flow<List<BeyPart>> = partDao.getByType(type)
    suspend fun getPartById(id: String): BeyPart? = partDao.getById(id)

    fun isCatalogEmpty(): Boolean = !prefs.getBoolean("initial_load_done", false)

    fun needsResync(): Boolean =
        prefs.getInt("catalog_source_version", 0) != CATALOG_SOURCE_VERSION

    /** True when the last successful wiki sync was more than 24 hours ago (or never). */
    fun needsDailyResync(): Boolean {
        val last = prefs.getLong(PREF_LAST_SYNC_TIME, 0L)
        return System.currentTimeMillis() - last > DAILY_SYNC_INTERVAL_MS
    }

    /**
     * Lightweight pre-check before a full re-sync: queries only the last-revision
     * timestamps of the three wiki list pages (~2 KB). Returns true if any page
     * changed since the last sync, or if the check itself fails.
     */
    suspend fun hasRemoteChanges(): Boolean =
        scraper.checkWikiChanges(prefs.getLong(PREF_LAST_SYNC_TIME, 0L))

    /**
     * Loads the initial catalog from the local assets JSON file.
     * This ensures the app is never empty on first launch.
     */
    suspend fun loadInitialCatalog() {
        if (!isCatalogEmpty()) return
        
        try {
            val inputStream = app.assets.open("initial_catalog.json")
            val reader = InputStreamReader(inputStream)
            val type = object : TypeToken<List<BeyPart>>() {}.type
            val parts: List<BeyPart> = Gson().fromJson(reader, type)
            
            if (parts.isNotEmpty()) {
                partDao.insertAll(parts)
                prefs.edit().putBoolean("initial_load_done", true).apply()
                Log.d("BeyRepository", "Initial catalog loaded from assets: ${parts.size} parts")
            }
        } catch (e: Exception) {
            Log.e("BeyRepository", "Error loading initial catalog: ${e.message}")
        }
    }

    /**
     * Fetches the full catalog from the Wiki and replaces all existing catalog data.
     * Always wipes first so stale entries from previous sources are removed.
     * BeyBrew (official TT data) is used to:
     *  - supplement wiki parts that have all-zero stats
     *  - add ratchets not yet on the wiki (e.g. 7-60)
     */
    suspend fun loadCatalogFromWiki() {
        val wikiParts = scraper.fetchAllParts()

        // BeyBrew is the authoritative stats source — always available (has static fallback)
        val brewData = brewScraper.fetchBrewData()
        Log.d("BeyRepo", "BrewData: bits=${brewData.bits.size} ratchets=${brewData.ratchets.size} blades=${brewData.blades.size} mainBlades=${brewData.mainBlades.size}")

        val parts = mergeWithBrew(wikiParts, brewData)
            .map { part -> KNOWN_ALIASES[part.id]?.let { part.copy(aliases = it) } ?: part }

        if (parts.isNotEmpty()) {
            // Safety check: if the new list is suspiciously small compared to the historical
            // maximum (< 80%), abort rather than prune a large portion of the DB.
            // Use the stored high-water mark so the baseline doesn't degrade after a bad sync.
            val existingCount = partDao.count()
            val highWater = maxOf(
                prefs.getInt("catalog_high_water", 0),
                existingCount,
            )
            val minExpected = (highWater * 0.8).toInt()
            if (highWater > 50 && parts.size < minExpected) {
                throw Exception(
                    "Aggiornamento incompleto: scaricati solo ${parts.size} pezzi su ~$highWater attesi. " +
                    "Riprova tenendo l'app aperta."
                )
            }

            // Atomic: write all-or-nothing so a mid-sync app close never leaves a partial DB
            db.withTransaction {
                partDao.insertAll(parts)
                partDao.pruneUnowned(parts.map { it.id })
            }
            prefs.edit()
                .putBoolean("wiki_loaded", true)
                .putBoolean("initial_load_done", true)
                .putInt("catalog_source_version", CATALOG_SOURCE_VERSION)
                .putLong(PREF_LAST_SYNC_TIME, System.currentTimeMillis())
                .putInt("catalog_high_water", maxOf(prefs.getInt("catalog_high_water", 0), parts.size))
                .apply()
        } else {
            throw Exception("Nessun pezzo trovato sulla Wiki. Controlla la connessione.")
        }
    }

    suspend fun refreshCatalogFromWiki() = loadCatalogFromWiki()

    // ── BeyBrew merge ──────────────────────────────────────────────────────────

    /**
     * Merges wiki parts with BeyBrew (official TT) data:
     *  1. For wiki parts with all-zero stats: fills stats from BeyBrew.
     *  2. Appends ratchets that exist in BeyBrew but have no wiki page.
     */
    private fun mergeWithBrew(
        wikiParts: List<BeyPart>,
        brew: BeyBrewScraper.BrewData,
    ): List<BeyPart> {
        val wikiIdSet = wikiParts.map { it.id }.toSet()

        fun norm(s: String) = s.replace(Regex("[^a-zA-Z0-9]"), "").lowercase()

        // 1. Apply BeyBrew stats — BeyBrew (official TT app data) is the authoritative
        //    stats source. Wiki stats are kept only as a last resort when BeyBrew has no match.
        val enriched = wikiParts.map { part ->
            // Extract the part name from the wiki ID (e.g. "Ratchet_-_7-60" → "7-60")
            val nameKey = part.id.substringAfter("_-_")
            val normKey = norm(nameKey)

            val brewStats = when (part.type) {
                PartType.RATCHET -> {
                    val match = brew.ratchets[normKey]
                    if (match == null) Log.w("BeyRepo", "RATCHET no match: ${part.id}  normKey=$normKey  available=${brew.ratchets.keys.take(5)}")
                    match
                }
                PartType.BIT, PartType.RATCHET_INTEGRATED_BIT -> brew.bits[normKey]
                PartType.MAIN_BLADE  -> brew.mainBlades[normKey]
                    ?: brew.mainBlades[MAIN_BLADE_ALIASES[normKey]]
                PartType.METAL_BLADE -> brew.metalBlades[normKey]
                // Over/Assist blades: BeyBrew uses single-letter keys (B=Break, A=Assault…)
                // Try full normKey first, then fall back to first letter.
                PartType.OVER_BLADE   -> brew.overBlades[normKey]
                    ?: brew.overBlades[normKey.first().toString()]
                PartType.ASSIST_BLADE -> brew.assistBlades[normKey]
                    ?: brew.assistBlades[normKey.first().toString()]
                // Standard blades: BeyBrew often uses CreatureAttribute order while the wiki
                // uses Attribute_Creature. Try direct match, then known alias, then word-order swap.
                PartType.BLADE, PartType.RATCHET_INTEGRATED_BLADE -> {
                    brew.blades[normKey]
                        ?: brew.blades[BLADE_ALIASES[normKey]]
                        ?: run {
                            val words = nameKey.split("_").filter { it.isNotBlank() }
                            when (words.size) {
                                2    -> brew.blades[norm(words[1] + words[0])]
                                3    -> listOf(
                                            norm(words[1] + words[0] + words[2]),
                                            norm(words[2] + words[0] + words[1]),
                                            norm(words[0] + words[2] + words[1]),
                                        ).firstNotNullOfOrNull { brew.blades[it] }
                                else -> null
                            }
                        }
                }
                else -> null
            } ?: return@map part

            val isBit = part.type == PartType.BIT || part.type == PartType.RATCHET_INTEGRATED_BIT
            part.copy(
                attack          = brewStats.attack,
                defense         = brewStats.defense,
                stamina         = brewStats.stamina,
                balance         = if (isBit) brewStats.dash  else part.balance,
                burstResistance = if (isBit) brewStats.burst else part.burstResistance,
            ).also { Log.d("BeyRepository", "BeyBrew stats applied: ${part.id}") }
        }

        // 2. Add ratchets present in BeyBrew but absent from the wiki
        val missingRatchets = brew.ratchetParts
            .filter { "Ratchet_-_${it.enName}" !in wikiIdSet }
            .map { rp ->
                val system = when {
                    "cx" in rp.tags -> "Custom Line"
                    "ux" in rp.tags -> "Unique Line"
                    else            -> "Basic Line"
                }
                BeyPart(
                    id          = "Ratchet_-_${rp.enName}",
                    name        = rp.enName,
                    type        = PartType.RATCHET,
                    spinDirection = rp.spinDirection,
                    attack      = rp.stats.attack,
                    defense     = rp.stats.defense,
                    stamina     = rp.stats.stamina,
                    system      = system,
                    description = when {
                        rp.stats.defense >= rp.stats.attack && rp.stats.defense >= rp.stats.stamina -> "Defense"
                        rp.stats.stamina >= rp.stats.attack && rp.stats.stamina >= rp.stats.defense -> "Stamina"
                        else -> "Attack"
                    },
                ).also { Log.d("BeyRepository", "BeyBrew new ratchet: ${rp.enName}") }
            }

        if (missingRatchets.isNotEmpty()) {
            Log.d("BeyRepository", "BeyBrew added ${missingRatchets.size} missing ratchets")
        }
        return enriched + missingRatchets
    }

    // ── Owned parts ────────────────────────────────────────────────────────────

    fun getOwnedParts(): Flow<List<OwnedPartDetail>> = ownedDao.getOwnedWithDetails()
    fun getOwnedIds(): Flow<List<String>> = ownedDao.getOwnedIds()

    suspend fun addOwnedPart(partId: String) {
        val existing = ownedDao.getOwned(partId)
        ownedDao.upsert(OwnedPart(partId, (existing?.quantity ?: 0) + 1))
    }

    suspend fun removeOwnedPart(partId: String) {
        val existing = ownedDao.getOwned(partId) ?: return
        if (existing.quantity <= 1) ownedDao.delete(existing)
        else ownedDao.upsert(existing.copy(quantity = existing.quantity - 1))
    }

    suspend fun deleteOwnedPart(partId: String) {
        val existing = ownedDao.getOwned(partId) ?: return
        ownedDao.delete(existing)
    }

    // ── Beyblades ──────────────────────────────────────────────────────────────

    fun getAllBeyblades(): Flow<List<Beyblade>> = beyDao.getAll()
    suspend fun getBeyById(id: Long): Beyblade? = beyDao.getById(id)
    suspend fun saveBey(bey: Beyblade) = beyDao.insert(bey)
    suspend fun deleteBey(bey: Beyblade) = beyDao.delete(bey)

    fun buildBeyblade(
        name: String,
        blade: BeyPart,
        ratchet: BeyPart?     = null,  // null for Ratchet-Integrated-Blade combos
        bit: BeyPart?         = null,  // null for Ratchet-Integrated-Bit combos
        isCx: Boolean         = false,
        assistBlade: BeyPart? = null,
        lockChip: BeyPart?    = null,
        overBlade: BeyPart?   = null,  // Metal Blade CX only
    ): Beyblade {
        val parts = listOfNotNull(blade, ratchet, bit, assistBlade, lockChip, overBlade)
        return Beyblade(
            name = name,
            isCx = isCx,
            bladeId = blade.id,
            assistBladeId = assistBlade?.id,
            overBladeId = overBlade?.id,
            lockChipId = lockChip?.id,
            ratchetId = ratchet?.id,
            bitId = bit?.id,
            totalAttack = parts.sumOf { it.attack },
            totalDefense = parts.sumOf { it.defense },
            totalStamina = parts.sumOf { it.stamina },
            totalBalance = parts.sumOf { it.balance },
            totalBurstResistance = parts.sumOf { it.burstResistance },
            totalWeight = parts.map { it.weight }.sum()
        )
    }

    // ── Decks ──────────────────────────────────────────────────────────────────

    fun getAllDecks(): Flow<List<Deck>> = db.deckDao().getAll()
    suspend fun getDeckById(id: Long): Deck? = db.deckDao().getById(id)
    suspend fun saveDeck(deck: Deck): Long = db.deckDao().insert(deck)
    suspend fun deleteDeck(deck: Deck) = db.deckDao().delete(deck)
}
