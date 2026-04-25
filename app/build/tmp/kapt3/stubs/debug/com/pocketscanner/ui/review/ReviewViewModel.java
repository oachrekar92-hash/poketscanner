package com.pocketscanner.ui.review;

/**
 * ViewModel for the Review screen. Handles loading the scanned pages and 
 * coordinating the PDF export process.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u001c\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u000f2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cJ\u000e\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u000fR\u0016\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0019\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0011\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\t0\u0011\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001f"}, d2 = {"Lcom/pocketscanner/ui/review/ReviewViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "application", "Landroid/app/Application;", "(Landroid/app/Application;)V", "_scan", "Landroidx/lifecycle/MutableLiveData;", "Lcom/pocketscanner/data/ScanFolder;", "_state", "Lcom/pocketscanner/ui/review/ReviewState;", "exportPdfUseCase", "Lcom/pocketscanner/domain/ExportPdfUseCase;", "repository", "Lcom/pocketscanner/data/ScanRepository;", "savedScanId", "", "scan", "Landroidx/lifecycle/LiveData;", "getScan", "()Landroidx/lifecycle/LiveData;", "state", "getState", "storage", "Lcom/pocketscanner/data/FileStorageManager;", "exportAndSharePdf", "", "scanId", "pageFiles", "", "Ljava/io/File;", "loadScan", "app_debug"})
public final class ReviewViewModel extends androidx.lifecycle.AndroidViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.pocketscanner.data.FileStorageManager storage = null;
    @org.jetbrains.annotations.NotNull()
    private final com.pocketscanner.data.ScanRepository repository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.pocketscanner.domain.ExportPdfUseCase exportPdfUseCase = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<com.pocketscanner.ui.review.ReviewState> _state = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<com.pocketscanner.ui.review.ReviewState> state = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<com.pocketscanner.data.ScanFolder> _scan = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<com.pocketscanner.data.ScanFolder> scan = null;
    @org.jetbrains.annotations.Nullable()
    private java.lang.String savedScanId;
    
    public ReviewViewModel(@org.jetbrains.annotations.NotNull()
    android.app.Application application) {
        super(null);
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<com.pocketscanner.ui.review.ReviewState> getState() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<com.pocketscanner.data.ScanFolder> getScan() {
        return null;
    }
    
    /**
     * Loads the scan folder from storage and notifies the UI.
     */
    public final void loadScan(@org.jetbrains.annotations.NotNull()
    java.lang.String scanId) {
    }
    
    /**
     * Triggers the PDF generation process and updates the state when complete.
     */
    public final void exportAndSharePdf(@org.jetbrains.annotations.NotNull()
    java.lang.String scanId, @org.jetbrains.annotations.NotNull()
    java.util.List<? extends java.io.File> pageFiles) {
    }
}