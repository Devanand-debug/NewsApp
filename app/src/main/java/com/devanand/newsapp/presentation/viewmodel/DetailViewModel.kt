package com.devanand.newsapp.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.devanand.newsapp.domain.model.Article
import com.devanand.newsapp.domain.repository.NewsRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DetailViewModel @Inject constructor(private val repo: NewsRepository) : ViewModel() {
    private val _isBookmarked = MutableStateFlow(false)
    val isBookmarked = _isBookmarked.asStateFlow()

    fun checkBookmarked(url: String) = viewModelScope.launch {
        _isBookmarked.value = repo.isBookmarked(url)
    }

    fun toggleBookmark(article: Article) = viewModelScope.launch {
        val bookmarked = repo.isBookmarked(article.url)
        if (bookmarked) repo.removeBookmark(article) else repo.addBookmark(article)
        _isBookmarked.value = !bookmarked
    }
}
