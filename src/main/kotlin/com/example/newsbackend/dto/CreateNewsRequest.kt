package com.example.newsbackend.dto

import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Positive
import jakarta.validation.constraints.Size

data class CreateNewsRequest(

    @field:NotBlank(message = "Title cannot be blank")
    @field:Size(
        max = 200,
        message = "Title cannot exceed 200 characters"
    )
    val title: String,

    @field:NotBlank(message = "Description cannot be blank")
    @field:Size(
        max = 2000,
        message = "Description cannot exceed 2000 characters"
    )
    val description: String,

    @field:NotBlank(message = "Category cannot be blank")
    @field:Size(
        max = 50,
        message = "Category cannot exceed 50 characters"
    )
    val category: String,

    @field:Positive(message = "Author ID must be positive")
    val authorId: Long
)