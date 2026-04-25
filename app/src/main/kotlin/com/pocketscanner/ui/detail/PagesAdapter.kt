package com.pocketscanner.ui.detail

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.pocketscanner.databinding.ItemPageBinding
import java.io.File

/**
 * Adapter for the list of scanned pages on the Detail screen.
 * Displays all pages of a single document in a vertical list.
 */
class PagesAdapter(private val pages: List<File>) :
    RecyclerView.Adapter<PagesAdapter.PageViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PageViewHolder {
        val binding = ItemPageBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return PageViewHolder(binding)
    }

    override fun onBindViewHolder(holder: PageViewHolder, position: Int) {
        holder.bind(pages[position], position + 1, pages.size)
    }

    override fun getItemCount(): Int = pages.size

    /**
     * ViewHolder that defines how each document page image is displayed.
     */
    inner class PageViewHolder(private val binding: ItemPageBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(file: File, pageNumber: Int, total: Int) {
            // Display page counter (e.g., "Page 1 of 5")
            binding.tvPageNumber.text = "Page $pageNumber of $total"
            
            // Load the full-size page image using Glide
            Glide.with(binding.ivPage)
                .load(file)
                .fitCenter()
                .placeholder(android.R.color.darker_gray)
                .into(binding.ivPage)
        }
    }
}
