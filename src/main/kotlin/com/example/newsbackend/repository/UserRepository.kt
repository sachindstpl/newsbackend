package com.example.newsbackend.repository

import com.example.newsbackend.model.User
import org.springframework.data.jpa.repository.JpaRepository

interface UserRepository : JpaRepository<User, Long>