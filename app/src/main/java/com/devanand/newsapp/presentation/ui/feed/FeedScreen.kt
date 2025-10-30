package com.devanand.newsapp.presentation.ui.feed

import android.net.Uri
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.paging.LoadState
import androidx.paging.compose.collectAsLazyPagingItems
import com.devanand.newsapp.presentation.viewmodel.FeedViewModel

import androidx.compose.material3.*
import androidx.compose.material3.pulltorefresh.*
import androidx.compose.runtime.*
import androidx.compose.foundation.layout.*
import androidx.compose.material3.pulltorefresh.rememberPullToRefreshState
import androidx.compose.ui.Alignment
import androidx.compose.ui.input.nestedscroll.nestedScroll
import com.devanand.newsapp.presentation.ui.components.ArticleRow
import com.devanand.newsapp.presentation.ui.components.ErrorItem
import com.devanand.newsapp.presentation.ui.components.LoadingItem


//import android.net.Uri
//import androidx.compose.foundation.layout.*
//import androidx.compose.foundation.lazy.LazyColumn
//import androidx.compose.material.icons.Icons
//import androidx.compose.material.icons.filled.Search
//import androidx.compose.material.icons.filled.Star
//import androidx.compose.material3.*
//import androidx.compose.material3.pulltorefresh.*
//import androidx.compose.runtime.*
//import androidx.compose.ui.Alignment
//import androidx.compose.ui.Modifier
//import androidx.hilt.navigation.compose.hiltViewModel
//import androidx.navigation.NavController
//import androidx.paging.LoadState
//import androidx.paging.compose.collectAsLazyPagingItems
//import com.devanand.newsapp.presentation.ui.components.ArticleRow
//import com.devanand.newsapp.presentation.viewmodel.FeedViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FeedScreen(navController: NavController, vm: FeedViewModel = hiltViewModel()) {
    val lazyPagingItems = vm.newsFlow.collectAsLazyPagingItems()

    val pullToRefreshState = rememberPullToRefreshState()

    // If user pulls down far enough, trigger refresh
//    if (pullToRefreshState.isRefreshing) {
//        LaunchedEffect(true) {
//            lazyPagingItems.refresh()
//            pullToRefreshState.endRefresh()
//        }
//    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Top Headlines") },
                actions = {
                    IconButton(onClick = { navController.navigate("search") }) {
                        Icon(Icons.Default.Search, contentDescription = "Search")
                    }
                    IconButton(onClick = { navController.navigate("bookmarks") }) {
                        Icon(Icons.Default.Star, contentDescription = "Bookmarks")
                    }
                }
            )
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .padding(padding)
//                .nestedScroll(pullToRefreshState.isAnimating nestedScrollConnection)
                .fillMaxSize()
        ) {
            LazyColumn(modifier = Modifier.fillMaxSize()) {
                items(lazyPagingItems.itemCount) { index ->
                    val article = lazyPagingItems[index]
                    if (article != null) {
                        ArticleRow(
                            article = article,
                            onClick = {
                                navController.navigate("detail/${Uri.encode(article.url)}")
                            }
                        )
                    }
                }

                lazyPagingItems.apply {
                    when {
                        loadState.refresh is LoadState.Loading -> item { LoadingItem() }
                        loadState.append is LoadState.Loading -> item { LoadingItem() }
                        loadState.refresh is LoadState.Error ->
                            item { ErrorItem((loadState.refresh as LoadState.Error).error.localizedMessage ?: "Error") }
                        loadState.append is LoadState.Error ->
                            item { ErrorItem((loadState.append as LoadState.Error).error.localizedMessage ?: "Error") }
                    }
                }
            }

//            PullToRefreshContainer(
//                modifier = Modifier.align(Alignment.TopCenter),
//                state = pullToRefreshState
//            )
        }
    }
}



/*
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FeedScreen(navController: NavController, vm: FeedViewModel = hiltViewModel()) {
    val lazyPagingItems = vm.newsFlow.collectAsLazyPagingItems()
    var refreshing by remember { mutableStateOf(false) }

    val pullRefreshState = rememberPullToRefreshState(
        refreshing = refreshing,
        onRefresh = {
            refreshing = true
            lazyPagingItems.refresh()
            refreshing = false
        }
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Top Headlines") },
                actions = {
                    IconButton(onClick = { navController.navigate("search") }) {
                        Icon(Icons.Default.Search, contentDescription = "Search")
                    }
                    IconButton(onClick = { navController.navigate("bookmarks") }) {
                        Icon(Icons.Default.Star, contentDescription = "Bookmarks")
                    }
                }
            )
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .pullRefresh(pullRefreshState)
        ) {
            LazyColumn(modifier = Modifier.fillMaxSize()) {
                items(lazyPagingItems.itemCount) { index ->
                    val article = lazyPagingItems[index]
                    if (article != null) {
                        ArticleRow(
                            article = article,
                            onClick = { navController.navigate("detail/${Uri.encode(article.url)}") }
                        )
                    }
                }

                lazyPagingItems.apply {
                    when {
                        loadState.refresh is LoadState.Loading -> item { LoadingItem() }
                        loadState.append is LoadState.Loading -> item { LoadingItem() }
                        loadState.refresh is LoadState.Error ->
                            item { ErrorItem((loadState.refresh as LoadState.Error).error.localizedMessage ?: "Error") }
                        loadState.append is LoadState.Error ->
                            item { ErrorItem((loadState.append as LoadState.Error).error.localizedMessage ?: "Error") }
                    }
                }
            }

            PullRefreshIndicator(
                refreshing = refreshing,
                state = pullRefreshState,
                modifier = Modifier.align(Alignment.TopCenter)
            )
        }
    }
}
*/

