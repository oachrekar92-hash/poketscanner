package com.pocketscanner.ui.home

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.pocketscanner.data.ScanFolder
import com.pocketscanner.databinding.ItemScanBinding

/**
 * Adapter for the list of saved scans on the Home screen.
 * Uses ListAdapter for efficient list updates and animations.
 */
class ScansAdapter(
    private val onClick: (ScanFolder) -> Unit, // Callback for single tap (open detail)
    private val onLongClick: (ScanFolder) -> Boolean // Callback for long press (delete)
) : ListAdapter<ScanFolder, ScansAdapter.ScanViewHolder>(DiffCallback) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ScanViewHolder {
        val binding = ItemScanBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ScanViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ScanViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    /**
     * ViewHolder that defines how each scan item is displayed in the list.
     */
    inner class ScanViewHolder(private val binding: ItemScanBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(scan: ScanFolder) {
            // Set document title and page count
            binding.tvTitle.text = scan.displayName
            binding.tvPageCount.text = scan.pageCountLabel
            
            // Set creation date and PDF status
            val status = if (scan.pdf != null) "PDF ready" else "Images only"
            binding.tvDate.text = "${scan.formattedDate} • $status"

            // Load the first page as a thumbnail using Glide
            scan.thumbnail?.let { thumb ->
                Glide.with(binding.ivThumbnail)
                    .load(thumb)
                    .centerCrop()
                    .placeholder(android.R.color.darker_gray)
                    .into(binding.ivThumbnail)
            }

            // Attach click listeners to the root view
            binding.root.setOnClickListener { onClick(scan) }
            binding.root.setOnLongClickListener { onLongClick(scan) }
        }
    }

    /**
     * Utility to help ListAdapter calculate the difference between two lists.
     */
    object DiffCallback : DiffUtil.ItemCallback<ScanFolder>() {
        override fun areItemsTheSame(old: ScanFolder, new: ScanFolder) = old.id == new.id
        override fun areContentsTheSame(old: ScanFolder, new: ScanFolder) = old == new
    }
}
