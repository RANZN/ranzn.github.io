package com.ranjan.myportfolio.domain.models

data class Article(
    val title: String = "",
    val link: String = "",
    val description: String = "",
    val pubDate: String = "",
    val categories: List<String> = emptyList()
)
