package com.devanand.newsapp.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.devanand.newsapp.domain.model.Article
import com.devanand.newsapp.domain.repository.NewsRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SearchViewModel @Inject constructor(private val repo: NewsRepository) : ViewModel() {
    private val _query = MutableStateFlow("")
    val query = _query.asStateFlow()

    private val _results = MutableStateFlow<List<Article>>(emptyList())
    val results = _results.asStateFlow()

    init {
        viewModelScope.launch {
            _query
                .debounce(500)
                .filter { it.length >= 2 } // start searching after 2 chars
                .distinctUntilChanged()
                .collectLatest { term ->
                    val res = repo.searchOnce(term)
                    _results.value = res
                }
        }
    }

    fun onQueryChange(q: String) {
        _query.value = q
    }
}
