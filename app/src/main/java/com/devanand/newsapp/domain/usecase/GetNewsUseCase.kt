package com.devanand.newsapp.domain.usecase

import androidx.paging.PagingData
import com.devanand.newsapp.domain.model.Article
import com.devanand.newsapp.domain.repository.NewsRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetNewsUseCase @Inject constructor(private val repo: NewsRepository) {
    operator fun invoke(query: String? = null): Flow<PagingData<Article>> = repo.getNewsStream(query)
}
