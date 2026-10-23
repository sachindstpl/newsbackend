package com.example.newsbackend.service

import com.example.newsbackend.dto.CreateNewsRequest
import com.example.newsbackend.dto.NewsResponse
import com.example.newsbackend.dto.toResponse
import com.example.newsbackend.model.News
import com.example.newsbackend.repository.NewsRepository
import com.example.newsbackend.repository.UserRepository
import org.springframework.http.HttpStatus
import org.springframework.stereotype.Service
import org.springframework.web.server.ResponseStatusException
import org.springframework.data.domain.Page
import org.springframework.data.domain.PageRequest
import org.springframework.data.domain.Sort
import org.springframework.transaction.annotation.Transactional

@Service
class NewsService(
    private val newsRepository: NewsRepository,
    private val userRepository: UserRepository
) {
    @Transactional(readOnly = true)
    fun getAllNews(): List<NewsResponse> {
        return newsRepository.findAll()
            .map { it.toResponse() }
    }

    @Transactional(readOnly = true)
    fun getNewsById(id: Long): NewsResponse {
        val news = newsRepository.findById(id)
            .orElseThrow {
                ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "News not found with id: $id"
                )
            }
        return news.toResponse()
    }

    @Transactional
    fun createNews(request: CreateNewsRequest): NewsResponse {
        val author = userRepository.findById(request.authorId)
            .orElseThrow {
                ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Author not found with id: ${request.authorId}"
                )
            }

        val news = News(
            title = request.title,
            description = request.description,
            category = request.category,
            author = author
        )

        val savedNews = newsRepository.save(news)
        return savedNews.toResponse()

    }

    @Transactional
    fun deleteNews(id: Long) {
        if (!newsRepository.existsById(id)) {
            throw ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "News not found with id: $id"
            )
        }

        newsRepository.deleteById(id)
    }

    @Transactional(readOnly = true)
    fun getNewsPage(
        page: Int,
        size: Int
    ): Page<NewsResponse> {

        validatePagination(page, size)

        val pageable = PageRequest.of(
            page,
            size,
            Sort.by(
                Sort.Direction.DESC,
                "id"
            )
        )

        return newsRepository.findAll(pageable)
            .map { it.toResponse() }
    }

    @Transactional(readOnly = true)
    fun getNewsByCategory(
        category: String,
        page: Int,
        size: Int
    ): Page<NewsResponse> {

        validatePagination(page, size)

        val pageable = PageRequest.of(
            page,
            size,
            Sort.by(
                Sort.Direction.DESC,
                "id"
            )
        )

        return newsRepository.findByCategory(
            category,
            pageable
        ).map { it.toResponse() }
    }

    private fun validatePagination(
        page: Int,
        size: Int
    ) {
        if (page < 0) {
            throw ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "Page must be zero or greater"
            )
        }

        if (size !in 1..100) {
            throw ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "Page size must be between 1 and 100"
            )
        }
    }

    @Transactional(readOnly = true)
    fun getNewsBySearchTitle(
        title: String,
        page: Int,
        size: Int
    ): Page<NewsResponse> {

        require(page >= 0) {
            "Page must be zero or greater"
        }

        require(size in 1..100) {
            "Page size must be between 1 and 100"
        }

        val pageable = PageRequest.of(
            page,
            size,
            Sort.by(
                Sort.Direction.DESC,
                "id"
            )
        )

        return newsRepository.searchByTitle(
            title,
            pageable
        ).map { it.toResponse() }
    }
}