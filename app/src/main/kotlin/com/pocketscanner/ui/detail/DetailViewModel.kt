package com.pocketscanner.ui.detail

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.pocketscanner.data.FileStorageManager
import com.pocketscanner.data.ScanFolder
import com.pocketscanner.data.ScanRepository
import com.pocketscanner.domain.ExportPdfUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

/**
 * Represents the various UI states for the Detail screen.
 */
sealed class DetailState {
    object Loading : DetailState()
    data class Loaded(val scan: ScanFolder) : DetailState()
    object Exporting : DetailState()
    data class PdfReady(val pdfPath: String) : DetailState()
    data class SharePdf(val pdfPath: String) : DetailState()
    data class UploadDrive(val pdfPath: String) : DetailState()
    object DownloadSuccess : DetailState()
    object Deleted : DetailState()
    data class Error(val message: String) : DetailState()
}

/**
 * ViewModel for the Detail screen. Manages document viewing, 
 * PDF generation (export/download/share), and deletion.
 */
class DetailViewModel(application: Application) : AndroidViewModel(application) {

    private val storage = FileStorageManager(application)
    private val repository = ScanRepository(application, storage)
    private val exportPdfUseCase = ExportPdfUseCase()

    private val _state = MutableLiveData<DetailState>()
    val state: LiveData<DetailState> = _state

    private var currentScanId: String? = null

    /**
     * Loads a specific scan's details by its ID.
     */
    fun loadScan(scanId: String) {
        currentScanId = scanId
        viewModelScope.launch {
            _state.value = DetailState.Loading
            val scan = withContext(Dispatchers.IO) { repository.getScan(scanId) }
            _state.value = if (scan != null) DetailState.Loaded(scan)
            else DetailState.Error("Scan not found")
        }
    }

    /**
     * Handles the PDF generation process. Can be configured to just save locally,
     * download to the public folder, share via other apps, or upload to Google Drive.
     */
    fun exportPdf(
        shareAfter: Boolean = false, 
        downloadAfter: Boolean = false,
        uploadDriveAfter: Boolean = false
    ) {
        val scanId = currentScanId ?: return
        viewModelScope.launch {
            _state.value = DetailState.Exporting
            try {
                // Fetch the scan data
                val scan = withContext(Dispatchers.IO) { repository.getScan(scanId) }
                    ?: throw Exception("Scan not found")

                // Generate raw PDF bytes
                val pdfBytes = exportPdfUseCase.execute(scan.pages)
                // Save the PDF bytes to a permanent file
                val pdfFile = withContext(Dispatchers.IO) {
                    repository.savePdf(scanId, pdfBytes)
                }

                // Determine the next action based on the parameters
                if (downloadAfter) {
                    downloadToPublicFolder(pdfFile, scan.displayName)
                } else if (shareAfter) {
                    _state.value = DetailState.SharePdf(pdfFile.absolutePath)
                } else if (uploadDriveAfter) {
                    _state.value = DetailState.UploadDrive(pdfFile.absolutePath)
                } else {
                    _state.value = DetailState.PdfReady(pdfFile.absolutePath)
                }

            } catch (e: Exception) {
                _state.value = DetailState.Error("Operation failed: ${e.message}")
            }
        }
    }

    /**
     * Copies the generated PDF to the device's public Downloads folder.
     * Uses MediaStore for modern Android compatibility (API 29+).
     */
    private suspend fun downloadToPublicFolder(file: java.io.File, displayName: String) = withContext(Dispatchers.IO) {
        try {
            val resolver = getApplication<Application>().contentResolver
            val fileName = "${displayName.replace(":", "_").replace(" ", "_")}.pdf"
            
            val uri = if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.Q) {
                // Modern Android: Use MediaStore.Downloads
                val contentValues = android.content.ContentValues().apply {
                    put(android.provider.MediaStore.MediaColumns.DISPLAY_NAME, fileName)
                    put(android.provider.MediaStore.MediaColumns.MIME_TYPE, "application/pdf")
                    put(android.provider.MediaStore.MediaColumns.RELATIVE_PATH, android.os.Environment.DIRECTORY_DOWNLOADS)
                }
                resolver.insert(android.provider.MediaStore.Downloads.EXTERNAL_CONTENT_URI, contentValues)
            } else {
                // Older Android: Manual copy to public Downloads directory
                val publicDir = android.os.Environment.getExternalStoragePublicDirectory(android.os.Environment.DIRECTORY_DOWNLOADS)
                val destFile = java.io.File(publicDir, fileName)
                file.copyTo(destFile, overwrite = true)
                // Notify system to index the new file
                android.media.MediaScannerConnection.scanFile(getApplication(), arrayOf(destFile.absolutePath), null, null)
                android.net.Uri.fromFile(destFile)
            }

            // Write the actual bytes to the destination URI
            if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.Q && uri != null) {
                resolver.openOutputStream(uri)?.use { outputStream ->
                    file.inputStream().use { inputStream ->
                        inputStream.copyTo(outputStream)
                    }
                }
            } else if (uri == null) {
                throw Exception("Failed to save file")
            }

            _state.postValue(DetailState.DownloadSuccess)
        } catch (e: Exception) {
            _state.postValue(DetailState.Error("Download failed: ${e.message}"))
        }
    }

    /**
     * Deletes the entire scan project and all its files.
     */
    fun deleteScan() {
        val scanId = currentScanId ?: return
        viewModelScope.launch {
            withContext(Dispatchers.IO) { repository.deleteScan(scanId) }
            _state.value = DetailState.Deleted
        }
    }
}
