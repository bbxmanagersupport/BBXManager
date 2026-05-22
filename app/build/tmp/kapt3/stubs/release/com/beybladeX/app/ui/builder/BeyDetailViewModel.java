package com.beybladeX.app.ui.builder;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0013B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0019\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u0014"}, d2 = {"Lcom/beybladeX/app/ui/builder/BeyDetailViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "app", "Landroid/app/Application;", "<init>", "(Landroid/app/Application;)V", "repo", "Lcom/beybladeX/app/data/BeyRepository;", "_detail", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/beybladeX/app/ui/builder/BeyDetailViewModel$ComboDetail;", "detail", "Lkotlinx/coroutines/flow/StateFlow;", "getDetail", "()Lkotlinx/coroutines/flow/StateFlow;", "load", "Lkotlinx/coroutines/Job;", "beyId", "", "ComboDetail", "app_release"})
public final class BeyDetailViewModel extends androidx.lifecycle.AndroidViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.beybladeX.app.data.BeyRepository repo = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.beybladeX.app.ui.builder.BeyDetailViewModel.ComboDetail> _detail = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.beybladeX.app.ui.builder.BeyDetailViewModel.ComboDetail> detail = null;
    
    public BeyDetailViewModel(@org.jetbrains.annotations.NotNull()
    android.app.Application app) {
        super(null);
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.beybladeX.app.ui.builder.BeyDetailViewModel.ComboDetail> getDetail() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.Job load(long beyId) {
        return null;
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u001a\u0010\u0004\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00060\u0005\u00a2\u0006\u0004\b\t\u0010\nJ\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\u001d\u0010\u0010\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00060\u0005H\u00c6\u0003J1\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u001c\b\u0002\u0010\u0004\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00060\u0005H\u00c6\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0015\u001a\u00020\u0016H\u00d6\u0001J\t\u0010\u0017\u001a\u00020\u0007H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR%\u0010\u0004\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u0018"}, d2 = {"Lcom/beybladeX/app/ui/builder/BeyDetailViewModel$ComboDetail;", "", "bey", "Lcom/beybladeX/app/data/Beyblade;", "parts", "", "Lkotlin/Pair;", "", "Lcom/beybladeX/app/data/BeyPart;", "<init>", "(Lcom/beybladeX/app/data/Beyblade;Ljava/util/List;)V", "getBey", "()Lcom/beybladeX/app/data/Beyblade;", "getParts", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_release"})
    public static final class ComboDetail {
        @org.jetbrains.annotations.NotNull()
        private final com.beybladeX.app.data.Beyblade bey = null;
        
        /**
         * Ordered list of (label, part) for each slot present in the combo.
         */
        @org.jetbrains.annotations.NotNull()
        private final java.util.List<kotlin.Pair<java.lang.String, com.beybladeX.app.data.BeyPart>> parts = null;
        
        public ComboDetail(@org.jetbrains.annotations.NotNull()
        com.beybladeX.app.data.Beyblade bey, @org.jetbrains.annotations.NotNull()
        java.util.List<kotlin.Pair<java.lang.String, com.beybladeX.app.data.BeyPart>> parts) {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.beybladeX.app.data.Beyblade getBey() {
            return null;
        }
        
        /**
         * Ordered list of (label, part) for each slot present in the combo.
         */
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
        public final com.beybladeX.app.ui.builder.BeyDetailViewModel.ComboDetail copy(@org.jetbrains.annotations.NotNull()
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
}