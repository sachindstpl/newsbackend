package com.example.newsbackend.dto

data class NewsResponse(
    val id: Long,
    val title: String,
    val description: String,
    val category: String,
    val authorId: Long
)
