package com.devanand.newsapp.util

import com.devanand.newsapp.data.api.dto.ArticleDto
import com.devanand.newsapp.data.db.ArticleEntity
import com.devanand.newsapp.domain.model.Article

fun ArticleDto.toDomain() = Article(
    url = this.url,
    title = this.title,
    description = this.description,
    imageUrl = this.urlToImage,
    publishedAt = this.publishedAt,
    sourceName = this.source?.name
)

fun ArticleEntity.toDomain() = Article(
    url = this.url,
    title = this.title,
    description = this.description,
    imageUrl = this.imageUrl,
    publishedAt = this.publishedAt,
    sourceName = this.sourceName
)

fun Article.toEntity() = ArticleEntity(
    url = this.url,
    title = this.title,
    description = this.description,
    imageUrl = this.imageUrl,
    publishedAt = this.publishedAt,
    sourceName = this.sourceName
)
