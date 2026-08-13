package com.example.newsapp.ui.articles

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.example.newsapp.data.model.ArticleDto
import com.example.newsapp.data.repository.NewsRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

@HiltViewModel
class ArticlesViewModel @Inject constructor(
    repository: NewsRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {
    val sourceId: String = savedStateHandle.get<String>("sourceId") ?: ""
    val sourceName: String = savedStateHandle.get<String>("sourceName") ?: "Articles"
    val articlesFlow: Flow<PagingData<ArticleDto>> = repository.getArticlesStream(sourceId).cachedIn(viewModelScope)
}