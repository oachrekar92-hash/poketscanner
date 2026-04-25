package com.pocketscanner.ui.detail

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AlertDialog
import androidx.core.content.FileProvider
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.android.material.snackbar.Snackbar
import com.pocketscanner.R
import com.pocketscanner.databinding.FragmentDetailBinding
import java.io.File

/**
 * Screen that displays the details of a saved scan, including all its pages.
 * Allows the user to re-export the PDF, share it, or download it to the device.
 */
class DetailFragment : Fragment() {

    private var _binding: FragmentDetailBinding? = null
    private val binding get() = _binding!!

    private val viewModel: DetailViewModel by viewModels()

    private var scanId: String? = null

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Retrieve the scan ID passed from the previous screen
        scanId = arguments?.getString("scanId")
        val currentId = scanId
        if (currentId == null) {
            findNavController().navigateUp()
            return
        }

        // Load the scan details
        viewModel.loadScan(currentId)

        setupToolbar()
        setupButtons()
        observeState()
    }

    private fun setupToolbar() {
        binding.toolbar.setNavigationOnClickListener {
            findNavController().navigateUp()
        }

        // Handle menu items (like Delete)
        binding.toolbar.setOnMenuItemClickListener { item ->
            when (item.itemId) {
                R.id.action_delete -> {
                    confirmDelete()
                    true
                }
                else -> false
            }
        }
    }

    private fun setupButtons() {
        // Generates the PDF but stays on this screen
        binding.btnExportPdf.setOnClickListener {
            viewModel.exportPdf()
        }

        // Generates the PDF and then moves it to the public Downloads folder
        binding.btnDownloadPdf.setOnClickListener {
            viewModel.exportPdf(downloadAfter = true)
        }

        // Specifically targets Google Drive for upload
        binding.btnUploadDrive.setOnClickListener {
            viewModel.exportPdf(uploadDriveAfter = true)
        }

        // Generates the PDF and then opens the Android Share sheet
        binding.btnSharePdf.setOnClickListener {
            viewModel.exportPdf(shareAfter = true)
        }
    }

    /**
     * Responds to state changes from the ViewModel to update the UI.
     */
    private fun observeState() {
        viewModel.state.observe(viewLifecycleOwner) { state ->
            when (state) {
                is DetailState.Loading -> showLoading()

                is DetailState.Loaded -> {
                    hideLoading()
                    // Display pages in a list
                    val adapter = PagesAdapter(state.scan.pages)
                    binding.rvPages.layoutManager = LinearLayoutManager(requireContext())
                    binding.rvPages.adapter = adapter
                    binding.toolbar.title = state.scan.displayName

                    // Update button text based on PDF existence
                    binding.btnExportPdf.text = if (state.scan.pdf != null)
                        "Re-export PDF" else getString(R.string.export_pdf)
                }

                is DetailState.Exporting -> showLoading()

                is DetailState.PdfReady -> {
                    hideLoading()
                    Snackbar.make(binding.root, "PDF exported!", Snackbar.LENGTH_SHORT).show()
                    scanId?.let { viewModel.loadScan(it) }
                }

                is DetailState.SharePdf -> {
                    hideLoading()
                    sharePdf(state.pdfPath)
                }

                is DetailState.UploadDrive -> {
                    hideLoading()
                    uploadToDrive(state.pdfPath)
                }

                is DetailState.DownloadSuccess -> {
                    hideLoading()
                    Snackbar.make(binding.root, "PDF saved to Downloads folder", Snackbar.LENGTH_LONG).show()
                }

                is DetailState.Deleted -> {
                    // Go back to the home screen after deletion
                    findNavController().navigateUp()
                }

                is DetailState.Error -> {
                    hideLoading()
                    Snackbar.make(binding.root, state.message, Snackbar.LENGTH_LONG).show()
                }
            }
        }
    }

    /**
     * Opens the system share sheet to share the generated PDF file.
     */
    private fun sharePdf(pdfPath: String) {
        val file = File(pdfPath)
        if (!file.exists()) {
            Snackbar.make(binding.root, "PDF not found. Export it first.", Snackbar.LENGTH_SHORT).show()
            return
        }

        // Create a content URI so other apps can read our private file
        val uri = FileProvider.getUriForFile(
            requireContext(),
            "${requireContext().packageName}.provider",
            file
        )

        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "application/pdf"
            putExtra(Intent.EXTRA_STREAM, uri)
            putExtra(Intent.EXTRA_SUBJECT, "Scanned Document - PocketScanner")
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }

        // Show the native Android share dialog
        startActivity(Intent.createChooser(intent, "Share PDF via"))
    }

    /**
     * Opens the system share sheet specifically filtered for Google Drive.
     */
    private fun uploadToDrive(pdfPath: String) {
        val file = File(pdfPath)
        if (!file.exists()) return

        val uri = FileProvider.getUriForFile(
            requireContext(),
            "${requireContext().packageName}.provider",
            file
        )

        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "application/pdf"
            putExtra(Intent.EXTRA_STREAM, uri)
            // Target Google Drive package directly
            setPackage("com.google.android.apps.docs")
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }

        try {
            startActivity(intent)
        } catch (e: Exception) {
            // Fallback to normal share if Drive app is not installed
            Snackbar.make(binding.root, "Google Drive app not found. Opening Share menu...", Snackbar.LENGTH_LONG).show()
            sharePdf(pdfPath)
        }
    }

    private fun confirmDelete() {
        AlertDialog.Builder(requireContext())
            .setTitle(R.string.delete_confirm)
            .setMessage(R.string.delete_confirm_msg)
            .setPositiveButton(R.string.delete) { _, _ -> viewModel.deleteScan() }
            .setNegativeButton(R.string.cancel, null)
            .show()
    }

    private fun showLoading() {
        binding.btnExportPdf.isEnabled = false
        binding.btnDownloadPdf.isEnabled = false
        binding.btnUploadDrive.isEnabled = false
        binding.btnSharePdf.isEnabled = false
    }

    private fun hideLoading() {
        binding.btnExportPdf.isEnabled = true
        binding.btnDownloadPdf.isEnabled = true
        binding.btnUploadDrive.isEnabled = true
        binding.btnSharePdf.isEnabled = true
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
