package com.example.newsbackend.controller

import com.example.newsbackend.model.News
import com.example.newsbackend.service.NewsService
import org.springframework.http.HttpStatus
import org.springframework.http.HttpStatusCode
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import org.springframework.web.server.ResponseStatusException

@RestController
@RequestMapping("/api/news")
class NewsController(
    private val newsService: NewsService
) {

    @GetMapping
    fun getNews() : List<News> {
        return newsService.getAllNews();
    }

    @GetMapping("/{id}")
    fun getNewsById(
        @PathVariable id: Long
        ): News {
        return newsService.getNewsById(id) ?: throw ResponseStatusException(
            HttpStatus.NOT_FOUND,
            "News article not found"
        )
    }
}