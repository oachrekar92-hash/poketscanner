package com.pocketscanner.data

import android.content.Context
import android.graphics.Bitmap
import android.os.Environment
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/**
 * Manages the physical storage of files on the device.
 * Handles creating directories, saving images, and saving PDF documents.
 */
class FileStorageManager(private val context: Context) {

    // The root directory where all scans are stored
    private val scansDir: File
        get() {
            // Prefer external files dir (Documents) but fall back to internal if unavailable
            val baseDir = context.getExternalFilesDir(Environment.DIRECTORY_DOCUMENTS) 
                ?: context.filesDir
            return File(baseDir, "Scans").also { it.mkdirs() }
        }

    /**
     * Saves a bitmap as a JPEG image for a specific scan page.
     */
    fun savePage(bitmap: Bitmap, scanId: String, pageIndex: Int): File {
        val dir = File(scansDir, scanId).also { it.mkdirs() }
        val file = File(dir, "page_$pageIndex.jpg")
        file.outputStream().use {
            // Compress with 90% quality to balance size and clarity
            bitmap.compress(Bitmap.CompressFormat.JPEG, 90, it)
        }
        return file
    }

    /**
     * Saves raw PDF bytes to a file. Uses the scanId as the filename 
     * so that the shared file has the correct name.
     */
    fun savePdf(bytes: ByteArray, scanId: String): File {
        val dir = File(scansDir, scanId).also { it.mkdirs() }
        // Remove existing PDFs first to avoid multiple versions
        dir.listFiles { f -> f.extension == "pdf" }?.forEach { it.delete() }
        
        val file = File(dir, "$scanId.pdf")
        file.writeBytes(bytes)
        return file
    }

    /**
     * Scans the storage directory and returns a list of all saved scan folders.
     */
    fun getAllScans(): List<ScanFolder> {
        return scansDir.listFiles()
            ?.filter { it.isDirectory }
            ?.sortedByDescending { it.lastModified() }
            ?.map { dir -> buildScanFolder(dir) }
            ?: emptyList()
    }

    /**
     * Retrieves data for a single scan folder by its ID (folder name).
     */
    fun getScan(scanId: String): ScanFolder? {
        val dir = File(scansDir, scanId)
        if (!dir.exists()) return null
        return buildScanFolder(dir)
    }

    /**
     * Renames an existing scan folder. Uses copy-and-delete fallback if direct rename fails.
     * Also renames the PDF file inside to match the new name.
     */
    fun renameScan(oldId: String, newId: String): Boolean {
        val oldDir = File(scansDir, oldId)
        val newDir = File(scansDir, newId)
        
        if (!oldDir.exists()) return false
        if (newDir.exists() && oldDir.absolutePath != newDir.absolutePath) return false
        
        // Try direct rename first (fastest)
        if (oldDir.renameTo(newDir)) {
            // Also rename the PDF file inside if it exists
            val oldPdf = File(newDir, "$oldId.pdf")
            if (oldPdf.exists()) {
                oldPdf.renameTo(File(newDir, "$newId.pdf"))
            }
            return true
        }
        
        // Fallback: Manual copy
        return try {
            oldDir.copyRecursively(newDir, overwrite = true)
            // Rename PDF in the new location
            val oldPdf = File(newDir, "$oldId.pdf")
            if (oldPdf.exists()) {
                oldPdf.renameTo(File(newDir, "$newId.pdf"))
            }
            oldDir.deleteRecursively()
            true
        } catch (e: Exception) {
            false
        }
    }

    /**
     * Deletes an entire scan folder and all its contents (images + PDF).
     */
    fun deleteScan(scanId: String) {
        File(scansDir, scanId).deleteRecursively()
    }

    /**
     * Creates a unique ID for a new scan using the current timestamp.
     */
    fun createScanId(): String =
        "scan_${System.currentTimeMillis()}"

    /**
     * Helper function to convert a physical directory into a ScanFolder data object.
     */
    private fun buildScanFolder(dir: File): ScanFolder {
        // Collect all JPEG files as pages, case-insensitive
        val pages = dir.listFiles { f -> 
            val ext = f.extension.lowercase(Locale.getDefault())
            ext == "jpg" || ext == "jpeg"
        }?.sortedBy { it.name } ?: emptyList()

        // Find the PDF file (it should match the folder name)
        val pdfFile = dir.listFiles { f -> f.extension.lowercase(Locale.getDefault()) == "pdf" }?.firstOrNull()

        return ScanFolder(
            id = dir.name,
            pages = pages,
            pdf = pdfFile,
            createdAt = dir.lastModified()
        )
    }
}
