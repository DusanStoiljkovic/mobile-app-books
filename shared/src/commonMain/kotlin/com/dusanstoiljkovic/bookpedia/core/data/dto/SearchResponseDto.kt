package com.dusanstoiljkovic.bookpedia.core.data.dto

import kotlinx.serialization.Serializable

@Serializable
data class SearchResponseDto(
    val numFound: Int,
    val docs: List<BookDto> = emptyList()
)
