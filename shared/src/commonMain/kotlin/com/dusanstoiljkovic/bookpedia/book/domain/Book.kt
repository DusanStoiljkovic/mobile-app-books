package com.dusanstoiljkovic.bookpedia.book.domain

data class Book(
    val id: String,
    val title: String,
    val authors: List<String>,
    val coverUrl: String?,
    val firstPublishYear: Int?
)
