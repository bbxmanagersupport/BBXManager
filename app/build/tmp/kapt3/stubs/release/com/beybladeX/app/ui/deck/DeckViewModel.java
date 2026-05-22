package com.beybladeX.app.ui.deck;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001#B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J$\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u000bJ&\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001bJ.\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u001b2\u0006\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001bJ\u000e\u0010 \u001a\u00020\u00182\u0006\u0010!\u001a\u00020\"R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001d\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\n0\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\r\u00a8\u0006$"}, d2 = {"Lcom/beybladeX/app/ui/deck/DeckViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "app", "Landroid/app/Application;", "<init>", "(Landroid/app/Application;)V", "repo", "Lcom/beybladeX/app/data/BeyRepository;", "myBeys", "Lkotlinx/coroutines/flow/StateFlow;", "", "Lcom/beybladeX/app/data/Beyblade;", "getMyBeys", "()Lkotlinx/coroutines/flow/StateFlow;", "allDecks", "Lcom/beybladeX/app/ui/deck/DeckViewModel$DeckDetail;", "getAllDecks", "validateDeck", "", "", "b1", "b2", "b3", "saveDeck", "Lkotlinx/coroutines/Job;", "name", "bey1Id", "", "bey2Id", "bey3Id", "updateDeck", "id", "deleteDeck", "deck", "Lcom/beybladeX/app/data/Deck;", "DeckDetail", "app_release"})
public final class DeckViewModel extends androidx.lifecycle.AndroidViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.beybladeX.app.data.BeyRepository repo = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.util.List<com.beybladeX.app.data.Beyblade>> myBeys = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.util.List<com.beybladeX.app.ui.deck.DeckViewModel.DeckDetail>> allDecks = null;
    
    public DeckViewModel(@org.jetbrains.annotations.NotNull()
    android.app.Application app) {
        super(null);
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.util.List<com.beybladeX.app.data.Beyblade>> getMyBeys() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.util.List<com.beybladeX.app.ui.deck.DeckViewModel.DeckDetail>> getAllDecks() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.Set<java.lang.String> validateDeck(@org.jetbrains.annotations.NotNull()
    com.beybladeX.app.data.Beyblade b1, @org.jetbrains.annotations.NotNull()
    com.beybladeX.app.data.Beyblade b2, @org.jetbrains.annotations.NotNull()
    com.beybladeX.app.data.Beyblade b3) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.Job saveDeck(@org.jetbrains.annotations.NotNull()
    java.lang.String name, long bey1Id, long bey2Id, long bey3Id) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.Job updateDeck(long id, @org.jetbrains.annotations.NotNull()
    java.lang.String name, long bey1Id, long bey2Id, long bey3Id) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.Job deleteDeck(@org.jetbrains.annotations.NotNull()
    com.beybladeX.app.data.Deck deck) {
        return null;
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u00a2\u0006\u0004\b\b\u0010\tJ\t\u0010 \u001a\u00020\u0003H\u00c6\u0003J\t\u0010!\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\"\u001a\u00020\u0005H\u00c6\u0003J\t\u0010#\u001a\u00020\u0005H\u00c6\u0003J1\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010%\u001a\u00020&2\b\u0010\'\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010(\u001a\u00020\u0011H\u00d6\u0001J\t\u0010)\u001a\u00020*H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0010\u001a\u00020\u00118F\u00a2\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\u00118F\u00a2\u0006\u0006\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\u0016\u001a\u00020\u00118F\u00a2\u0006\u0006\u001a\u0004\b\u0017\u0010\u0013R\u0011\u0010\u0018\u001a\u00020\u00118F\u00a2\u0006\u0006\u001a\u0004\b\u0019\u0010\u0013R\u0011\u0010\u001a\u001a\u00020\u00118F\u00a2\u0006\u0006\u001a\u0004\b\u001b\u0010\u0013R\u0011\u0010\u001c\u001a\u00020\u001d8F\u00a2\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f\u00a8\u0006+"}, d2 = {"Lcom/beybladeX/app/ui/deck/DeckViewModel$DeckDetail;", "", "deck", "Lcom/beybladeX/app/data/Deck;", "bey1", "Lcom/beybladeX/app/data/Beyblade;", "bey2", "bey3", "<init>", "(Lcom/beybladeX/app/data/Deck;Lcom/beybladeX/app/data/Beyblade;Lcom/beybladeX/app/data/Beyblade;Lcom/beybladeX/app/data/Beyblade;)V", "getDeck", "()Lcom/beybladeX/app/data/Deck;", "getBey1", "()Lcom/beybladeX/app/data/Beyblade;", "getBey2", "getBey3", "totalAttack", "", "getTotalAttack", "()I", "totalDefense", "getTotalDefense", "totalStamina", "getTotalStamina", "totalBalance", "getTotalBalance", "totalBurstResistance", "getTotalBurstResistance", "totalWeight", "", "getTotalWeight", "()F", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "app_release"})
    public static final class DeckDetail {
        @org.jetbrains.annotations.NotNull()
        private final com.beybladeX.app.data.Deck deck = null;
        @org.jetbrains.annotations.NotNull()
        private final com.beybladeX.app.data.Beyblade bey1 = null;
        @org.jetbrains.annotations.NotNull()
        private final com.beybladeX.app.data.Beyblade bey2 = null;
        @org.jetbrains.annotations.NotNull()
        private final com.beybladeX.app.data.Beyblade bey3 = null;
        
        public DeckDetail(@org.jetbrains.annotations.NotNull()
        com.beybladeX.app.data.Deck deck, @org.jetbrains.annotations.NotNull()
        com.beybladeX.app.data.Beyblade bey1, @org.jetbrains.annotations.NotNull()
        com.beybladeX.app.data.Beyblade bey2, @org.jetbrains.annotations.NotNull()
        com.beybladeX.app.data.Beyblade bey3) {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.beybladeX.app.data.Deck getDeck() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.beybladeX.app.data.Beyblade getBey1() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.beybladeX.app.data.Beyblade getBey2() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.beybladeX.app.data.Beyblade getBey3() {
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
        public final com.beybladeX.app.data.Beyblade component2() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.beybladeX.app.data.Beyblade component3() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.beybladeX.app.data.Beyblade component4() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.beybladeX.app.ui.deck.DeckViewModel.DeckDetail copy(@org.jetbrains.annotations.NotNull()
        com.beybladeX.app.data.Deck deck, @org.jetbrains.annotations.NotNull()
        com.beybladeX.app.data.Beyblade bey1, @org.jetbrains.annotations.NotNull()
        com.beybladeX.app.data.Beyblade bey2, @org.jetbrains.annotations.NotNull()
        com.beybladeX.app.data.Beyblade bey3) {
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