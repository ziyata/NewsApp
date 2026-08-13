package com.example.newsapp.ui.articles

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.paging.PagingDataAdapter
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.example.newsapp.data.model.ArticleDto
import com.example.newsapp.databinding.ItemArticleBinding

class ArticleAdapter(
    private val onItemClick: (String) -> Unit
) : PagingDataAdapter<ArticleDto, ArticleAdapter.ArticleViewHolder>(ArticleDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ArticleViewHolder {
        val binding = ItemArticleBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ArticleViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ArticleViewHolder, position: Int) {
        val article = getItem(position)
        if (article != null) {
            holder.bind(article)
        }
    }

    inner class ArticleViewHolder(private val binding: ItemArticleBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(article: ArticleDto) {
            binding.tvTitle.text = article.title
            binding.tvDate.text = article.publishedAt?.take(10)

            binding.ivArticleImage.load(article.urlToImage) {
                crossfade(true)
            }

            binding.root.setOnClickListener {
                onItemClick(article.url)
            }
        }
    }

    class ArticleDiffCallback : DiffUtil.ItemCallback<ArticleDto>() {
        override fun areItemsTheSame(oldItem: ArticleDto, newItem: ArticleDto) = oldItem.url == newItem.url
        override fun areContentsTheSame(oldItem: ArticleDto, newItem: ArticleDto) = oldItem == newItem
    }
}