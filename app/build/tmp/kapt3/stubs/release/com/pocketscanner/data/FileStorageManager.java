package com.pocketscanner.data;

/**
 * Manages the physical storage of files on the device.
 * Handles creating directories, saving images, and saving PDF documents.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0006H\u0002J\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\rJ\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\u0012J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0010\u001a\u00020\rJ\u0016\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\rJ\u001e\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u001cJ\u0016\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0010\u001a\u00020\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\u00020\u00068BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0007\u0010\b\u00a8\u0006 "}, d2 = {"Lcom/pocketscanner/data/FileStorageManager;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "scansDir", "Ljava/io/File;", "getScansDir", "()Ljava/io/File;", "buildScanFolder", "Lcom/pocketscanner/data/ScanFolder;", "dir", "createScanId", "", "deleteScan", "", "scanId", "getAllScans", "", "getScan", "renameScan", "", "oldId", "newId", "savePage", "bitmap", "Landroid/graphics/Bitmap;", "pageIndex", "", "savePdf", "bytes", "", "app_release"})
public final class FileStorageManager {
    @org.jetbrains.annotations.NotNull()
    private final android.content.Context context = null;
    
    public FileStorageManager(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        super();
    }
    
    private final java.io.File getScansDir() {
        return null;
    }
    
    /**
     * Saves a bitmap as a JPEG image for a specific scan page.
     */
    @org.jetbrains.annotations.NotNull()
    public final java.io.File savePage(@org.jetbrains.annotations.NotNull()
    android.graphics.Bitmap bitmap, @org.jetbrains.annotations.NotNull()
    java.lang.String scanId, int pageIndex) {
        return null;
    }
    
    /**
     * Saves raw PDF bytes to a file. Uses the scanId as the filename 
     * so that the shared file has the correct name.
     */
    @org.jetbrains.annotations.NotNull()
    public final java.io.File savePdf(@org.jetbrains.annotations.NotNull()
    byte[] bytes, @org.jetbrains.annotations.NotNull()
    java.lang.String scanId) {
        return null;
    }
    
    /**
     * Scans the storage directory and returns a list of all saved scan folders.
     */
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.pocketscanner.data.ScanFolder> getAllScans() {
        return null;
    }
    
    /**
     * Retrieves data for a single scan folder by its ID (folder name).
     */
    @org.jetbrains.annotations.Nullable()
    public final com.pocketscanner.data.ScanFolder getScan(@org.jetbrains.annotations.NotNull()
    java.lang.String scanId) {
        return null;
    }
    
    /**
     * Renames an existing scan folder. Uses copy-and-delete fallback if direct rename fails.
     * Also renames the PDF file inside to match the new name.
     */
    public final boolean renameScan(@org.jetbrains.annotations.NotNull()
    java.lang.String oldId, @org.jetbrains.annotations.NotNull()
    java.lang.String newId) {
        return false;
    }
    
    /**
     * Deletes an entire scan folder and all its contents (images + PDF).
     */
    public final void deleteScan(@org.jetbrains.annotations.NotNull()
    java.lang.String scanId) {
    }
    
    /**
     * Creates a unique ID for a new scan using the current timestamp.
     */
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String createScanId() {
        return null;
    }
    
    /**
     * Helper function to convert a physical directory into a ScanFolder data object.
     */
    private final com.pocketscanner.data.ScanFolder buildScanFolder(java.io.File dir) {
        return null;
    }
}