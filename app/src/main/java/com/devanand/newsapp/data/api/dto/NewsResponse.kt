package com.devanand.newsapp.data.api.dto

data class NewsResponse(
    val status: String,
    val totalResults: Int,
    val articles: List<ArticleDto>
)
