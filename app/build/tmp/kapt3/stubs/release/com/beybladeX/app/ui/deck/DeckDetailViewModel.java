package com.beybladeX.app.ui.deck;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0002\u0018\u0019B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0082@\u00a2\u0006\u0002\u0010\u0017R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0019\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u001a"}, d2 = {"Lcom/beybladeX/app/ui/deck/DeckDetailViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "app", "Landroid/app/Application;", "<init>", "(Landroid/app/Application;)V", "repo", "Lcom/beybladeX/app/data/BeyRepository;", "_detail", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/beybladeX/app/ui/deck/DeckDetailViewModel$DeckDetailData;", "detail", "Lkotlinx/coroutines/flow/StateFlow;", "getDetail", "()Lkotlinx/coroutines/flow/StateFlow;", "load", "Lkotlinx/coroutines/Job;", "deckId", "", "loadBeyDetail", "Lcom/beybladeX/app/ui/deck/DeckDetailViewModel$BeyDetail;", "bey", "Lcom/beybladeX/app/data/Beyblade;", "(Lcom/beybladeX/app/data/Beyblade;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "BeyDetail", "DeckDetailData", "app_release"})
public final class DeckDetailViewModel extends androidx.lifecycle.AndroidViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.beybladeX.app.data.BeyRepository repo = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.beybladeX.app.ui.deck.DeckDetailViewModel.DeckDetailData> _detail = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.beybladeX.app.ui.deck.DeckDetailViewModel.DeckDetailData> detail = null;
    
    public DeckDetailViewModel(@org.jetbrains.annotations.NotNull()
    android.app.Application app) {
        super(null);
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.beybladeX.app.ui.deck.DeckDetailViewModel.DeckDetailData> getDetail() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.Job load(long deckId) {
        return null;
    }
    
    private final java.lang.Object loadBeyDetail(com.beybladeX.app.data.Beyblade bey, kotlin.coroutines.Continuation<? super com.beybladeX.app.ui.deck.DeckDetailViewModel.BeyDetail> $completion) {
        return null;
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u001a\u0010\u0004\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00060\u0005\u00a2\u0006\u0004\b\t\u0010\nJ\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\u001d\u0010\u0010\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00060\u0005H\u00c6\u0003J1\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u001c\b\u0002\u0010\u0004\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00060\u0005H\u00c6\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0015\u001a\u00020\u0016H\u00d6\u0001J\t\u0010\u0017\u001a\u00020\u0007H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR%\u0010\u0004\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u0018"}, d2 = {"Lcom/beybladeX/app/ui/deck/DeckDetailViewModel$BeyDetail;", "", "bey", "Lcom/beybladeX/app/data/Beyblade;", "parts", "", "Lkotlin/Pair;", "", "Lcom/beybladeX/app/data/BeyPart;", "<init>", "(Lcom/beybladeX/app/data/Beyblade;Ljava/util/List;)V", "getBey", "()Lcom/beybladeX/app/data/Beyblade;", "getParts", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_release"})
    public static final class BeyDetail {
        @org.jetbrains.annotations.NotNull()
        private final com.beybladeX.app.data.Beyblade bey = null;
        @org.jetbrains.annotations.NotNull()
        private final java.util.List<kotlin.Pair<java.lang.String, com.beybladeX.app.data.BeyPart>> parts = null;
        
        public BeyDetail(@org.jetbrains.annotations.NotNull()
        com.beybladeX.app.data.Beyblade bey, @org.jetbrains.annotations.NotNull()
        java.util.List<kotlin.Pair<java.lang.String, com.beybladeX.app.data.BeyPart>> parts) {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.beybladeX.app.data.Beyblade getBey() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.util.List<kotlin.Pair<java.lang.String, com.beybladeX.app.data.BeyPart>> getParts() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.beybladeX.app.data.Beyblade component1() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.util.List<kotlin.Pair<java.lang.String, com.beybladeX.app.data.BeyPart>> component2() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.beybladeX.app.ui.deck.DeckDetailViewModel.BeyDetail copy(@org.jetbrains.annotations.NotNull()
        com.beybladeX.app.data.Beyblade bey, @org.jetbrains.annotations.NotNull()
        java.util.List<kotlin.Pair<java.lang.String, com.beybladeX.app.data.BeyPart>> parts) {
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
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u00a2\u0006\u0004\b\b\u0010\tJ\t\u0010 \u001a\u00020\u0003H\u00c6\u0003J\t\u0010!\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\"\u001a\u00020\u0005H\u00c6\u0003J\t\u0010#\u001a\u00020\u0005H\u00c6\u0003J1\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010%\u001a\u00020&2\b\u0010\'\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010(\u001a\u00020\u0011H\u00d6\u0001J\t\u0010)\u001a\u00020*H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0010\u001a\u00020\u00118F\u00a2\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\u00118F\u00a2\u0006\u0006\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\u0016\u001a\u00020\u00118F\u00a2\u0006\u0006\u001a\u0004\b\u0017\u0010\u0013R\u0011\u0010\u0018\u001a\u00020\u00118F\u00a2\u0006\u0006\u001a\u0004\b\u0019\u0010\u0013R\u0011\u0010\u001a\u001a\u00020\u00118F\u00a2\u0006\u0006\u001a\u0004\b\u001b\u0010\u0013R\u0011\u0010\u001c\u001a\u00020\u001d8F\u00a2\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f\u00a8\u0006+"}, d2 = {"Lcom/beybladeX/app/ui/deck/DeckDetailViewModel$DeckDetailData;", "", "deck", "Lcom/beybladeX/app/data/Deck;", "combo1", "Lcom/beybladeX/app/ui/deck/DeckDetailViewModel$BeyDetail;", "combo2", "combo3", "<init>", "(Lcom/beybladeX/app/data/Deck;Lcom/beybladeX/app/ui/deck/DeckDetailViewModel$BeyDetail;Lcom/beybladeX/app/ui/deck/DeckDetailViewModel$BeyDetail;Lcom/beybladeX/app/ui/deck/DeckDetailViewModel$BeyDetail;)V", "getDeck", "()Lcom/beybladeX/app/data/Deck;", "getCombo1", "()Lcom/beybladeX/app/ui/deck/DeckDetailViewModel$BeyDetail;", "getCombo2", "getCombo3", "totalAttack", "", "getTotalAttack", "()I", "totalDefense", "getTotalDefense", "totalStamina", "getTotalStamina", "totalBalance", "getTotalBalance", "totalBurstResistance", "getTotalBurstResistance", "totalWeight", "", "getTotalWeight", "()F", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "app_release"})
    public static final class DeckDetailData {
        @org.jetbrains.annotations.NotNull()
        private final com.beybladeX.app.data.Deck deck = null;
        @org.jetbrains.annotations.NotNull()
        private final com.beybladeX.app.ui.deck.DeckDetailViewModel.BeyDetail combo1 = null;
        @org.jetbrains.annotations.NotNull()
        private final com.beybladeX.app.ui.deck.DeckDetailViewModel.BeyDetail combo2 = null;
        @org.jetbrains.annotations.NotNull()
        private final com.beybladeX.app.ui.deck.DeckDetailViewModel.BeyDetail combo3 = null;
        
        public DeckDetailData(@org.jetbrains.annotations.NotNull()
        com.beybladeX.app.data.Deck deck, @org.jetbrains.annotations.NotNull()
        com.beybladeX.app.ui.deck.DeckDetailViewModel.BeyDetail combo1, @org.jetbrains.annotations.NotNull()
        com.beybladeX.app.ui.deck.DeckDetailViewModel.BeyDetail combo2, @org.jetbrains.annotations.NotNull()
        com.beybladeX.app.ui.deck.DeckDetailViewModel.BeyDetail combo3) {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.beybladeX.app.data.Deck getDeck() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.beybladeX.app.ui.deck.DeckDetailViewModel.BeyDetail getCombo1() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.beybladeX.app.ui.deck.DeckDetailViewModel.BeyDetail getCombo2() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.beybladeX.app.ui.deck.DeckDetailViewModel.BeyDetail getCombo3() {
            return null;
        }
        
        public final int getTotalAttack() {
            return 0;
        }
        
        public final int getTotalDefense() {
            return 0;
        }
        
        public final int getTotalStamina() {
            return 0;
        }
        
        public final int getTotalBalance() {
            return 0;
        }
        
        public final int getTotalBurstResistance() {
            return 0;
        }
        
        public final float getTotalWeight() {
            return 0.0F;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.beybladeX.app.data.Deck component1() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.beybladeX.app.ui.deck.DeckDetailViewModel.BeyDetail component2() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.beybladeX.app.ui.deck.DeckDetailViewModel.BeyDetail component3() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.beybladeX.app.ui.deck.DeckDetailViewModel.BeyDetail component4() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.beybladeX.app.ui.deck.DeckDetailViewModel.DeckDetailData copy(@org.jetbrains.annotations.NotNull()
        com.beybladeX.app.data.Deck deck, @org.jetbrains.annotations.NotNull()
        com.beybladeX.app.ui.deck.DeckDetailViewModel.BeyDetail combo1, @org.jetbrains.annotations.NotNull()
        com.beybladeX.app.ui.deck.DeckDetailViewModel.BeyDetail combo2, @org.jetbrains.annotations.NotNull()
        com.beybladeX.app.ui.deck.DeckDetailViewModel.BeyDetail combo3) {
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
}