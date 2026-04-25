package com.pocketscanner.ui.review;

/**
 * Screen that allows the user to review the pages they just scanned.
 * Displays a swipeable view of images before they go back to the home screen.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0012\u001a\u00020\u0013H\u0002J\b\u0010\u0014\u001a\u00020\u0013H\u0002J\b\u0010\u0015\u001a\u00020\u0013H\u0002J$\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\b\u0010\u001e\u001a\u00020\u0013H\u0016J\u001a\u0010\u001f\u001a\u00020\u00132\u0006\u0010 \u001a\u00020\u00172\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\b\u0010!\u001a\u00020\u0013H\u0002J\b\u0010\"\u001a\u00020\u0013H\u0002J\u0016\u0010#\u001a\u00020\u00132\f\u0010$\u001a\b\u0012\u0004\u0012\u00020&0%H\u0002J\u0010\u0010\'\u001a\u00020\u00132\u0006\u0010(\u001a\u00020\u000bH\u0002J\u0010\u0010)\u001a\u00020\u00132\u0006\u0010*\u001a\u00020\u000bH\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\u00020\u00048BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.\u00a2\u0006\u0002\n\u0000R\u001b\u0010\f\u001a\u00020\r8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000f\u00a8\u0006+"}, d2 = {"Lcom/pocketscanner/ui/review/ReviewFragment;", "Landroidx/fragment/app/Fragment;", "()V", "_binding", "Lcom/pocketscanner/databinding/FragmentReviewBinding;", "binding", "getBinding", "()Lcom/pocketscanner/databinding/FragmentReviewBinding;", "scanFolder", "Lcom/pocketscanner/data/ScanFolder;", "scanId", "", "viewModel", "Lcom/pocketscanner/ui/review/ReviewViewModel;", "getViewModel", "()Lcom/pocketscanner/ui/review/ReviewViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "hideLoading", "", "loadScan", "observeState", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onDestroyView", "onViewCreated", "view", "setupButtons", "setupToolbar", "setupViewPager", "pages", "", "Ljava/io/File;", "sharePdf", "pdfPath", "showLoading", "message", "app_release"})
public final class ReviewFragment extends androidx.fragment.app.Fragment {
    @org.jetbrains.annotations.Nullable()
    private com.pocketscanner.databinding.FragmentReviewBinding _binding;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy viewModel$delegate = null;
    private java.lang.String scanId;
    @org.jetbrains.annotations.Nullable()
    private com.pocketscanner.data.ScanFolder scanFolder;
    
    public ReviewFragment() {
        super();
    }
    
    private final com.pocketscanner.databinding.FragmentReviewBinding getBinding() {
        return null;
    }
    
    private final com.pocketscanner.ui.review.ReviewViewModel getViewModel() {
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
    
    private final void loadScan() {
    }
    
    private final void setupToolbar() {
    }
    
    private final void setupViewPager(java.util.List<? extends java.io.File> pages) {
    }
    
    private final void setupButtons() {
    }
    
    private final void observeState() {
    }
    
    private final void sharePdf(java.lang.String pdfPath) {
    }
    
    private final void showLoading(java.lang.String message) {
    }
    
    private final void hideLoading() {
    }
    
    @java.lang.Override()
    public void onDestroyView() {
    }
}