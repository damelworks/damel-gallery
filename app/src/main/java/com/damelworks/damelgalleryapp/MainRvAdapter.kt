package com.damelworks.damelgalleryapp

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.damelworks.damelgalleryapp.databinding.MainRvGridItemBinding

class MainRvAdapter: ListAdapter<DamelPicture, MainRvAdapter.ViewHolder>(DIFF_CALLBACK) {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MainRvAdapter.ViewHolder {
        val binding = MainRvGridItemBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        val width = parent.measuredWidth / 4
        val height = parent.measuredHeight / 8
        binding.root.layoutParams = RecyclerView.LayoutParams(width, height)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: MainRvAdapter.ViewHolder, position: Int) {
        val image = getItem(position)
        holder.bind(image)
    }

    inner class ViewHolder(val binding: MainRvGridItemBinding): RecyclerView.ViewHolder(binding.root) {
        fun bind (damelPicture: DamelPicture) {
            binding.apply {
                Glide.with(picItem.context)
                    .load(damelPicture.image)
                    .placeholder(R.drawable.baseline_broken_image_24)
                    .into(binding.picItem)
            }
        }
    }

    companion object {
        val DIFF_CALLBACK = object : DiffUtil.ItemCallback<DamelPicture>() {
            override fun areItemsTheSame(oldItem: DamelPicture, newItem: DamelPicture): Boolean {
                return oldItem.image == newItem.image
            }

            override fun areContentsTheSame(oldItem: DamelPicture, newItem: DamelPicture): Boolean {
                return oldItem == newItem
            }
        }
    }
}