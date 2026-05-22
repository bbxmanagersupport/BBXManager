package com.beybladeX.app.data

import android.util.Log
import com.google.gson.JsonObject
import com.google.gson.JsonParser
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.Request
import java.util.concurrent.TimeUnit

/**
 * Fetches Beyblade X part stats from the official Takara-Tomy app data
 * via beybrew's GitHub mirror of MasterData.json.
 *
 * Used to:
 *  1. Supplement wiki parts that have all-zero stats.
 *  2. Add ratchets (and future parts) that exist in official data but
 *     don't have a wiki page yet (e.g. the 7-60 ratchet).
 */
class BeyBrewScraper {

    private val client = OkHttpClient.Builder()
        .connectTimeout(30, TimeUnit.SECONDS)
        .readTimeout(90, TimeUnit.SECONDS)
        .addInterceptor { chain ->
            val req = chain.request().newBuilder()
                .header("User-Agent", "BeybladeXApp/1.0 (Android; catalog sync)")
                .build()
            chain.proceed(req)
        }
        .build()

    companion object {
        private const val TAG = "BeyBrewScraper"
        private const val MASTER_DATA_URL =
            "https://raw.githubusercontent.com/yujinyuz/beybrew/main/MasterData.json"

        /**
         * Maps normalized full English bit names (as used by the wiki) to their
         * normalized abbreviations (as used in MasterData.json en_name).
         * Sourced from beybladebrew.com/parts — format: "Full Name (ABBREV)".
         */
        val BIT_FULL_TO_ABBREV = mapOf(
            "flat"        to "f",
            "needle"      to "n",
            "ball"        to "b",
            "taper"       to "t",
            "point"       to "p",
            "orb"         to "o",
            "dot"         to "d",
            "spike"       to "s",
            "rush"        to "r",
            "wedge"       to "w",
            "accel"       to "a",
            "cyclone"     to "c",
            "elevate"     to "e",
            "glide"       to "g",
            "hexa"        to "h",
            "ignition"    to "i",
            "jolt"        to "j",
            "kick"        to "k",
            "level"       to "l",
            "merge"       to "m",
            "vortex"      to "v",
            "yield"       to "y",
            "unite"       to "u",
            "quake"       to "q",
            "zap"         to "z",
            "lowflat"     to "lf",
            "gearflat"    to "gf",
            "gearball"    to "gb",
            "gearneedle"  to "gn",
            "gearpoint"   to "gp",
            "gearrush"    to "gr",
            "gearunite"   to "gu",
            "highneedle"  to "hn",
            "hightaper"   to "ht",
            "loworb"      to "lo",
            "lowrush"     to "lr",
            "wallwedge"   to "ww",
            "wallball"    to "wb",
            "freeball"    to "fb",
            "discball"    to "db",
            "transpoint"  to "tp",
            "transkick"   to "tk",
            "underflat"   to "uf",
            "underneedle" to "un",
            "rubberaccel" to "ra",
            "metalneedle" to "mn",
            "boundspike"  to "bs",
            "turbo"       to "tr",
            "operate"     to "op",
            // Spelling aliases: wiki and BeyBrew use slightly different forms
            "diskball"    to "db",  // wiki: "Disk Ball"; app map had "discball"
            "yielding"    to "y",   // wiki: "Yielding"; same bit as "Yield" (Y)
        )

        /**
         * Bit stats compiled from beybladebrew.com/parts — always available, no network needed.
         * Key = normalized full name (same keys as BIT_FULL_TO_ABBREV).
         * Format: BrewStats(attack, defense, stamina, dash/X-Dash, burst/BurstResistance).
         */
        private val STATIC_BIT_STATS by lazy {
            mapOf(
                // atk  def  sta  dash burst
                "flat"        to BrewStats( 40,  15,  10,  35,  80),
                "needle"      to BrewStats( 10,  50,  30,  10,  30),
                "ball"        to BrewStats( 15,  25,  50,  10,  30),
                "taper"       to BrewStats( 35,  20,  20,  25,  80),
                "point"       to BrewStats( 25,  25,  25,  25,  80),
                "orb"         to BrewStats( 10,  30,  50,  10,  30),
                "dot"         to BrewStats( 10,  55,  25,  10,  30),
                "spike"       to BrewStats( 10,  45,  35,  10,  30),
                "rush"        to BrewStats( 40,  10,  20,  30,  80),
                "wedge"       to BrewStats(  5,  55,  30,  10,  30),
                "accel"       to BrewStats( 40,  10,  10,  40,  80),
                "cyclone"     to BrewStats( 40,   5,  10,  45,  80),
                "elevate"     to BrewStats( 30,  15,  20,  35,  30),
                "glide"       to BrewStats( 20,  10,  55,  15,  30),
                "hexa"        to BrewStats( 30,  35,  20,  15,  80),
                "ignition"    to BrewStats( 50,  15,   5,  30,  80),
                "jolt"        to BrewStats( 35,  10,  15,  40,  80),
                "kick"        to BrewStats( 35,  25,  15,  25,  80),
                "level"       to BrewStats( 40,   5,  15,  40,  80),
                "merge"       to BrewStats( 50,  20,  10,  20,  80),
                "vortex"      to BrewStats( 45,  10,   5,  40,  80),
                "yield"       to BrewStats( 10,  15,  65,  10,  30),
                "unite"       to BrewStats( 25,  25,  30,  20,  80),
                "quake"       to BrewStats( 55,  15,   5,  25,  80),
                "zap"         to BrewStats( 30,  20,  15,  35,  80),
                "lowflat"     to BrewStats( 45,   5,  10,  40,  80),
                "gearflat"    to BrewStats( 50,   5,   5,  40,  80),
                "gearball"    to BrewStats( 10,  15,  45,  30,  30),
                "gearneedle"  to BrewStats( 20,  40,  10,  30,  30),
                "gearpoint"   to BrewStats( 30,  25,  15,  30,  80),
                "gearrush"    to BrewStats( 45,  10,  10,  35,  80),
                "gearunite"   to BrewStats( 30,  20,  20,  30,  80),
                "highneedle"  to BrewStats( 15,  55,  20,  10,  30),
                "hightaper"   to BrewStats( 30,  25,  20,  25,  80),
                "loworb"      to BrewStats(  5,  25,  55,  15,  30),
                "lowrush"     to BrewStats( 45,   5,  15,  35,  80),
                "wallwedge"   to BrewStats(  5,  60,  25,  10,  30),
                "wallball"    to BrewStats( 15,  30,  45,  10,  30),
                "freeball"    to BrewStats( 10,  25,  60,   5,  30),
                "discball"    to BrewStats( 15,  20,  55,  10,  30),
                "transpoint"  to BrewStats( 35,  25,  25,  15,  80),
                "transkick"   to BrewStats( 35,  30,  20,  15,  80),
                "underflat"   to BrewStats( 55,   5,   5,  35,  80),
                "underneedle" to BrewStats( 10,  60,  20,  10,  30),
                "rubberaccel" to BrewStats( 60,  17,   3,  20,  80),
                "metalneedle" to BrewStats(  8,  57,  30,   5,  30),
                "boundspike"  to BrewStats(  5,  60,  30,   5,  30),
                "turbo"       to BrewStats( 30,  30,  60,  10,  30),
                "operate"     to BrewStats( 50,  35,  10,  10,  30),
                // Spelling aliases (same stats as canonical entry)
                "diskball"    to BrewStats( 15,  20,  55,  10,  30),  // = discball / DB
                "yielding"    to BrewStats( 10,  15,  65,  10,  30),  // = yield / Y
            )
        }
    }

    data class BrewStats(
        val attack: Int,
        val defense: Int,
        val stamina: Int,
        val dash: Int = 0,
        val burst: Int = 0,
    )

    data class BrewPart(
        val enName: String,        // e.g. "7-60", "F", "DRANSWORD"
        val groupId: String,       // for deduplication across product variants
        val partType: String,      // "attack" | "defense" | "stamina" | "balance"
        val stats: BrewStats,
        val tags: List<String>,    // "bx" | "cx" | "ux" | …
        val spinDirection: SpinDirection = SpinDirection.RIGHT,
    )

    /**
     * @property bits        normalized abbreviation → stats  (e.g. "f", "gf", "bs")
     * @property ratchets    normalized name → stats           (e.g. "360", "480", "760")
     * @property blades      normalized name → stats           (e.g. "dransword")
     * @property mainBlades  normalized name → stats           (e.g. "arc", "blast")
     * @property overBlades  normalized abbrev → stats         (e.g. "b"=Break, "f"=Flow)
     * @property metalBlades normalized name → stats           (e.g. "blitz", "delta")
     * @property assistBlades normalized abbrev → stats        (e.g. "a"=Assault, "b"=Bumper)
     * @property ratchetParts  full list used to create missing-ratchet BeyPart entries
     */
    data class BrewData(
        val bits: Map<String, BrewStats>,
        val ratchets: Map<String, BrewStats>,
        val blades: Map<String, BrewStats>,
        val ratchetParts: List<BrewPart>,
        val mainBlades: Map<String, BrewStats> = emptyMap(),
        val overBlades: Map<String, BrewStats> = emptyMap(),
        val metalBlades: Map<String, BrewStats> = emptyMap(),
        val assistBlades: Map<String, BrewStats> = emptyMap(),
    )

    /**
     * Fetches and parses the MasterData.json. NEVER returns null:
     * if the network fetch fails, returns a BrewData containing the compiled-in
     * static bit stats (sufficient for all known Basic/Custom/Unique Line bits).
     */
    suspend fun fetchBrewData(): BrewData = withContext(Dispatchers.IO) {
        fun norm(s: String) = s.replace(Regex("[^a-zA-Z0-9]"), "").lowercase()

        // ── Step 1: build guaranteed-available bit map from static compiled data ───────────
        val bits = STATIC_BIT_STATS.toMutableMap()          // full-name keys guaranteed
        BIT_FULL_TO_ABBREV.forEach { (fullNorm, abbrevNorm) ->
            STATIC_BIT_STATS[fullNorm]?.let { stats -> bits[abbrevNorm] = stats }
        }                                                   // add abbreviation keys too

        // ── Step 2: try live fetch for ratchets, blades and stat updates ───────────────
        val rawBody = fetchRawJson()
        if (rawBody == null) {
            Log.w(TAG, "BeyBrew network unavailable — using static bit stats")
            return@withContext BrewData(bits = bits, ratchets = emptyMap(), blades = emptyMap(), ratchetParts = emptyList())
        }

        return@withContext try {
            // Outer wrapper: { "masterData": "<escaped-json-string>" }
            val outerObj = JsonParser.parseString(rawBody).asJsonObject
            val innerJsonStr = outerObj.get("masterData")?.asString
                ?: return@withContext BrewData(bits = bits, ratchets = emptyMap(), blades = emptyMap(), ratchetParts = emptyList())
            val data = JsonParser.parseString(innerJsonStr)
                .asJsonObject
                ?.getAsJsonObject("data")
                ?: return@withContext BrewData(bits = bits, ratchets = emptyMap(), blades = emptyMap(), ratchetParts = emptyList())

            val bitParts        = parseArray(data, "BeybladePartsBit")
            val bladeParts      = parseArray(data, "BeybladePartsBlade")
            val ratchetParts    = parseArray(data, "BeybladePartsRatchet")
            val mainBladeParts  = parseArray(data, "BeybladePartsMainBlade")
            val overBladeParts  = parseArray(data, "BeybladePartsOverBlade")
            val metalBladeParts = parseArray(data, "BeybladePartsMetalBlade")
            val assistBladeParts= parseArray(data, "BeybladePartsAssistBlade")

            Log.d(TAG, "BeyBrew live — bits:${bitParts.size} blades:${bladeParts.size} " +
                "ratchets:${ratchetParts.size} main:${mainBladeParts.size} " +
                "over:${overBladeParts.size} metal:${metalBladeParts.size} assist:${assistBladeParts.size}")

            // Override / supplement static bits with live network data
            bitParts.forEach { bp -> bits[norm(bp.enName)] = bp.stats }    // abbrev keys
            BIT_FULL_TO_ABBREV.forEach { (fullNorm, abbrevNorm) ->
                bits[abbrevNorm]?.let { stats -> bits[fullNorm] = stats }   // full-name keys
            }

            BrewData(
                bits         = bits,
                blades       = bladeParts.associate      { norm(it.enName) to it.stats },
                ratchets     = ratchetParts.associate    { norm(it.enName) to it.stats },
                ratchetParts = ratchetParts,
                mainBlades   = mainBladeParts.associate  { norm(it.enName) to it.stats },
                overBlades   = overBladeParts.associate  { norm(it.enName) to it.stats },
                metalBlades  = metalBladeParts.associate { norm(it.enName) to it.stats },
                assistBlades = assistBladeParts.associate{ norm(it.enName) to it.stats },
            )
        } catch (e: Exception) {
            Log.e(TAG, "BeyBrew parse error: ${e.message} — using static bit stats")
            BrewData(bits = bits, ratchets = emptyMap(), blades = emptyMap(), ratchetParts = emptyList())
        }
    }

    // ── Parsing ───────────────────────────────────────────────────────────────

    private fun parseArray(data: JsonObject, key: String): List<BrewPart> {
        val array = data.getAsJsonArray(key) ?: return emptyList()
        val seenGroups = mutableSetOf<String>()
        val result = mutableListOf<BrewPart>()

        for (elem in array) {
            try {
                val obj = elem.asJsonObject

                if (obj.get("invalid")?.takeIf { !it.isJsonNull }?.asBoolean == true)     continue
                if (obj.get("dummy_parts")?.takeIf { !it.isJsonNull }?.asBoolean == true) continue

                val enName = obj.get("en_name")?.takeIf { !it.isJsonNull }?.asString?.trim() ?: continue
                if (enName.isBlank() || enName == "■")          continue

                val groupId = obj.get("group_id")?.takeIf { !it.isJsonNull }?.asString?.trim()
                    ?.takeIf { it.isNotBlank() && it != "■" }
                    ?: enName

                val ds = obj.getAsJsonObject("defaultStatus") ?: continue
                val stats = BrewStats(
                    attack  = ds.get("attack")?.let  { runCatching { it.asDouble.toInt() }.getOrDefault(0) } ?: 0,
                    defense = ds.get("defense")?.let { runCatching { it.asDouble.toInt() }.getOrDefault(0) } ?: 0,
                    stamina = ds.get("stamina")?.let { runCatching { it.asDouble.toInt() }.getOrDefault(0) } ?: 0,
                    dash    = ds.get("dash")?.let    { runCatching { it.asDouble.toInt() }.getOrDefault(0) } ?: 0,
                    burst   = ds.get("burst")?.let   { runCatching { it.asDouble.toInt() }.getOrDefault(0) } ?: 0,
                )
                // Skip entries where all stats are 0 (incomplete/placeholder data)
                if (stats.attack == 0 && stats.defense == 0 && stats.stamina == 0) continue

                // One entry per group_id — take the first valid (non-zero) one
                if (!seenGroups.add(groupId)) continue

                val tags = obj.getAsJsonArray("tags")
                    ?.mapNotNull { it?.takeIf { e -> !e.isJsonNull }?.asString }
                    ?: emptyList()

                val partType = obj.get("type")?.takeIf { !it.isJsonNull }?.asString ?: ""

                val rotation = ds.get("rotation")?.takeIf { !it.isJsonNull }?.asString
                val spin = if (rotation == "left") SpinDirection.LEFT else SpinDirection.RIGHT

                result.add(BrewPart(enName, groupId, partType, stats, tags, spin))
            } catch (_: Exception) { /* skip malformed entries */ }
        }
        return result
    }

    private fun fetchRawJson(): String? {
        return try {
            val request = Request.Builder().url(MASTER_DATA_URL).build()
            client.newCall(request).execute().use { resp ->
                if (!resp.isSuccessful) {
                    Log.e(TAG, "HTTP ${resp.code} fetching MasterData.json")
                    null
                } else resp.body?.string()
            }
        } catch (e: Exception) {
            Log.e(TAG, "Network error: ${e.message}")
            null
        }
    }
}
