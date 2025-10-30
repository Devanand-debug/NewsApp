package com.devanand.newsapp.data.repository

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.devanand.newsapp.data.api.NewsApiService
import com.devanand.newsapp.data.db.ArticleDao
import com.devanand.newsapp.data.paging.NewsPagingSource
import com.devanand.newsapp.domain.model.Article
import com.devanand.newsapp.domain.repository.NewsRepository
import com.devanand.newsapp.util.toDomain
import com.devanand.newsapp.util.toEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class NewsRepositoryImpl @Inject constructor(
    private val api: NewsApiService,
    private val apiKey: String,
    private val dao: ArticleDao
): NewsRepository {

    override fun getNewsStream(query: String?): Flow<PagingData<Article>> {
        return Pager(
            config = PagingConfig(pageSize = 20, enablePlaceholders = false),
            pagingSourceFactory = { NewsPagingSource(api, apiKey, query) }
        ).flow
    }

    override suspend fun searchOnce(query: String): List<Article> {
        val resp = api.getTopHeadlines(apiKey = apiKey, q = query, page = 1, pageSize = 50)
        return resp.articles.map { it.toDomain() }
    }

    override suspend fun addBookmark(article: Article) = dao.insert(article.toEntity())

    override suspend fun removeBookmark(article: Article) = dao.delete(article.toEntity())

    override fun getBookmarks(): Flow<List<Article>> = dao.getBookmarks().map { list -> list.map { it.toDomain() } }

    override suspend fun isBookmarked(url: String): Boolean = dao.isBookmarked(url)
}
