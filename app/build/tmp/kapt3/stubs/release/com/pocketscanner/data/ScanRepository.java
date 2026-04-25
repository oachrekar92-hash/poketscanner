package com.pocketscanner.data;

/**
 * High-level repository that coordinates data operations.
 * It sits between the ViewModels and the low-level FileStorageManager.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\nH\u0002J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\r\u001a\u00020\u000eJ(\u0010\u0013\u001a\u00020\u000e2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\n0\u00102\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u000eH\u0086@\u00a2\u0006\u0002\u0010\u0016J\u001e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u001aH\u0086@\u00a2\u0006\u0002\u0010\u001bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001c"}, d2 = {"Lcom/pocketscanner/data/ScanRepository;", "", "context", "Landroid/content/Context;", "storage", "Lcom/pocketscanner/data/FileStorageManager;", "(Landroid/content/Context;Lcom/pocketscanner/data/FileStorageManager;)V", "decodeBitmapFromUri", "Landroid/graphics/Bitmap;", "uri", "Landroid/net/Uri;", "deleteScan", "", "scanId", "", "getAllScans", "", "Lcom/pocketscanner/data/ScanFolder;", "getScan", "savePages", "uris", "customName", "(Ljava/util/List;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "savePdf", "Ljava/io/File;", "bytes", "", "(Ljava/lang/String;[BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_release"})
public final class ScanRepository {
    @org.jetbrains.annotations.NotNull()
    private final android.content.Context context = null;
    @org.jetbrains.annotations.NotNull()
    private final com.pocketscanner.data.FileStorageManager storage = null;
    
    public ScanRepository(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    com.pocketscanner.data.FileStorageManager storage) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.pocketscanner.data.ScanFolder> getAllScans() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.pocketscanner.data.ScanFolder getScan(@org.jetbrains.annotations.NotNull()
    java.lang.String scanId) {
        return null;
    }
    
    public final void deleteScan(@org.jetbrains.annotations.NotNull()
    java.lang.String scanId) {
    }
    
    /**
     * Takes temporary URIs from the scanner and saves them as permanent JPEG files.
     * @param uris List of temporary image locations from ML Kit
     * @param customName Optional name provided by the user
     * @return The unique ID (folder name) where the scan is stored
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object savePages(@org.jetbrains.annotations.NotNull()
    java.util.List<? extends android.net.Uri> uris, @org.jetbrains.annotations.Nullable()
    java.lang.String customName, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.String> $completion) {
        return null;
    }
    
    /**
     * Saves a generated PDF byte array to the scan's folder.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object savePdf(@org.jetbrains.annotations.NotNull()
    java.lang.String scanId, @org.jetbrains.annotations.NotNull()
    byte[] bytes, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.io.File> $completion) {
        return null;
    }
    
    /**
     * Helper to convert a URI into a Bitmap that we can compress and save.
     */
    private final android.graphics.Bitmap decodeBitmapFromUri(android.net.Uri uri) {
        return null;
    }
}