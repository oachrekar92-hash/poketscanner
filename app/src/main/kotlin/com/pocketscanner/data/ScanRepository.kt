package com.pocketscanner.data

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

/**
 * High-level repository that coordinates data operations.
 * It sits between the ViewModels and the low-level FileStorageManager.
 */
class ScanRepository(
    private val context: Context,
    private val storage: FileStorageManager
) {

    // Simple pass-through methods to the storage manager
    fun getAllScans(): List<ScanFolder> = storage.getAllScans()
    fun getScan(scanId: String): ScanFolder? = storage.getScan(scanId)
    fun deleteScan(scanId: String) = storage.deleteScan(scanId)

    /**
     * Takes temporary URIs from the scanner and saves them as permanent JPEG files.
     * @param uris List of temporary image locations from ML Kit
     * @param customName Optional name provided by the user
     * @return The unique ID (folder name) where the scan is stored
     */
    suspend fun savePages(uris: List<Uri>, customName: String? = null): String = withContext(Dispatchers.IO) {
        // Use custom name or generate a timestamped one
        val scanId = if (!customName.isNullOrBlank()) {
            // Clean the name to remove any invalid file system characters
            customName.replace("[^a-zA-Z0-9\\s]".toRegex(), "_")
        } else {
            storage.createScanId()
        }

        // Process each page URI sequentially
        uris.forEachIndexed { index, uri ->
            val bitmap = decodeBitmapFromUri(uri)
            bitmap?.let { 
                storage.savePage(it, scanId, index)
                // Critical: Explicitly recycle the bitmap to free memory immediately
                it.recycle()
            }
        }
        scanId
    }

    /**
     * Saves a generated PDF byte array to the scan's folder.
     */
    suspend fun savePdf(scanId: String, bytes: ByteArray) = withContext(Dispatchers.IO) {
        storage.savePdf(bytes, scanId)
    }

    /**
     * Helper to convert a URI into a Bitmap that we can compress and save.
     */
    private fun decodeBitmapFromUri(uri: Uri): Bitmap? {
        return try {
            context.contentResolver.openInputStream(uri)?.use { stream ->
                BitmapFactory.decodeStream(stream)
            }
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }
}
