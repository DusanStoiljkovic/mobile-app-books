package com.dusanstoiljkovic.bookpedia.book.data.mappers

import com.dusanstoiljkovic.bookpedia.book.domain.Book
import com.dusanstoiljkovic.bookpedia.core.data.dto.BookDto

fun BookDto.toBook(): Book {
    return Book(
        id = key.substringAfterLast("/"),
        title = title,
        authors = authorNames.orEmpty(),
        coverUrl = cover?.let { "https://covers.openlibrary.org/b/id/$it-M.jpg"},
        firstPublishYear = this.year
    )
}