package com.example.newsbackend.repository

import com.example.newsbackend.model.News
import org.springframework.stereotype.Repository

@Repository
class InMemoryNewsRepository: NewsRepository {
    private val newsList = listOf(
        News(1L, "Android Development", "Android"),
        News(2L, "Kotlin Backend", "Backend"),
        News(3L, "Spring Boot", "Backend")
    )

    override fun getAllNews(): List<News> {
        return newsList
    }

    override fun getNewsById(id: Long): News? {
            return  newsList.find {
                it.id == id
            }
    }
}