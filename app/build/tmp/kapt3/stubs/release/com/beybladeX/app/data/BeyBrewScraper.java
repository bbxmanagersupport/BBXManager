package com.beybladeX.app.data;

/**
 * Fetches Beyblade X part stats from the official Takara-Tomy app data
 * via beybrew's GitHub mirror of MasterData.json.
 *
 * Used to:
 * 1. Supplement wiki parts that have all-zero stats.
 * 2. Add ratchets (and future parts) that exist in official data but
 *    don't have a wiki page yet (e.g. the 7-60 ratchet).
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u0000 \u00112\u00020\u0001:\u0004\u0011\u0012\u0013\u0014B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u0007H\u0086@\u00a2\u0006\u0002\u0010\bJ\u001e\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\n\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0015"}, d2 = {"Lcom/beybladeX/app/data/BeyBrewScraper;", "", "<init>", "()V", "client", "Lokhttp3/OkHttpClient;", "fetchBrewData", "Lcom/beybladeX/app/data/BeyBrewScraper$BrewData;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "parseArray", "", "Lcom/beybladeX/app/data/BeyBrewScraper$BrewPart;", "data", "Lcom/google/gson/JsonObject;", "key", "", "fetchRawJson", "Companion", "BrewStats", "BrewPart", "BrewData", "app_release"})
public final class BeyBrewScraper {
    @org.jetbrains.annotations.NotNull()
    private final okhttp3.OkHttpClient client = null;
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String TAG = "BeyBrewScraper";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String MASTER_DATA_URL = "https://raw.githubusercontent.com/yujinyuz/beybrew/main/MasterData.json";
    
    /**
     * Maps normalized full English bit names (as used by the wiki) to their
     * normalized abbreviations (as used in MasterData.json en_name).
     * Sourced from beybladebrew.com/parts — format: "Full Name (ABBREV)".
     */
    @org.jetbrains.annotations.NotNull()
    private static final java.util.Map<java.lang.String, java.lang.String> BIT_FULL_TO_ABBREV = null;
    @org.jetbrains.annotations.NotNull()
    private static final kotlin.Lazy<java.util.Map<java.lang.String, com.beybladeX.app.data.BeyBrewScraper.BrewStats>> STATIC_BIT_STATS$delegate = null;
    @org.jetbrains.annotations.NotNull()
    public static final com.beybladeX.app.data.BeyBrewScraper.Companion Companion = null;
    
    public BeyBrewScraper() {
        super();
    }
    
    /**
     * Fetches and parses the MasterData.json. NEVER returns null:
     * if the network fetch fails, returns a BrewData containing the compiled-in
     * static bit stats (sufficient for all known Basic/Custom/Unique Line bits).
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object fetchBrewData(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.beybladeX.app.data.BeyBrewScraper.BrewData> $completion) {
        return null;
    }
    
    private final java.util.List<com.beybladeX.app.data.BeyBrewScraper.BrewPart> parseArray(com.google.gson.JsonObject data, java.lang.String key) {
        return null;
    }
    
    private final java.lang.String fetchRawJson() {
        return null;
    }
    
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
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u00a9\u0001\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0014\b\u0002\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u00c6\u0003J\u0015\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u00c6\u0003J\u0015\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u00c6\u0003J\u000f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u00c6\u0003J\u0015\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u00c6\u0003J\u0015\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u00c6\u0003J\u0015\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u00c6\u0003J\u0015\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u00c6\u0003J\u00b3\u0001\u0010#\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\u0014\b\u0002\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u00c6\u0001J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\'\u001a\u00020(H\u00d6\u0001J\t\u0010)\u001a\u00020\u0004H\u00d6\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u001d\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u001d\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u001d\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u001d\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u001d\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0012\u00a8\u0006*"}, d2 = {"Lcom/beybladeX/app/data/BeyBrewScraper$BrewData;", "", "bits", "", "", "Lcom/beybladeX/app/data/BeyBrewScraper$BrewStats;", "ratchets", "blades", "ratchetParts", "", "Lcom/beybladeX/app/data/BeyBrewScraper$BrewPart;", "mainBlades", "overBlades", "metalBlades", "assistBlades", "<init>", "(Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/List;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;)V", "getBits", "()Ljava/util/Map;", "getRatchets", "getBlades", "getRatchetParts", "()Ljava/util/List;", "getMainBlades", "getOverBlades", "getMetalBlades", "getAssistBlades", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "app_release"})
    public static final class BrewData {
        @org.jetbrains.annotations.NotNull()
        private final java.util.Map<java.lang.String, com.beybladeX.app.data.BeyBrewScraper.BrewStats> bits = null;
        @org.jetbrains.annotations.NotNull()
        private final java.util.Map<java.lang.String, com.beybladeX.app.data.BeyBrewScraper.BrewStats> ratchets = null;
        @org.jetbrains.annotations.NotNull()
        private final java.util.Map<java.lang.String, com.beybladeX.app.data.BeyBrewScraper.BrewStats> blades = null;
        @org.jetbrains.annotations.NotNull()
        private final java.util.List<com.beybladeX.app.data.BeyBrewScraper.BrewPart> ratchetParts = null;
        @org.jetbrains.annotations.NotNull()
        private final java.util.Map<java.lang.String, com.beybladeX.app.data.BeyBrewScraper.BrewStats> mainBlades = null;
        @org.jetbrains.annotations.NotNull()
        private final java.util.Map<java.lang.String, com.beybladeX.app.data.BeyBrewScraper.BrewStats> overBlades = null;
        @org.jetbrains.annotations.NotNull()
        private final java.util.Map<java.lang.String, com.beybladeX.app.data.BeyBrewScraper.BrewStats> metalBlades = null;
        @org.jetbrains.annotations.NotNull()
        private final java.util.Map<java.lang.String, com.beybladeX.app.data.BeyBrewScraper.BrewStats> assistBlades = null;
        
        public BrewData(@org.jetbrains.annotations.NotNull()
        java.util.Map<java.lang.String, com.beybladeX.app.data.BeyBrewScraper.BrewStats> bits, @org.jetbrains.annotations.NotNull()
        java.util.Map<java.lang.String, com.beybladeX.app.data.BeyBrewScraper.BrewStats> ratchets, @org.jetbrains.annotations.NotNull()
        java.util.Map<java.lang.String, com.beybladeX.app.data.BeyBrewScraper.BrewStats> blades, @org.jetbrains.annotations.NotNull()
        java.util.List<com.beybladeX.app.data.BeyBrewScraper.BrewPart> ratchetParts, @org.jetbrains.annotations.NotNull()
        java.util.Map<java.lang.String, com.beybladeX.app.data.BeyBrewScraper.BrewStats> mainBlades, @org.jetbrains.annotations.NotNull()
        java.util.Map<java.lang.String, com.beybladeX.app.data.BeyBrewScraper.BrewStats> overBlades, @org.jetbrains.annotations.NotNull()
        java.util.Map<java.lang.String, com.beybladeX.app.data.BeyBrewScraper.BrewStats> metalBlades, @org.jetbrains.annotations.NotNull()
        java.util.Map<java.lang.String, com.beybladeX.app.data.BeyBrewScraper.BrewStats> assistBlades) {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.util.Map<java.lang.String, com.beybladeX.app.data.BeyBrewScraper.BrewStats> getBits() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.util.Map<java.lang.String, com.beybladeX.app.data.BeyBrewScraper.BrewStats> getRatchets() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.util.Map<java.lang.String, com.beybladeX.app.data.BeyBrewScraper.BrewStats> getBlades() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.util.List<com.beybladeX.app.data.BeyBrewScraper.BrewPart> getRatchetParts() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.util.Map<java.lang.String, com.beybladeX.app.data.BeyBrewScraper.BrewStats> getMainBlades() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.util.Map<java.lang.String, com.beybladeX.app.data.BeyBrewScraper.BrewStats> getOverBlades() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.util.Map<java.lang.String, com.beybladeX.app.data.BeyBrewScraper.BrewStats> getMetalBlades() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.util.Map<java.lang.String, com.beybladeX.app.data.BeyBrewScraper.BrewStats> getAssistBlades() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.util.Map<java.lang.String, com.beybladeX.app.data.BeyBrewScraper.BrewStats> component1() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.util.Map<java.lang.String, com.beybladeX.app.data.BeyBrewScraper.BrewStats> component2() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.util.Map<java.lang.String, com.beybladeX.app.data.BeyBrewScraper.BrewStats> component3() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.util.List<com.beybladeX.app.data.BeyBrewScraper.BrewPart> component4() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.util.Map<java.lang.String, com.beybladeX.app.data.BeyBrewScraper.BrewStats> component5() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.util.Map<java.lang.String, com.beybladeX.app.data.BeyBrewScraper.BrewStats> component6() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.util.Map<java.lang.String, com.beybladeX.app.data.BeyBrewScraper.BrewStats> component7() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.util.Map<java.lang.String, com.beybladeX.app.data.BeyBrewScraper.BrewStats> component8() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.beybladeX.app.data.BeyBrewScraper.BrewData copy(@org.jetbrains.annotations.NotNull()
        java.util.Map<java.lang.String, com.beybladeX.app.data.BeyBrewScraper.BrewStats> bits, @org.jetbrains.annotations.NotNull()
        java.util.Map<java.lang.String, com.beybladeX.app.data.BeyBrewScraper.BrewStats> ratchets, @org.jetbrains.annotations.NotNull()
        java.util.Map<java.lang.String, com.beybladeX.app.data.BeyBrewScraper.BrewStats> blades, @org.jetbrains.annotations.NotNull()
        java.util.List<com.beybladeX.app.data.BeyBrewScraper.BrewPart> ratchetParts, @org.jetbrains.annotations.NotNull()
        java.util.Map<java.lang.String, com.beybladeX.app.data.BeyBrewScraper.BrewStats> mainBlades, @org.jetbrains.annotations.NotNull()
        java.util.Map<java.lang.String, com.beybladeX.app.data.BeyBrewScraper.BrewStats> overBlades, @org.jetbrains.annotations.NotNull()
        java.util.Map<java.lang.String, com.beybladeX.app.data.BeyBrewScraper.BrewStats> metalBlades, @org.jetbrains.annotations.NotNull()
        java.util.Map<java.lang.String, com.beybladeX.app.data.BeyBrewScraper.BrewStats> assistBlades) {
            return null;
        }
        
        @java.lang.Override()
        public boolean equals(@org.jetbrains.annotations.Nullable()
        java.lang.Object other) {
            return false;
        }
        
        @java.lang.Override()
        public int hashCode() {
            return 0;
        }
        
        @java.lang.Override()
        @org.jetbrains.annotations.NotNull()
        public java.lang.String toString() {
            return null;
        }
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0019\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001a\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001b\u001a\u00020\u0007H\u00c6\u0003J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00030\tH\u00c6\u0003J\t\u0010\u001d\u001a\u00020\u000bH\u00c6\u0003JK\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t2\b\b\u0002\u0010\n\u001a\u00020\u000bH\u00c6\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\"\u001a\u00020#H\u00d6\u0001J\t\u0010$\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\n\u001a\u00020\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017\u00a8\u0006%"}, d2 = {"Lcom/beybladeX/app/data/BeyBrewScraper$BrewPart;", "", "enName", "", "groupId", "partType", "stats", "Lcom/beybladeX/app/data/BeyBrewScraper$BrewStats;", "tags", "", "spinDirection", "Lcom/beybladeX/app/data/SpinDirection;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/beybladeX/app/data/BeyBrewScraper$BrewStats;Ljava/util/List;Lcom/beybladeX/app/data/SpinDirection;)V", "getEnName", "()Ljava/lang/String;", "getGroupId", "getPartType", "getStats", "()Lcom/beybladeX/app/data/BeyBrewScraper$BrewStats;", "getTags", "()Ljava/util/List;", "getSpinDirection", "()Lcom/beybladeX/app/data/SpinDirection;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "app_release"})
    public static final class BrewPart {
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String enName = null;
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String groupId = null;
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String partType = null;
        @org.jetbrains.annotations.NotNull()
        private final com.beybladeX.app.data.BeyBrewScraper.BrewStats stats = null;
        @org.jetbrains.annotations.NotNull()
        private final java.util.List<java.lang.String> tags = null;
        @org.jetbrains.annotations.NotNull()
        private final com.beybladeX.app.data.SpinDirection spinDirection = null;
        
        public BrewPart(@org.jetbrains.annotations.NotNull()
        java.lang.String enName, @org.jetbrains.annotations.NotNull()
        java.lang.String groupId, @org.jetbrains.annotations.NotNull()
        java.lang.String partType, @org.jetbrains.annotations.NotNull()
        com.beybladeX.app.data.BeyBrewScraper.BrewStats stats, @org.jetbrains.annotations.NotNull()
        java.util.List<java.lang.String> tags, @org.jetbrains.annotations.NotNull()
        com.beybladeX.app.data.SpinDirection spinDirection) {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getEnName() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getGroupId() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getPartType() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.beybladeX.app.data.BeyBrewScraper.BrewStats getStats() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.util.List<java.lang.String> getTags() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.beybladeX.app.data.SpinDirection getSpinDirection() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component1() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component2() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component3() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.beybladeX.app.data.BeyBrewScraper.BrewStats component4() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.util.List<java.lang.String> component5() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.beybladeX.app.data.SpinDirection component6() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.beybladeX.app.data.BeyBrewScraper.BrewPart copy(@org.jetbrains.annotations.NotNull()
        java.lang.String enName, @org.jetbrains.annotations.NotNull()
        java.lang.String groupId, @org.jetbrains.annotations.NotNull()
        java.lang.String partType, @org.jetbrains.annotations.NotNull()
        com.beybladeX.app.data.BeyBrewScraper.BrewStats stats, @org.jetbrains.annotations.NotNull()
        java.util.List<java.lang.String> tags, @org.jetbrains.annotations.NotNull()
        com.beybladeX.app.data.SpinDirection spinDirection) {
            return null;
        }
        
        @java.lang.Override()
        public boolean equals(@org.jetbrains.annotations.Nullable()
        java.lang.Object other) {
            return false;
        }
        
        @java.lang.Override()
        public int hashCode() {
            return 0;
        }
        
        @java.lang.Override()
        @org.jetbrains.annotations.NotNull()
        public java.lang.String toString() {
            return null;
        }
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\u0003H\u00c6\u0003J;\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0019\u001a\u00020\u0003H\u00d6\u0001J\t\u0010\u001a\u001a\u00020\u001bH\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b\u00a8\u0006\u001c"}, d2 = {"Lcom/beybladeX/app/data/BeyBrewScraper$BrewStats;", "", "attack", "", "defense", "stamina", "dash", "burst", "<init>", "(IIIII)V", "getAttack", "()I", "getDefense", "getStamina", "getDash", "getBurst", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "", "app_release"})
    public static final class BrewStats {
        private final int attack = 0;
        private final int defense = 0;
        private final int stamina = 0;
        private final int dash = 0;
        private final int burst = 0;
        
        public BrewStats(int attack, int defense, int stamina, int dash, int burst) {
            super();
        }
        
        public final int getAttack() {
            return 0;
        }
        
        public final int getDefense() {
            return 0;
        }
        
        public final int getStamina() {
            return 0;
        }
        
        public final int getDash() {
            return 0;
        }
        
        public final int getBurst() {
            return 0;
        }
        
        public final int component1() {
            return 0;
        }
        
        public final int component2() {
            return 0;
        }
        
        public final int component3() {
            return 0;
        }
        
        public final int component4() {
            return 0;
        }
        
        public final int component5() {
            return 0;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.beybladeX.app.data.BeyBrewScraper.BrewStats copy(int attack, int defense, int stamina, int dash, int burst) {
            return null;
        }
        
        @java.lang.Override()
        public boolean equals(@org.jetbrains.annotations.Nullable()
        java.lang.Object other) {
            return false;
        }
        
        @java.lang.Override()
        public int hashCode() {
            return 0;
        }
        
        @java.lang.Override()
        @org.jetbrains.annotations.NotNull()
        public java.lang.String toString() {
            return null;
        }
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u001d\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\'\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\f0\b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\r\u0010\n\u00a8\u0006\u0010"}, d2 = {"Lcom/beybladeX/app/data/BeyBrewScraper$Companion;", "", "<init>", "()V", "TAG", "", "MASTER_DATA_URL", "BIT_FULL_TO_ABBREV", "", "getBIT_FULL_TO_ABBREV", "()Ljava/util/Map;", "STATIC_BIT_STATS", "Lcom/beybladeX/app/data/BeyBrewScraper$BrewStats;", "getSTATIC_BIT_STATS", "STATIC_BIT_STATS$delegate", "Lkotlin/Lazy;", "app_release"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
        
        /**
         * Maps normalized full English bit names (as used by the wiki) to their
         * normalized abbreviations (as used in MasterData.json en_name).
         * Sourced from beybladebrew.com/parts — format: "Full Name (ABBREV)".
         */
        @org.jetbrains.annotations.NotNull()
        public final java.util.Map<java.lang.String, java.lang.String> getBIT_FULL_TO_ABBREV() {
            return null;
        }
        
        /**
         * Bit stats compiled from beybladebrew.com/parts — always available, no network needed.
         * Key = normalized full name (same keys as BIT_FULL_TO_ABBREV).
         * Format: BrewStats(attack, defense, stamina, dash/X-Dash, burst/BurstResistance).
         */
        private final java.util.Map<java.lang.String, com.beybladeX.app.data.BeyBrewScraper.BrewStats> getSTATIC_BIT_STATS() {
            return null;
        }
    }
}