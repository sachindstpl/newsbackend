package com.example.newsbackend.repository

import com.example.newsbackend.model.News

interface NewsRepository {
    fun getAllNews(): List<News>
    fun getNewsById(id: Long): News?
}