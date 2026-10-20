package com.example.newsbackend.service

import com.example.newsbackend.model.News
import com.example.newsbackend.repository.NewsRepository
import org.springframework.stereotype.Service

@Service
class NewsService(
    private val newsRepository: NewsRepository
) {
    fun getAllNews(): List<News> = newsRepository.getAllNews();

    fun getNewsById(id: Long) = newsRepository.getNewsById(id)
}