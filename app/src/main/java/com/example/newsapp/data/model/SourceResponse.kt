package com.example.newsapp.data.model

import com.google.gson.annotations.SerializedName

data class SourceResponse(
    @SerializedName("status") val status: String,
    @SerializedName("sources") val sources: List<SourceDto>
)

data class SourceDto(
    @SerializedName("id") val id: String?,
    @SerializedName("name") val name: String,
    @SerializedName("description") val description: String?,
    @SerializedName("url") val url: String?,
    @SerializedName("category") val category: String?
)