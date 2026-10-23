package com.example.newsbackend.controller

import com.example.newsbackend.dto.CreateNewsRequest
import com.example.newsbackend.dto.NewsResponse
import com.example.newsbackend.service.NewsService
import jakarta.validation.Valid
import org.springframework.data.domain.Page
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/news")
class NewsController(
    private val newsService: NewsService
) {

    @GetMapping
    fun getAllNews(): List<NewsResponse> {
        return newsService.getAllNews()
    }

    @GetMapping("/{id}")
    fun getNewsById(
        @PathVariable id: Long
    ): NewsResponse {
        return newsService.getNewsById(id)
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    fun createNews(
        @Valid @RequestBody request: CreateNewsRequest
    ): NewsResponse {
        return newsService.createNews(request)
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    fun deleteNews(
        @PathVariable id: Long
    ) {
        newsService.deleteNews(id)
    }

    @GetMapping("/page")
    fun getNewsPage(
        @RequestParam(defaultValue = "0") page: Int,
        @RequestParam(defaultValue = "10") size: Int
    ): Page<NewsResponse> {

        return newsService.getNewsPage(
            page,
            size
        )
    }

    @GetMapping("/category/{category}")
    fun getNewsByCategory(
        @PathVariable category: String,
        @RequestParam(defaultValue = "0") page: Int,
        @RequestParam(defaultValue = "10") size: Int
    ): Page<NewsResponse> {

        return newsService.getNewsByCategory(
            category,
            page,
            size
        )
    }

    @GetMapping("/filter")
    fun getNewsBySearchTitle(
        @RequestParam("keyword", required = false, defaultValue = "") title: String,
        @RequestParam(defaultValue = "0") page: Int,
        @RequestParam(defaultValue = "10") size: Int
    ): Page<NewsResponse> {

        return newsService.getNewsBySearchTitle(
            title,
            page,
            size
        )
    }
}