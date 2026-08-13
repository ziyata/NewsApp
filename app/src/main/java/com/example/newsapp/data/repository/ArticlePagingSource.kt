package com.example.newsapp.data.repository

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.example.newsapp.data.api.NewsApiService
import com.example.newsapp.data.model.ArticleDto
import retrofit2.HttpException
import java.io.IOException

class ArticlePagingSource(
    private val apiService: NewsApiService,
    private val sourceId: String
) : PagingSource<Int, ArticleDto>() {

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, ArticleDto> {
        val page = params.key ?: 1
        return try {
            val response = apiService.getArticles(
                sources = sourceId,
                page = page,
                pageSize = params.loadSize
            )

            if (response.isSuccessful && response.body() != null) {
                val articles = response.body()!!.articles.filter {
                    it.title != "[Removed]"
                }

                LoadResult.Page(
                    data = articles,
                    prevKey = if (page == 1) null else page - 1,
                    nextKey = if (articles.isEmpty()) null else page + 1
                )
            } else {
                LoadResult.Error(Exception(response.message()))
            }
        } catch (e: IOException) {
            LoadResult.Error(e)
        } catch (e: HttpException) {
            LoadResult.Error(e)
        }
    }

    override fun getRefreshKey(state: PagingState<Int, ArticleDto>): Int? {
        return state.anchorPosition?.let { anchorPosition ->
            val anchorPage = state.closestPageToPosition(anchorPosition)
            anchorPage?.prevKey?.plus(1) ?: anchorPage?.nextKey?.minus(1)
        }
    }
}