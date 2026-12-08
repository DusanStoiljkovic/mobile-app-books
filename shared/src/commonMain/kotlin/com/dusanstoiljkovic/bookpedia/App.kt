package com.dusanstoiljkovic.bookpedia

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.dusanstoiljkovic.bookpedia.core.data.BookApi
import com.dusanstoiljkovic.bookpedia.core.data.HttpClientFactory
import com.dusanstoiljkovic.bookpedia.core.data.createHttpEngine

@Composable
@Preview
fun App() {
    val api = remember { BookApi(HttpClientFactory.create(createHttpEngine())) }
    var text by remember { mutableStateOf("Ucitavam...") }

    LaunchedEffect(Unit) {
        text = try {
            "Pronadjeno: ${api.searchBooks("kotlin").numFound} knjiga"
        } catch (e: Exception) {
            "Greska: ${e.message}"
        }
    }
    MaterialTheme {
        Box(
            modifier = Modifier
                .safeContentPadding()
                .fillMaxSize(),
            contentAlignment = Alignment.Center,
        ) {
            Text(text)
        }
    }
}
