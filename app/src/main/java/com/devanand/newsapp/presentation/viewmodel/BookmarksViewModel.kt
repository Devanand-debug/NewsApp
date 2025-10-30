package com.devanand.newsapp.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.devanand.newsapp.domain.model.Article
import com.devanand.newsapp.domain.repository.NewsRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class BookmarksViewModel @Inject constructor(private val repo: NewsRepository) : ViewModel() {
    val bookmarks = repo.getBookmarks().stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    fun removeBookmark(article: Article) = viewModelScope.launch { repo.removeBookmark(article) }
}
