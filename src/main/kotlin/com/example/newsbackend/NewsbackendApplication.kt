package com.example.newsbackend

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class NewsbackendApplication

fun main(args: Array<String>) {
	runApplication<NewsbackendApplication>(*args)
}
