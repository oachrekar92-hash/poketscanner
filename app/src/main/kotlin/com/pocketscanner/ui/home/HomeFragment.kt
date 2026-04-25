package com.pocketscanner.ui.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.activity.result.IntentSenderRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.GridLayoutManager
import com.google.android.material.snackbar.Snackbar
import com.google.mlkit.vision.documentscanner.GmsDocumentScannerOptions
import com.google.mlkit.vision.documentscanner.GmsDocumentScannerOptions.RESULT_FORMAT_JPEG
import com.google.mlkit.vision.documentscanner.GmsDocumentScannerOptions.SCANNER_MODE_FULL
import com.google.mlkit.vision.documentscanner.GmsDocumentScanning
import com.google.mlkit.vision.documentscanner.GmsDocumentScanningResult
import com.pocketscanner.R
import com.pocketscanner.data.ScanFolder
import com.pocketscanner.databinding.FragmentHomeBinding
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    private val viewModel: HomeViewModel by viewModels()

    private val scannerLauncher = registerForActivityResult(
        ActivityResultContracts.StartIntentSenderForResult()
    ) { result ->
        if (result.resultCode == android.app.Activity.RESULT_OK) {
            try {
                val data = result.data ?: return@registerForActivityResult
                val scanResult = GmsDocumentScanningResult.fromActivityResultIntent(data)
                val uris = scanResult?.pages?.map { it.imageUri } ?: return@registerForActivityResult
                
                if (uris.isNotEmpty()) {
                    binding.loadingOverlay.visibility = View.VISIBLE
                    viewModel.savePages(uris)
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
        setupFab()
        observeData()
    }

    private fun observeData() {
        // Observe list of scans
        viewModel.scans.observe(viewLifecycleOwner) { scans ->
            (binding.rvScans.adapter as? ScansAdapter)?.submitList(scans)
            binding.emptyState.visibility = if (scans.isEmpty()) View.VISIBLE else View.GONE
            binding.rvScans.visibility = if (scans.isEmpty()) View.GONE else View.VISIBLE
        }

        // Show rename dialog EVENT (Single shot)
        viewModel.showRenameDialog.observe(viewLifecycleOwner) { event ->
            event?.getContentIfNotHandled()?.let { scanId ->
                binding.loadingOverlay.visibility = View.GONE
                showRenameDialog(scanId)
            }
        }

        // Navigate to review screen EVENT (Single shot)
        viewModel.navigateToReview.observe(viewLifecycleOwner) { event ->
            event?.getContentIfNotHandled()?.let { scanId ->
                // IMPORTANT: Wipe the success signal immediately
                viewModel.consumeResults()
                
                val args = Bundle().apply { putString("scanId", scanId) }

                // Post with a generous delay to ensure the Rename Dialog is fully gone
                // and the file system has settled after the rename.
                binding.root.postDelayed({
                    if (isAdded) {
                        try {
                            binding.loadingOverlay.visibility = View.GONE
                            val navController = findNavController()
                            if (navController.currentDestination?.id == R.id.homeFragment) {
                                navController.navigate(R.id.action_home_to_review, args)
                            }
                        } catch (e: Exception) {
                            e.printStackTrace()
                            binding.loadingOverlay.visibility = View.GONE
                        }
                    }
                }, 500)
            }
        }
    }

    private fun showRenameDialog(oldId: String) {
        val defaultName = "Scan_" + SimpleDateFormat("yyyyMMdd_HHmm", Locale.getDefault()).format(Date())
        val input = android.widget.EditText(requireContext()).apply {
            setText(defaultName)
            setSelectAllOnFocus(true)
            setPadding(48, 32, 48, 32)
        }

        AlertDialog.Builder(requireContext())
            .setTitle("Name your document")
            .setView(input)
            .setCancelable(false)
            .setPositiveButton("Save") { _, _ ->
                val name = input.text.toString().trim()
                binding.loadingOverlay.visibility = View.VISIBLE
                viewModel.renameScan(oldId, if (name.isEmpty()) defaultName else name)
            }
            .setNegativeButton("Skip") { _, _ ->
                viewModel.renameScan(oldId, oldId)
            }
            .show()
    }

    override fun onResume() {
        super.onResume()
        viewModel.loadScans()
    }

    private fun setupRecyclerView() {
        val adapter = ScansAdapter(
            onClick = { scan -> openScanDetail(scan) },
            onLongClick = { scan -> showDeleteDialog(scan); true }
        )
        binding.rvScans.layoutManager = GridLayoutManager(requireContext(), 2)
        binding.rvScans.adapter = adapter
    }

    private fun setupFab() {
        binding.fabScan.setOnClickListener { launchScanner() }
    }

    private fun launchScanner() {
        val options = GmsDocumentScannerOptions.Builder()
            .setScannerMode(SCANNER_MODE_FULL)
            .setResultFormats(RESULT_FORMAT_JPEG)
            .setPageLimit(20)
            .build()

        GmsDocumentScanning.getClient(options).getStartScanIntent(requireActivity())
            .addOnSuccessListener { intentSender ->
                scannerLauncher.launch(IntentSenderRequest.Builder(intentSender).build())
            }
            .addOnFailureListener { e ->
                Snackbar.make(binding.root, "Failed: ${e.message}", Snackbar.LENGTH_LONG).show()
            }
    }

    private fun openScanDetail(scan: ScanFolder) {
        val args = Bundle().apply { putString("scanId", scan.id) }
        if (findNavController().currentDestination?.id == R.id.homeFragment) {
            findNavController().navigate(R.id.action_home_to_detail, args)
        }
    }

    private fun showDeleteDialog(scan: ScanFolder) {
        AlertDialog.Builder(requireContext())
            .setTitle(R.string.delete_confirm)
            .setMessage(R.string.delete_confirm_msg)
            .setPositiveButton(R.string.delete) { _, _ ->
                viewModel.deleteScan(scan.id)
            }
            .setNegativeButton(R.string.cancel, null)
            .show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
