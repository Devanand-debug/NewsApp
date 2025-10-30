package com.devanand.newsapp.presentation.ui.bookmarks

import android.net.Uri
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.devanand.newsapp.presentation.ui.components.ArticleRow
import com.devanand.newsapp.presentation.viewmodel.BookmarksViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BookmarksScreen(navController: NavController, vm: BookmarksViewModel = hiltViewModel()) {
    val bookmarks by vm.bookmarks.collectAsState()

    Scaffold(topBar = { TopAppBar(title = { Text("Bookmarks") }) }) { padding ->
        if (bookmarks.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center) {
                Text("No bookmarks")
            }
        } else {
            LazyColumn(modifier = Modifier.padding(padding)) {
                items(bookmarks) { article ->
                    ArticleRow(article = article, onClick = { navController.navigate("detail/${Uri.encode(article.url)}") })
                }
            }
        }
    }
}
