package com.example.newsbackend.repository

import com.example.newsbackend.model.News
import org.springframework.stereotype.Repository

@Repository
class InMemoryNewsRepository {
    private val newsList = listOf(
        News(1L, "Android Development", "Android"),
        News(2L, "Kotlin Backend", "Backend"),
        News(3L, "Spring Boot", "Backend")
    )

    fun getAllNews(): List<News> {
        return newsList
    }

    fun getNewsById(id: Long): News? {
            return  newsList.find {
                it.id == id
            }
    }
}