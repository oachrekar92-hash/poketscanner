package com.pocketscanner.data

import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/**
 * Data class representing a scan project/folder.
 * Holds references to all page images and the final PDF document.
 */
data class ScanFolder(
    val id: String, // The unique ID/folder name (e.g., "Rent Receipt" or "scan_123")
    val pages: List<File>, // List of JPEG files representing each page
    val pdf: File?, // Reference to the generated PDF file, if it exists
    val createdAt: Long // Timestamp of when the folder was created
) {
    /**
     * The name shown in the UI. 
     * If the ID is a custom name (from the user), it shows that.
     * Otherwise, it formats the creation date nicely.
     */
    val displayName: String
        get() = if (id.startsWith("scan_")) {
            SimpleDateFormat("MMM dd, yyyy  hh:mm a", Locale.getDefault())
                .format(Date(createdAt))
        } else {
            id
        }

    /**
     * Always returns the formatted creation date for secondary display.
     */
    val formattedDate: String
        get() = SimpleDateFormat("MMM dd, yyyy  hh:mm a", Locale.getDefault())
            .format(Date(createdAt))

    /**
     * The first page image used as a preview thumbnail in the list.
     */
    val thumbnail: File? get() = pages.firstOrNull()

    val pageCount: Int get() = pages.size

    /**
     * Returns a string like "1 page" or "5 pages".
     */
    val pageCountLabel: String
        get() = if (pageCount == 1) "1 page" else "$pageCount pages"
}
