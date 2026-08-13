package com.example.newsapp.data.repository

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.example.newsapp.data.model.SourceDto
import com.example.newsapp.data.api.NewsApiService
import com.example.newsapp.data.model.ArticleDto
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import javax.inject.Inject

class NewsRepository @Inject constructor(
    private val apiService: NewsApiService
) {
    suspend fun getSources(category: String): Flow<Result<List<SourceDto>>> = flow {
        try {
            val response = apiService.getSources(category = category)
            if (response.isSuccessful && response.body() != null) {
                val sources = response.body()!!.sources
                emit(Result.success(sources))
            } else {
                emit(Result.failure(Exception(response.message())))
            }
        } catch (e: Exception) {
            emit(Result.failure(e))
        }
    }.flowOn(Dispatchers.IO)

    fun getArticlesStream(sourceId: String): Flow<PagingData<ArticleDto>> {
        return Pager(
            config = PagingConfig(
                pageSize = 20,
                enablePlaceholders = false
            ),
            pagingSourceFactory = { ArticlePagingSource(apiService, sourceId) }
        ).flow
    }
}