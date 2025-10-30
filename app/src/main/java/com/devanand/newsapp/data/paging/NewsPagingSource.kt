package com.devanand.newsapp.data.paging

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.devanand.newsapp.data.api.NewsApiService
import com.devanand.newsapp.domain.model.Article
import com.devanand.newsapp.util.toDomain

class NewsPagingSource(
    private val api: NewsApiService,
    private val apiKey: String,
    private val query: String? = null
): PagingSource<Int, Article>() {

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, Article> {
        val page = params.key ?: 1
        return try {
            val response = api.getTopHeadlines(apiKey = apiKey, page = page, pageSize = params.loadSize, q = query)
            val articles = response.articles.map { it.toDomain() }
            val nextKey = if (articles.isEmpty()) null else page + 1
            LoadResult.Page(data = articles, prevKey = if (page == 1) null else page - 1, nextKey = nextKey)
        } catch (e: Exception) {
            LoadResult.Error(e)
        }
    }

    override fun getRefreshKey(state: PagingState<Int, Article>): Int? {
        return state.anchorPosition?.let { anchor ->
            state.closestPageToPosition(anchor)?.prevKey?.plus(1)
                ?: state.closestPageToPosition(anchor)?.nextKey?.minus(1)
        }
    }
}
