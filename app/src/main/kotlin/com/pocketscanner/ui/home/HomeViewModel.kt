package com.pocketscanner.ui.home

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.pocketscanner.data.FileStorageManager
import com.pocketscanner.data.ScanFolder
import com.pocketscanner.data.ScanRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

/**
 * Event wrapper for LiveData to ensure one-time actions (like navigation) 
 * are only handled once. This prevents "state leak" where a previous event
 * is re-triggered on device rotation or when returning to a screen.
 */
class Event<out T>(private val content: T) {
    var hasBeenHandled = false
        private set

    /**
     * Returns the content and prevents its use again.
     */
    fun getContentIfNotHandled(): T? {
        return if (hasBeenHandled) {
            null
        } else {
            hasBeenHandled = true
            content
        }
    }
}

/**
 * ViewModel for the Home screen. Manages the list of scans and coordinates
 * the saving and renaming process for new document scans.
 */
class HomeViewModel(application: Application) : AndroidViewModel(application) {

    // Low-level storage manager
    private val storage = FileStorageManager(application)
    // High-level repository for scan operations
    val repository = ScanRepository(application, storage)

    // Observable list of all saved scans
    private val _scans = MutableLiveData<List<ScanFolder>>()
    val scans: LiveData<List<ScanFolder>> = _scans

    // Single-shot event to trigger the "Rename" dialog in the UI
    private val _showRenameDialog = MutableLiveData<Event<String>?>()
    val showRenameDialog: LiveData<Event<String>?> = _showRenameDialog

    // Single-shot event to trigger navigation to the "Review" screen
    private val _navigateToReview = MutableLiveData<Event<String>?>()
    val navigateToReview: LiveData<Event<String>?> = _navigateToReview

    init {
        // Load initial data on startup
        loadScans()
    }

    /**
     * Fetches all saved scans from the file system and updates the UI list.
     */
    fun loadScans() {
        viewModelScope.launch {
            val result = withContext(Dispatchers.IO) { repository.getAllScans() }
            _scans.value = result
        }
    }

    /**
     * Resets navigation/dialog states to null to prevent accidental re-triggers.
     */
    fun consumeResults() {
        _showRenameDialog.value = null
        _navigateToReview.value = null
    }

    /**
     * Saves pages immediately from scanner URIs to permanent storage.
     * This is done immediately after scanning to avoid URI permission loss.
     */
    fun savePages(uris: List<android.net.Uri>) {
        viewModelScope.launch {
            try {
                // Save the images with a temporary timestamp name
                val scanId = withContext(Dispatchers.IO) { repository.savePages(uris, null) }
                // Trigger the rename dialog in the UI
                _showRenameDialog.value = Event(scanId)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    /**
     * Renames a recently saved scan folder to the name provided by the user.
     * After renaming, it triggers the navigation to the Review screen.
     */
    fun renameScan(oldId: String, newName: String) {
        viewModelScope.launch {
            // Sanitize the filename
            val cleanName = newName.trim().replace("[^a-zA-Z0-9]".toRegex(), "_")
            val finalId = withContext(Dispatchers.IO) {
                try {
                    if (cleanName.isNotEmpty() && cleanName != oldId) {
                        // Attempt physical folder rename
                        if (storage.renameScan(oldId, cleanName)) cleanName else oldId
                    } else {
                        oldId
                    }
                } catch (e: Exception) {
                    oldId // Fallback on error
                }
            }
            // Trigger navigation with the final folder name
            _navigateToReview.value = Event(finalId)
        }
    }

    /**
     * Deletes a scan from storage and refreshes the list.
     */
    fun deleteScan(scanId: String) {
        viewModelScope.launch {
            withContext(Dispatchers.IO) { repository.deleteScan(scanId) }
            loadScans()
        }
    }
}
