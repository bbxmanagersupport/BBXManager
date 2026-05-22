package com.beybladeX.app.data

import android.util.Log
import com.google.gson.JsonParser
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.Request
import java.util.concurrent.TimeUnit

/**
 * Fetches Beyblade X part data from beyblade.fandom.com via the MediaWiki REST API.
 *
 * Strategy:
 *  1. Parse three list pages (Basic / Custom / Unique Line) to collect unique
 *     wiki article paths and their corresponding PartType.
 *  2. Fetch each individual part article for its infobox data (name, stats, image, …).
 *
 * Sections per list page
 * ──────────────────────
 *  Basic Line   : Blades · Ratchets · Bits
 *  Custom Line  : Lock Chips · Metal Blades · Over Blades · Main Blades · Assist Blades
 *                 Ratchets · Bits · Ratchet Integrated Bits
 *  Unique Line  : Blades · Ratchet-Integrated Blades · Ratchets · Bits
 */
class WikiScraper {

    private val client = OkHttpClient.Builder()
        .connectTimeout(20, TimeUnit.SECONDS)
        .readTimeout(20, TimeUnit.SECONDS)
        .addInterceptor { chain ->
            val req = chain.request().newBuilder()
                .header("User-Agent", "BeybladeXApp/1.0 (Android; personal catalog)")
                .build()
            chain.proceed(req)
        }
        .build()

    companion object {
        private const val TAG = "WikiScraper"
        private const val FANDOM_API = "https://beyblade.fandom.com/api.php"

        private val LIST_PAGES = listOf(
            "List_of_Basic_Line_parts",
            "List_of_Custom_Line_parts",
            "List_of_Unique_Line_parts",
        )

        // Maps a lowercase fragment found in a section heading → PartType.
        // More-specific entries are listed first so "metal blades" matches before "blades".
        private val SECTION_TYPES = mapOf(
            "metal blades"               to PartType.METAL_BLADE,
            "over blades"                to PartType.OVER_BLADE,
            "main blades"                to PartType.MAIN_BLADE,
            "assist blades"              to PartType.ASSIST_BLADE,
            "ratchet integrated bits"    to PartType.RATCHET_INTEGRATED_BIT,
            "ratchet-integrated bits"    to PartType.RATCHET_INTEGRATED_BIT,
            "ratchet integrated blades"  to PartType.RATCHET_INTEGRATED_BLADE,
            "ratchet-integrated blades"  to PartType.RATCHET_INTEGRATED_BLADE,
            "lock chips"                 to PartType.LOCK_CHIP,
            "blades"                     to PartType.BLADE,
            "ratchets"                   to PartType.RATCHET,
            "bits"                       to PartType.BIT,
        )

        // Only collect links whose wiki path starts with a known part-page prefix.
        private val VALID_PREFIXES = listOf(
            "Blade_-_",
            "Ratchet_-_",
            "Bit_-_",
            "Lock_Chip_-_",
            "Metal_Blade_-_",
            "Over_Blade_-_",
            "Main_Blade_-_",
            "Assist_Blade_-_",
            "Ratchet_Integrated_Bit_-_",
            "Ratchet-Integrated_Blade_-_",
        )
    }

    // ── MediaWiki API helper ──────────────────────────────────────────────────

    /** Fetches a wiki page HTML, retrying up to [maxRetries] times on failure/timeout. */
    private fun fetchPageHtml(pageName: String, maxRetries: Int = 3): String? {
        val url = "$FANDOM_API?action=parse&page=$pageName&format=json&prop=text"
        repeat(maxRetries) { attempt ->
            try {
                val resp = client.newCall(Request.Builder().url(url).build()).execute()
                if (!resp.isSuccessful) { resp.close(); return null }  // 4xx/5xx → no point retrying
                val body = resp.use { it.body?.string() } ?: return null
                val html = JsonParser.parseString(body).asJsonObject
                    ?.getAsJsonObject("parse")
                    ?.getAsJsonObject("text")
                    ?.get("*")?.asString
                if (html != null) return html
            } catch (e: Exception) {
                Log.w(TAG, "Attempt ${attempt + 1}/$maxRetries failed for '$pageName': ${e.message}")
                if (attempt < maxRetries - 1) Thread.sleep(1_500L * (attempt + 1))
            }
        }
        Log.e(TAG, "All $maxRetries attempts failed for '$pageName'")
        return null
    }

    // ── Entry point ───────────────────────────────────────────────────────────

    suspend fun fetchAllParts(): List<BeyPart> = withContext(Dispatchers.IO) {
        // Phase 1: collect (wikiPath → PartType) from all three list pages, deduplicating
        val partTypes = linkedMapOf<String, PartType>()
        for (listPage in LIST_PAGES) {
            val html = fetchPageHtml(listPage) ?: continue
            Log.d(TAG, "Parsing list: $listPage  (${html.length} chars)")
            parseListPage(html, partTypes)
        }
        Log.d(TAG, "Unique parts to fetch: ${partTypes.size}")

        // Phase 2: fetch each individual part page and build BeyPart objects
        val parts = mutableListOf<BeyPart>()
        var done = 0
        for ((wikiPath, partType) in partTypes) {
            fetchPart(wikiPath, partType)
                ?.let { parts.add(it) }
                ?: Log.d(TAG, "Skipped: $wikiPath")
            done++
            if (done % 20 == 0) Log.d(TAG, "Progress: $done / ${partTypes.size}")
        }
        Log.d(TAG, "Done — ${parts.size} parts loaded")
        parts
    }

    // ── List page parsing ─────────────────────────────────────────────────────

    /**
     * Splits the list page HTML into <h2> sections, determines each section's PartType
     * from the heading, then collects non-redirect /wiki/ links matching a known prefix.
     */
    private fun parseListPage(html: String, out: MutableMap<String, PartType>) {
        val h2Regex   = Regex("<h2[^>]*>.*?</h2>", RegexOption.DOT_MATCHES_ALL)
        // Skip anchors tagged class="mw-redirect" (Hasbro name aliases → same page)
        val linkRegex = Regex("""<a(?![^>]*mw-redirect)[^>]*href="/wiki/([^"#]+)"[^>]*>""")

        val h2s = h2Regex.findAll(html).toList()
        for (i in h2s.indices) {
            val heading  = h2s[i].value.stripTags().lowercase()
            val partType = SECTION_TYPES.entries
                .firstOrNull { (k, _) -> heading.contains(k) }?.value ?: continue

            val start   = h2s[i].range.last + 1
            val end     = if (i + 1 < h2s.size) h2s[i + 1].range.first else html.length
            val section = html.substring(start, end)

            linkRegex.findAll(section).forEach { m ->
                val path = m.groupValues[1]
                if (VALID_PREFIXES.any { path.startsWith(it) } && !out.containsKey(path)) {
                    out[path] = partType
                }
            }
        }
    }

    // ── Individual part page parsing ──────────────────────────────────────────

    private fun fetchPart(wikiPath: String, partType: PartType): BeyPart? {
        val html = fetchPageHtml(wikiPath) ?: return null

        // Skip if Series field is present and is not Beyblade X
        val series = extractInfo(html, "Series")?.stripTags() ?: ""
        if (series.isNotBlank() && !series.contains("Beyblade X", ignoreCase = true)) return null

        // Name from infobox title
        val name = extractInfo(html, "Name")?.stripTags()?.trim()
            .takeIf { !it.isNullOrBlank() } ?: return null

        // For Bits, Over Blades and Assist Blades: look for abbreviation code
        val abbr = if (partType in setOf(
                PartType.BIT, PartType.RATCHET_INTEGRATED_BIT,
                PartType.OVER_BLADE, PartType.ASSIST_BLADE)) {
            // 1. "Also Known As" infobox field (data-source="AKA") — most reliable
            extractInfo(html, "AKA")?.stripTags()?.trim()?.takeIf { it.isNotBlank() }
            // 2. Dedicated infobox field (data-source="Abbreviation")
            ?: extractInfo(html, "Abbreviation")?.stripTags()?.trim()?.takeIf { it.isNotBlank() }
            // 3. "abbreviated as <ANY_TAG>CODE</ANY_TAG>" — handles <b>, <strong>, <span>…
            ?: Regex("""abbreviated\s+as\s*<[^>]*>([A-Z0-9]+)<""", RegexOption.IGNORE_CASE)
                .find(html)?.groupValues?.get(1)
            // 4. "abbreviated as CODE" — plain text, no surrounding tags
            ?: Regex("""abbreviated\s+as\s+([A-Z][A-Z0-9]{0,4})\b""", RegexOption.IGNORE_CASE)
                .find(html)?.groupValues?.get(1)
            // 5. Over Blade / Assist Blade: wiki has no abbreviation field → use first letter of name
            ?: if (partType == PartType.OVER_BLADE || partType == PartType.ASSIST_BLADE) {
                name.first().uppercase()
            } else null
        } else null
        val displayName = if (!abbr.isNullOrBlank()) "$name ($abbr)" else name

        // Image: href of the <a> wrapping the infobox figure → original full-size URL
        val imageUrl = Regex(
            """data-source="Image".*?<a[^>]+href="(https://static\.wikia\.nocookie\.net/[^"]+)"""",
            setOf(RegexOption.DOT_MATCHES_ALL, RegexOption.IGNORE_CASE)
        ).find(html)?.groupValues?.get(1)

        // Spin direction
        val spinText = extractInfo(html, "SpinDirection")?.stripTags() ?: ""
        val spinDir  = if ("left" in spinText.lowercase()) SpinDirection.LEFT else SpinDirection.RIGHT

        // Weight — first decimal number found (e.g. "34.6 grams (first mold)" → 34.6)
        val weightRaw = extractInfo(html, "Weight")?.stripTags() ?: ""
        val weight    = Regex("""([0-9]+[.,][0-9]+)""").find(weightRaw)
            ?.groupValues?.get(1)?.replace(",", ".")?.toFloatOrNull() ?: 0f

        // Type label (Attack / Defense / Stamina)
        val typeDesc = extractInfo(html, "Type")?.stripTags()?.trim() ?: ""

        // Japanese release date
        val releaseDateJp = extractInfo(html, "ReleaseJP")?.stripTags()?.trim()?.takeIf { it.isNotBlank() }

        // System / product line — normalize to the 3 canonical values
        val systemRaw = extractInfo(html, "System")?.stripTags() ?: ""
        val system = when {
            "Custom" in systemRaw -> "Custom Line"
            "Unique" in systemRaw -> "Unique Line"
            "Basic"  in systemRaw -> "Basic Line"
            else                  -> ""
        }

        // Stats — values are on <td data-source="…"> elements of the stats infobox table
        fun stat(src: String) = extractStat(html, src)?.stripTags()?.trim()?.toIntOrNull() ?: 0
        val attack          = stat("AttackStat")
        val defense         = stat("DefenseStat")
        val stamina         = stat("StaminaStat")
        val dash            = stat("DashStat")
        val burstResistance = stat("BurstResistanceStat")

        // For types where AKA is not already used as an abbreviation code, read it as an alias
        // (e.g. Blade pages have AKA = "Beat Tyranno (Hasbro)")
        val abbreviationTypes = setOf(
            PartType.BIT, PartType.RATCHET_INTEGRATED_BIT,
            PartType.OVER_BLADE, PartType.ASSIST_BLADE
        )
        // AKA field may contain multiple names separated by <br> tags.
        // Replace <br> with comma BEFORE stripping tags so names don't merge.
        val akaNames: List<String> = if (partType !in abbreviationTypes) {
            val raw = extractInfo(html, "AKA") ?: ""
            raw.replace(Regex("""<br\s*/?>""", RegexOption.IGNORE_CASE), ",")
                .stripTags()
                .split(",")
                .map { it.replace(Regex("""\s*\([^)]*\)"""), "").replace(Regex("""\[\d+\]"""), "").trim() }  // strip parenthetical qualifiers and footnote refs
                .filter { it.isNotBlank() }
                .distinct()
        } else emptyList()

        // Pick up "labeled as <b>NAME</b>" entries from the Products section,
        // but skip any that are already covered by an AKA entry (avoids duplicates).
        val labeledAsNames = Regex("""labeled as <b>([^<]+)</b>""", RegexOption.IGNORE_CASE)
            .findAll(html)
            .map { it.groupValues[1].trim().replace(Regex("""\s*\([^)]*\)"""), "").replace(Regex("""\[\d+\]"""), "").trim() }
            .filter { it.isNotBlank() }
            .toList()

        val filteredLabeledAs = labeledAsNames.filter { label ->
            val labelNorm = label.replace(Regex("[^a-zA-Z0-9]"), "").lowercase()
            akaNames.none { aka ->
                val akaNorm = aka.replace(Regex("[^a-zA-Z0-9]"), "").lowercase()
                akaNorm == labelNorm || akaNorm.startsWith(labelNorm)
            }
        }

        val nameNorm = displayName.replace(Regex("[^a-zA-Z0-9]"), "").lowercase()
        val aliases = (akaNames + filteredLabeledAs)
            .filter { it.replace(Regex("[^a-zA-Z0-9]"), "").lowercase() != nameNorm }
            .distinct()
            .joinToString(", ")
            .takeIf { it.isNotBlank() }

        // Products section: which sets include this part — split by TT vs Hasbro
        val prodSection = Regex("""id="Products".*?</h2>(.*?)(?:<h2|${'$'})""",
            setOf(RegexOption.DOT_MATCHES_ALL, RegexOption.IGNORE_CASE))
            .find(html)?.groupValues?.get(1)

        fun liItems(section: String): String? = Regex("""<li>(.*?)</li>""",
            setOf(RegexOption.DOT_MATCHES_ALL, RegexOption.IGNORE_CASE))
            .findAll(section)
            .map { m ->
                m.groupValues[1]
                    .replace(Regex("""<br\s*/?>""", RegexOption.IGNORE_CASE), " ")
                    .stripTags()
                    .replace(Regex("""\[\d+\]"""), "")
                    .replace(Regex("""\s+"""), " ")
                    .trim()
            }
            .filter { it.isNotBlank() }
            .distinct()
            .joinToString("\n")
            .takeIf { it.isNotBlank() }

        fun subSection(parentHtml: String, h3Keyword: String): String {
            val h3 = Regex("""<h3[^>]*>.*?$h3Keyword.*?</h3>""",
                setOf(RegexOption.DOT_MATCHES_ALL, RegexOption.IGNORE_CASE))
                .find(parentHtml) ?: return ""
            val start = h3.range.last + 1
            val end = Regex("""<h3""", RegexOption.IGNORE_CASE).find(parentHtml, start)
                ?.range?.first ?: parentHtml.length
            return parentHtml.substring(start, end)
        }

        val ttAvail     = prodSection?.let { liItems(subSection(it, "Takara")) }
        val hasbroAvail = prodSection?.let { liItems(subSection(it, "Hasbro")) }
        val availability = when {
            !ttAvail.isNullOrBlank() && !hasbroAvail.isNullOrBlank() -> "$ttAvail§$hasbroAvail"
            !ttAvail.isNullOrBlank()                                  -> ttAvail
            !hasbroAvail.isNullOrBlank()                              -> "§$hasbroAvail"
            else                                                      -> null
        }

        return BeyPart(
            id              = wikiPath,
            name            = displayName,
            type            = partType,
            spinDirection   = spinDir,
            attack          = attack,
            defense         = defense,
            stamina         = stamina,
            balance         = dash,
            burstResistance = burstResistance,
            weight          = weight,
            description     = typeDesc.ifBlank {
                when {
                    attack  >= defense && attack  >= stamina -> "Attack"
                    defense >= attack  && defense >= stamina -> "Defense"
                    else -> "Stamina"
                }
            },
            imageUrl        = imageUrl,
            system          = system,
            aliases         = aliases,
            releaseDateJp   = releaseDateJp,
            availability    = availability,
        )
    }

    // ── HTML helpers ──────────────────────────────────────────────────────────

    /**
     * Extracts the value of an infobox field identified by data-source="key".
     *
     * Handles two layouts found on Fandom part pages:
     *  - <h2 data-source="Name">VALUE</h2>  (infobox title)
     *  - <div data-source="Key">…<div class="pi-data-value">VALUE</div>…</div>
     */
    private fun extractInfo(html: String, key: String): String? {
        Regex("""<h2[^>]+data-source="$key"[^>]*>(.*?)</h2>""",
            setOf(RegexOption.DOT_MATCHES_ALL, RegexOption.IGNORE_CASE))
            .find(html)?.groupValues?.get(1)
            ?.let { return it }
        return Regex(
            """<div[^>]+data-source="$key"[^>]*>.*?<div[^>]*pi-data-value[^>]*>(.*?)</div>""",
            setOf(RegexOption.DOT_MATCHES_ALL, RegexOption.IGNORE_CASE))
            .find(html)?.groupValues?.get(1)
    }

    /** Extracts content from a stats <td data-source="key">VALUE</td>. */
    private fun extractStat(html: String, key: String): String? =
        Regex("""<td[^>]+data-source="$key"[^>]*>(.*?)</td>""",
            setOf(RegexOption.DOT_MATCHES_ALL, RegexOption.IGNORE_CASE))
            .find(html)?.groupValues?.get(1)

    private fun String.stripTags(): String =
        replace(Regex("<[^>]+>"), "")
            .replace("&amp;", "&").replace("&lt;", "<").replace("&gt;", ">")
            .replace("&quot;", "\"").replace("&#39;", "'")
            .replace("&#91;", "[").replace("&#93;", "]")
            .replace("&#8211;", "–").replace("&#8212;", "—")
            .trim()

    /**
     * Lightweight change check: fetches only the latest-revision timestamps of
     * the three list pages (~2 KB total). Returns true if any page was edited
     * after [lastSyncMs], or if the request fails (fail-safe: assume changes).
     */
    suspend fun checkWikiChanges(lastSyncMs: Long): Boolean = withContext(Dispatchers.IO) {
        if (lastSyncMs == 0L) return@withContext true

        val sdf = java.text.SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", java.util.Locale.US)
            .also { it.timeZone = java.util.TimeZone.getTimeZone("UTC") }
        val lastSyncIso = sdf.format(java.util.Date(lastSyncMs))

        return@withContext try {
            val req = Request.Builder()
                .url(
                    "https://beyblade.fandom.com/api.php?action=query&prop=revisions" +
                    "&titles=List_of_Basic_Line_parts|List_of_Custom_Line_parts|List_of_Unique_Line_parts" +
                    "&rvprop=timestamp&format=json"
                )
                .build()
            val body = client.newCall(req).execute().use { it.body?.string() }
                ?: return@withContext true
            val pages = JsonParser.parseString(body).asJsonObject
                .getAsJsonObject("query")?.getAsJsonObject("pages")
                ?: return@withContext true

            pages.entrySet().any { (_, page) ->
                val ts = page.asJsonObject
                    .getAsJsonArray("revisions")
                    ?.get(0)?.asJsonObject?.get("timestamp")?.asString
                ts != null && ts > lastSyncIso
            }.also { changed ->
                Log.d(TAG, if (changed) "Wiki changed since $lastSyncIso" else "No wiki changes since $lastSyncIso")
            }
        } catch (e: Exception) {
            Log.w(TAG, "Change check failed: ${e.message}")
            true // fail-safe: assume changes so we never silently skip an update
        }
    }
}
