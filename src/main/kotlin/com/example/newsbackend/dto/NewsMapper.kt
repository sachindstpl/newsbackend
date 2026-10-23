package com.example.newsbackend.dto

import com.example.newsbackend.model.News

fun News.toResponse(): NewsResponse {
    return NewsResponse(
        id = requireNotNull(id) {
            "Persisted news must have an ID"
        },
        title = title,
        description = description,
        category = category,
        authorId = requireNotNull(author?.id) {
            "News must have an author"
        }
    )
}