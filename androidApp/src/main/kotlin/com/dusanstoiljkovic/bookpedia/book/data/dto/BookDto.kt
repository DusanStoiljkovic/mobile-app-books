package com.dusanstoiljkovic.bookpedia.book.data.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class BookDto(
    val key: String,
    val title: String,
    @SerialName("author_name") val authorNames: List<String>? = null,
    @SerialName("cover_i") val cover: Int? = null,
    @SerialName("first_publish_year") val year: Int? = null,
)
