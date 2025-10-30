package com.devanand.newsapp.domain.repository

import androidx.paging.PagingData
import com.devanand.newsapp.domain.model.Article
import kotlinx.coroutines.flow.Flow

interface NewsRepository {
    fun getNewsStream(query: String? = null): Flow<PagingData<Article>>
    suspend fun searchOnce(query: String): List<Article>
    suspend fun addBookmark(article: Article)
    suspend fun removeBookmark(article: Article)
    fun getBookmarks(): Flow<List<Article>>
    suspend fun isBookmarked(url: String): Boolean
}
