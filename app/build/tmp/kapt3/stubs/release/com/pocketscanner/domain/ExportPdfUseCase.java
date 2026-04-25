package com.pocketscanner.domain;

/**
 * Use case responsible for generating a PDF document from a list of image files.
 * Uses the iText 7 library for PDF creation.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0086@\u00a2\u0006\u0002\u0010\b\u00a8\u0006\t"}, d2 = {"Lcom/pocketscanner/domain/ExportPdfUseCase;", "", "()V", "execute", "", "pages", "", "Ljava/io/File;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_release"})
public final class ExportPdfUseCase {
    
    public ExportPdfUseCase() {
        super();
    }
    
    /**
     * Takes a list of JPEG page files and returns a PDF as a ByteArray.
     * Each image is placed on its own A4 page, scaled to fit the page area.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object execute(@org.jetbrains.annotations.NotNull()
    java.util.List<? extends java.io.File> pages, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super byte[]> $completion) {
        return null;
    }
}