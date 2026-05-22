package com.beybladeX.app.ui.builder;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J\u001a\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00122\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J\u001c\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0 H\u0002J\b\u0010!\u001a\u00020\u001aH\u0002J\u0010\u0010\"\u001a\u00020\u001a2\u0006\u0010#\u001a\u00020$H\u0002J\b\u0010%\u001a\u00020\u001aH\u0016J\u001e\u0010&\u001a\u00020\u001a2\u0006\u0010\'\u001a\u00020(2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u001a0*H\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u00058BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.\u00a2\u0006\u0002\n\u0000\u00a8\u0006+"}, d2 = {"Lcom/beybladeX/app/ui/builder/BuilderFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "_binding", "Lcom/beybladeX/app/databinding/FragmentBuilderBinding;", "binding", "getBinding", "()Lcom/beybladeX/app/databinding/FragmentBuilderBinding;", "vm", "Lcom/beybladeX/app/ui/builder/BuilderViewModel;", "getVm", "()Lcom/beybladeX/app/ui/builder/BuilderViewModel;", "vm$delegate", "Lkotlin/Lazy;", "savedAdapter", "Lcom/beybladeX/app/ui/builder/SavedBeyAdapter;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "partAdapter", "Landroid/widget/ArrayAdapter;", "Lcom/beybladeX/app/data/BeyPart;", "parts", "", "showSaveDialog", "showEditComboDialog", "bey", "Lcom/beybladeX/app/data/Beyblade;", "onDestroyView", "showDeleteConfirm", "name", "", "onConfirm", "Lkotlin/Function0;", "app_release"})
public final class BuilderFragment extends androidx.fragment.app.Fragment {
    @org.jetbrains.annotations.Nullable()
    private com.beybladeX.app.databinding.FragmentBuilderBinding _binding;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy vm$delegate = null;
    private com.beybladeX.app.ui.builder.SavedBeyAdapter savedAdapter;
    
    public BuilderFragment() {
        super();
    }
    
    private final com.beybladeX.app.databinding.FragmentBuilderBinding getBinding() {
        return null;
    }
    
    private final com.beybladeX.app.ui.builder.BuilderViewModel getVm() {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public android.view.View onCreateView(@org.jetbrains.annotations.NotNull()
    android.view.LayoutInflater inflater, @org.jetbrains.annotations.Nullable()
    android.view.ViewGroup container, @org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
        return null;
    }
    
    @java.lang.Override()
    public void onViewCreated(@org.jetbrains.annotations.NotNull()
    android.view.View view, @org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
    }
    
    private final android.widget.ArrayAdapter<com.beybladeX.app.data.BeyPart> partAdapter(java.util.List<com.beybladeX.app.data.BeyPart> parts) {
        return null;
    }
    
    private final void showSaveDialog() {
    }
    
    private final void showEditComboDialog(com.beybladeX.app.data.Beyblade bey) {
    }
    
    @java.lang.Override()
    public void onDestroyView() {
    }
    
    private final void showDeleteConfirm(java.lang.String name, kotlin.jvm.functions.Function0<kotlin.Unit> onConfirm) {
    }
}