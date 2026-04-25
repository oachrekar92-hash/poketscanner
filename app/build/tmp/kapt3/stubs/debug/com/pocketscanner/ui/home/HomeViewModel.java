package com.pocketscanner.ui.home;

/**
 * ViewModel for the Home screen. Manages the list of scans and coordinates
 * the saving and renaming process for new document scans.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0006\u0010\u001b\u001a\u00020\u001cJ\u000e\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\bJ\u0006\u0010\u001f\u001a\u00020\u001cJ\u0016\u0010 \u001a\u00020\u001c2\u0006\u0010!\u001a\u00020\b2\u0006\u0010\"\u001a\u00020\bJ\u0014\u0010#\u001a\u00020\u001c2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020%0\nR\u001c\u0010\u0005\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001c\u0010\f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001f\u0010\r\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00070\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\u0012\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u001f\u0010\u0017\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00070\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006&"}, d2 = {"Lcom/pocketscanner/ui/home/HomeViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "application", "Landroid/app/Application;", "(Landroid/app/Application;)V", "_navigateToReview", "Landroidx/lifecycle/MutableLiveData;", "Lcom/pocketscanner/ui/home/Event;", "", "_scans", "", "Lcom/pocketscanner/data/ScanFolder;", "_showRenameDialog", "navigateToReview", "Landroidx/lifecycle/LiveData;", "getNavigateToReview", "()Landroidx/lifecycle/LiveData;", "repository", "Lcom/pocketscanner/data/ScanRepository;", "getRepository", "()Lcom/pocketscanner/data/ScanRepository;", "scans", "getScans", "showRenameDialog", "getShowRenameDialog", "storage", "Lcom/pocketscanner/data/FileStorageManager;", "consumeResults", "", "deleteScan", "scanId", "loadScans", "renameScan", "oldId", "newName", "savePages", "uris", "Landroid/net/Uri;", "app_debug"})
public final class HomeViewModel extends androidx.lifecycle.AndroidViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.pocketscanner.data.FileStorageManager storage = null;
    @org.jetbrains.annotations.NotNull()
    private final com.pocketscanner.data.ScanRepository repository = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<java.util.List<com.pocketscanner.data.ScanFolder>> _scans = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<java.util.List<com.pocketscanner.data.ScanFolder>> scans = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<com.pocketscanner.ui.home.Event<java.lang.String>> _showRenameDialog = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<com.pocketscanner.ui.home.Event<java.lang.String>> showRenameDialog = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<com.pocketscanner.ui.home.Event<java.lang.String>> _navigateToReview = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<com.pocketscanner.ui.home.Event<java.lang.String>> navigateToReview = null;
    
    public HomeViewModel(@org.jetbrains.annotations.NotNull()
    android.app.Application application) {
        super(null);
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.pocketscanner.data.ScanRepository getRepository() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.List<com.pocketscanner.data.ScanFolder>> getScans() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<com.pocketscanner.ui.home.Event<java.lang.String>> getShowRenameDialog() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<com.pocketscanner.ui.home.Event<java.lang.String>> getNavigateToReview() {
        return null;
    }
    
    /**
     * Fetches all saved scans from the file system and updates the UI list.
     */
    public final void loadScans() {
    }
    
    /**
     * Resets navigation/dialog states to null to prevent accidental re-triggers.
     */
    public final void consumeResults() {
    }
    
    /**
     * Saves pages immediately from scanner URIs to permanent storage.
     * This is done immediately after scanning to avoid URI permission loss.
     */
    public final void savePages(@org.jetbrains.annotations.NotNull()
    java.util.List<? extends android.net.Uri> uris) {
    }
    
    /**
     * Renames a recently saved scan folder to the name provided by the user.
     * After renaming, it triggers the navigation to the Review screen.
     */
    public final void renameScan(@org.jetbrains.annotations.NotNull()
    java.lang.String oldId, @org.jetbrains.annotations.NotNull()
    java.lang.String newName) {
    }
    
    /**
     * Deletes a scan from storage and refreshes the list.
     */
    public final void deleteScan(@org.jetbrains.annotations.NotNull()
    java.lang.String scanId) {
    }
}