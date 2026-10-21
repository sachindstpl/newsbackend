package com.example.newsbackend.controller

import com.example.newsbackend.model.News
import com.example.newsbackend.service.NewsService
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/news")
class NewsController(
    private val newsService: NewsService
) {

    @GetMapping
    fun getAllNews(): List<News> {
        return newsService.getAllNews()
    }

    @GetMapping("/{id}")
    fun getNewsById(
        @PathVariable id: Long
    ): News {
        return newsService.getNewsById(id)
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    fun createNews(
        @RequestBody news: News
    ): News {
        return newsService.createNews(news)
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    fun deleteNews(
        @PathVariable id: Long
    ) {
        newsService.deleteNews(id)
    }
}