package com.devanand.newsapp.domain.model

data class Article(
    val url: String,
    val title: String?,
    val description: String?,
    val imageUrl: String?,
    val publishedAt: String?,
    val sourceName: String?
)