package com.pocketscanner.ui.review

import android.net.Uri
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.pocketscanner.databinding.ItemPageBinding
import java.io.File

class PageImageAdapter(private val files: List<File>) :
    RecyclerView.Adapter<PageImageAdapter.PageViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PageViewHolder {
        val binding = ItemPageBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return PageViewHolder(binding)
    }

    override fun onBindViewHolder(holder: PageViewHolder, position: Int) {
        holder.bind(files[position], position + 1, files.size)
    }

    override fun getItemCount(): Int = files.size

    inner class PageViewHolder(private val binding: ItemPageBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(file: File, pageNumber: Int, total: Int) {
            binding.tvPageNumber.text = "Page $pageNumber of $total"
            Glide.with(binding.ivPage)
                .load(file)
                .fitCenter()
                // Downsample image to prevent memory freeze (ANR)
                .override(1200, 1600)
                .format(com.bumptech.glide.load.DecodeFormat.PREFER_RGB_565)
                .diskCacheStrategy(com.bumptech.glide.load.engine.DiskCacheStrategy.NONE)
                .skipMemoryCache(true)
                .placeholder(android.R.color.darker_gray)
                .into(binding.ivPage)
        }
    }
}
