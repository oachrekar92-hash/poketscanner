package com.pocketscanner.domain

import com.itextpdf.io.image.ImageDataFactory
import com.itextpdf.kernel.geom.PageSize
import com.itextpdf.kernel.pdf.PdfDocument
import com.itextpdf.kernel.pdf.PdfWriter
import com.itextpdf.layout.Document
import com.itextpdf.layout.element.AreaBreak
import com.itextpdf.layout.element.Image
import com.itextpdf.layout.properties.AreaBreakType
import com.itextpdf.layout.properties.HorizontalAlignment
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.ByteArrayOutputStream
import java.io.File

/**
 * Use case responsible for generating a PDF document from a list of image files.
 * Uses the iText 7 library for PDF creation.
 */
class ExportPdfUseCase {

    /**
     * Takes a list of JPEG page files and returns a PDF as a ByteArray.
     * Each image is placed on its own A4 page, scaled to fit the page area.
     */
    suspend fun execute(pages: List<File>): ByteArray = withContext(Dispatchers.IO) {
        val outputStream = ByteArrayOutputStream()
        // Initialize iText 7 PDF writer and document
        val writer = PdfWriter(outputStream)
        val pdf = PdfDocument(writer)
        val document = Document(pdf, PageSize.A4)
        // Remove margins to allow the image to fill the page
        document.setMargins(0f, 0f, 0f, 0f)

        // Process only existing files
        pages.filter { it.exists() }.forEachIndexed { index, file ->
            // Add a new page break for every page after the first one
            if (index > 0) {
                document.add(AreaBreak(AreaBreakType.NEXT_PAGE))
            }
            
            // Create an image element from the file path
            val imageData = ImageDataFactory.create(file.absolutePath)
            val image = Image(imageData)
            
            // Scale the image to fit within an A4 page's dimensions
            image.scaleToFit(PageSize.A4.width, PageSize.A4.height)
            image.setHorizontalAlignment(HorizontalAlignment.CENTER)
            
            // Add the image to the layout document
            document.add(image)
        }

        // Finalize the document and return the raw bytes
        document.close()
        outputStream.toByteArray()
    }
}
