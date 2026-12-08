package com.dusanstoiljkovic.bookpedia.core.data

import com.dusanstoiljkovic.bookpedia.core.data.dto.BookDto
import com.dusanstoiljkovic.bookpedia.core.data.dto.SearchResponseDto
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.parameter

class BookApi(private val httpClient: HttpClient) {
    suspend fun searchBooks(query: String, limit: Int = 20): SearchResponseDto {
        return httpClient.get("https://openlibrary.org/search.json") {
            parameter("q", query)
            parameter("limit", limit)
            parameter("fields", "key,title,author_name,first_publish_year,cover_i")
        }.body()
    }
}