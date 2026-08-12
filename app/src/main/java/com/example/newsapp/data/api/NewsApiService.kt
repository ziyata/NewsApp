package com.example.newsapp.data.api

import com.example.newsapp.BuildConfig
import com.example.newsapp.data.model.SourceResponse
import com.example.newsapp.data.model.ArticleResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface NewsApiService {

    @GET("v2/top-headlines/sources")
    suspend fun getSources(
        @Query("category") category: String,
        @Query("apiKey") apiKey: String = "be5ad929032d466095e28371e49e0c53"
    ): Response<SourceResponse>

    @GET("v2/everything")
    suspend fun getArticles(
        @Query("sources") sources: String,
        @Query("q") query: String? = null,
        @Query("page") page: Int,
        @Query("pageSize") pageSize: Int = 20,
        @Query("apiKey") apiKey: String = "be5ad929032d466095e28371e49e0c53"
    ): Response<ArticleResponse>
}