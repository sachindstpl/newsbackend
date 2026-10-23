package com.example.newsbackend.repository

import com.example.newsbackend.model.News
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable

import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import org.springframework.data.repository.query.Param
import org.springframework.stereotype.Repository


@Repository
interface NewsRepository : JpaRepository<News, Long> {
    fun findByCategory(
        category: String,
        pageable: Pageable
    ): Page<News>

    @Query(
        """
    SELECT n FROM News n
    WHERE LOWER(n.title)
    LIKE LOWER(CONCAT('%', :keyword, '%'))
    """
    )
    fun searchByTitle(
        @Param("keyword") keyword: String,
        pageable: Pageable
    ): Page<News>
}