package com.example.newsbackend.service

import com.example.newsbackend.model.News
import com.example.newsbackend.repository.NewsRepository
import org.springframework.http.HttpStatus
import org.springframework.stereotype.Service
import org.springframework.web.server.ResponseStatusException

@Service
class NewsService(
    private val newsRepository: NewsRepository
) {
    fun getAllNews(): List<News> {
        return newsRepository.findAll();
    }

    fun getNewsById(id: Long): News  {
        return newsRepository.findById(id)
            .orElseThrow {
                ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "News not found with id: $id"
                )
    }
    }

    fun createNews(news: News): News {
        val newNews = News(
            title = news.title,
            description = news.description
        )

        return newsRepository.save(newNews)
    }

    fun deleteNews(id: Long) {
        if (!newsRepository.existsById(id)) {
            throw ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "News not found with id: $id"
            )
        }

        newsRepository.deleteById(id)
    }
}