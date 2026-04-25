package com.pocketscanner.ui

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.google.android.material.snackbar.Snackbar
import com.pocketscanner.databinding.ActivityMainBinding

/**
 * Single Activity that hosts all fragments in the app.
 * Includes a global crash handler to help debug "PocketScanner isn't responding" errors.
 */
class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    private val requestCameraPermission = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (!granted) {
            Snackbar.make(
                binding.root,
                "Camera permission is required to scan documents.",
                Snackbar.LENGTH_LONG
            ).show()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Catch any silent crashes and show a detailed dialog
        setupGlobalCrashHandler()
        
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        requestCameraIfNeeded()
    }

    private fun setupGlobalCrashHandler() {
        val oldHandler = Thread.getDefaultUncaughtExceptionHandler()
        Thread.setDefaultUncaughtExceptionHandler { _, throwable ->
            runOnUiThread {
                MaterialAlertDialogBuilder(this)
                    .setTitle("App Error Detected")
                    .setMessage("Sorry, the app encountered a problem:\n\n${throwable.localizedMessage ?: "Unknown Error"}\n\nTrace: ${throwable.stackTrace.firstOrNull()}")
                    .setPositiveButton("Close", null)
                    .show()
            }
            throwable.printStackTrace()
            // Optional: call oldHandler?.uncaughtException(thread, throwable) if you want it to actually close
        }
    }

    private fun requestCameraIfNeeded() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA)
            != PackageManager.PERMISSION_GRANTED
        ) {
            requestCameraPermission.launch(Manifest.permission.CAMERA)
        }
    }
}
