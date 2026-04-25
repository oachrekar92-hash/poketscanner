package com.pocketscanner.ui.review

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.FileProvider
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.viewpager2.widget.ViewPager2
import com.google.android.material.snackbar.Snackbar
import com.google.android.material.tabs.TabLayoutMediator
import com.pocketscanner.R
import com.pocketscanner.databinding.FragmentReviewBinding
import java.io.File

/**
 * Screen that allows the user to review the pages they just scanned.
 * Displays a swipeable view of images before they go back to the home screen.
 */
class ReviewFragment : Fragment() {

    private var _binding: FragmentReviewBinding? = null
    private val binding get() = _binding!!

    private val viewModel: ReviewViewModel by viewModels()

    private lateinit var scanId: String
    private var scanFolder: com.pocketscanner.data.ScanFolder? = null

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentReviewBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Get the scan ID from arguments
        val id = arguments?.getString("scanId")
        if (id == null) {
            findNavController().navigateUp()
            return
        }
        this.scanId = id

        setupToolbar()
        observeState()
        
        // Load the recently saved scan to display its pages
        loadScan()
        setupButtons()
    }

    private fun loadScan() {
        showLoading("Opening scan folder…")
        viewModel.loadScan(scanId)
        
        // Remove previous observers to prevent loops
        viewModel.scan.removeObservers(viewLifecycleOwner)
        
        viewModel.scan.observe(viewLifecycleOwner) { scan ->
            if (scan != null) {
                if (scan.pages.isNotEmpty()) {
                    hideLoading()
                    this.scanFolder = scan
                    setupViewPager(scan.pages)
                } else {
                    // Show error if pages are still empty after 1 second
                    binding.tvLoadingMsg.text = "Error: No images found in folder."
                    binding.loadingOverlay.postDelayed({
                        if (isAdded && scanFolder == null) {
                            Snackbar.make(binding.root, "Could not load images. Please go back and try again.", Snackbar.LENGTH_LONG).show()
                        }
                    }, 2000)
                }
            }
        }
    }

    private fun setupToolbar() {
        binding.toolbar.setNavigationOnClickListener {
            findNavController().navigateUp()
        }
    }

    private fun setupViewPager(pages: List<File>) {
        val adapter = PageImageAdapter(pages)
        binding.viewPager.adapter = adapter
        
        // Optimize ViewPager2 for high-res images
        binding.viewPager.offscreenPageLimit = 1
        binding.viewPager.setBackgroundColor(android.graphics.Color.WHITE)

        TabLayoutMediator(binding.tabDots, binding.viewPager) { _, _ -> }.attach()
    }

    private fun setupButtons() {
        binding.btnSave.setOnClickListener {
            // Document is already saved to disk, so this just takes the user home
            findNavController().navigate(R.id.action_review_to_home)
        }

        binding.btnSharePdf.setOnClickListener {
            // Triggers the PDF creation and then opens the share sheet
            scanFolder?.let {
                viewModel.exportAndSharePdf(it.id, it.pages)
            }
        }
    }

    private fun observeState() {
        viewModel.state.observe(viewLifecycleOwner) { state ->
            when (state) {
                is ReviewState.Idle -> hideLoading()

                is ReviewState.Saving -> showLoading("Saving pages…")

                is ReviewState.Saved -> {
                    hideLoading()
                    Snackbar.make(binding.root, "Scan saved!", Snackbar.LENGTH_SHORT).show()
                    if (isAdded) {
                        binding.root.postDelayed({
                            try {
                                findNavController().navigate(R.id.action_review_to_home)
                            } catch (e: Exception) {
                                e.printStackTrace()
                            }
                        }, 800)
                    }
                }

                is ReviewState.ExportingPdf -> showLoading("Exporting PDF…")

                is ReviewState.PdfReady -> {
                    hideLoading()
                    sharePdf(state.pdfPath)
                }

                is ReviewState.Error -> {
                    hideLoading()
                    Snackbar.make(binding.root, state.message, Snackbar.LENGTH_LONG).show()
                }
            }
        }
    }

    private fun sharePdf(pdfPath: String) {
        val file = File(pdfPath)
        if (!file.exists()) {
            Snackbar.make(binding.root, "PDF file not found", Snackbar.LENGTH_SHORT).show()
            return
        }

        val uri = FileProvider.getUriForFile(
            requireContext(),
            "${requireContext().packageName}.provider",
            file
        )

        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "application/pdf"
            putExtra(Intent.EXTRA_STREAM, uri)
            putExtra(Intent.EXTRA_SUBJECT, "Scanned Document")
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }

        startActivity(Intent.createChooser(intent, "Share PDF via"))
    }

    private fun showLoading(message: String) {
        binding.loadingOverlay.visibility = View.VISIBLE
        binding.tvLoadingMsg.text = message
        binding.btnSave.isEnabled = false
        binding.btnSharePdf.isEnabled = false
    }

    private fun hideLoading() {
        binding.loadingOverlay.visibility = View.GONE
        binding.btnSave.isEnabled = true
        binding.btnSharePdf.isEnabled = true
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
