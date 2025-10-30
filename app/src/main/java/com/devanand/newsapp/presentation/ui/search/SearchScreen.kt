package com.devanand.newsapp.presentation.ui.search

import android.net.Uri
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.devanand.newsapp.presentation.ui.components.ArticleRow
import com.devanand.newsapp.presentation.viewmodel.SearchViewModel

@Composable
fun SearchScreen(navController: NavController, vm: SearchViewModel = hiltViewModel()) {
    val query by vm.query.collectAsState()
    val results by vm.results.collectAsState()

    Column(modifier = Modifier.fillMaxSize().padding(8.dp)) {
        Spacer(Modifier.height(24.dp))
        OutlinedTextField(value = query, onValueChange = vm::onQueryChange, label = { Text("Search") }, modifier = Modifier.fillMaxWidth())
        Spacer(Modifier.height(8.dp))
        if (results.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text("No results yet")
            }
        } else {
            LazyColumn {
                items(results) { article ->
                    ArticleRow(article = article, onClick = { navController.navigate("detail/${Uri.encode(article.url)}") })
                }
            }
        }
    }
}
