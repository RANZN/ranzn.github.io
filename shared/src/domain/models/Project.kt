package com.ranjan.myportfolio.domain.models

data class Project(
    val title: String,
    val description: String,
    val technologies: List<String>,
    val link: String,
    val imageUrl: String? = null
)
