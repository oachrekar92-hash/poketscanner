package com.pocketscanner.ui.detail;

/**
 * ViewModel for the Detail screen. Manages document viewing, 
 * PDF generation (export/download/share), and deletion.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0006\u0010\u0014\u001a\u00020\u0015J\u001e\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\tH\u0082@\u00a2\u0006\u0002\u0010\u001aJ$\u0010\u001b\u001a\u00020\u00152\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\b\b\u0002\u0010\u001e\u001a\u00020\u001d2\b\b\u0002\u0010\u001f\u001a\u00020\u001dJ\u000e\u0010 \u001a\u00020\u00152\u0006\u0010!\u001a\u00020\tR\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\""}, d2 = {"Lcom/pocketscanner/ui/detail/DetailViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "application", "Landroid/app/Application;", "(Landroid/app/Application;)V", "_state", "Landroidx/lifecycle/MutableLiveData;", "Lcom/pocketscanner/ui/detail/DetailState;", "currentScanId", "", "exportPdfUseCase", "Lcom/pocketscanner/domain/ExportPdfUseCase;", "repository", "Lcom/pocketscanner/data/ScanRepository;", "state", "Landroidx/lifecycle/LiveData;", "getState", "()Landroidx/lifecycle/LiveData;", "storage", "Lcom/pocketscanner/data/FileStorageManager;", "deleteScan", "", "downloadToPublicFolder", "file", "Ljava/io/File;", "displayName", "(Ljava/io/File;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "exportPdf", "shareAfter", "", "downloadAfter", "uploadDriveAfter", "loadScan", "scanId", "app_debug"})
public final class DetailViewModel extends androidx.lifecycle.AndroidViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.pocketscanner.data.FileStorageManager storage = null;
    @org.jetbrains.annotations.NotNull()
    private final com.pocketscanner.data.ScanRepository repository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.pocketscanner.domain.ExportPdfUseCase exportPdfUseCase = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<com.pocketscanner.ui.detail.DetailState> _state = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<com.pocketscanner.ui.detail.DetailState> state = null;
    @org.jetbrains.annotations.Nullable()
    private java.lang.String currentScanId;
    
    public DetailViewModel(@org.jetbrains.annotations.NotNull()
    android.app.Application application) {
        super(null);
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<com.pocketscanner.ui.detail.DetailState> getState() {
        return null;
    }
    
    /**
     * Loads a specific scan's details by its ID.
     */
    public final void loadScan(@org.jetbrains.annotations.NotNull()
    java.lang.String scanId) {
    }
    
    /**
     * Handles the PDF generation process. Can be configured to just save locally,
     * download to the public folder, share via other apps, or upload to Google Drive.
     */
    public final void exportPdf(boolean shareAfter, boolean downloadAfter, boolean uploadDriveAfter) {
    }
    
    /**
     * Copies the generated PDF to the device's public Downloads folder.
     * Uses MediaStore for modern Android compatibility (API 29+).
     */
    private final java.lang.Object downloadToPublicFolder(java.io.File file, java.lang.String displayName, kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    /**
     * Deletes the entire scan project and all its files.
     */
    public final void deleteScan() {
    }
}