package com.example.newsapp.ui.sources

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.newsapp.data.model.SourceDto
import com.example.newsapp.databinding.ItemSourceBinding

class SourcesAdapter(
    private val onItemClick: (SourceDto) -> Unit
) : ListAdapter<SourceDto, SourcesAdapter.SourceViewHolder>(SourceDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SourceViewHolder {
        val binding = ItemSourceBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return SourceViewHolder(binding)
    }

    override fun onBindViewHolder(holder: SourceViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class SourceViewHolder(private val binding: ItemSourceBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(source: SourceDto) {
            binding.tvSourceName.text = source.name
            binding.tvSourceDesc.text = source.description
            binding.root.setOnClickListener { onItemClick(source) }
        }
    }

    class SourceDiffCallback : DiffUtil.ItemCallback<SourceDto>() {
        override fun areItemsTheSame(oldItem: SourceDto, newItem: SourceDto) = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: SourceDto, newItem: SourceDto) = oldItem == newItem
    }
}