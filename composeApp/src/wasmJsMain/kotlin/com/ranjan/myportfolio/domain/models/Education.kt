package com.ranjan.myportfolio.domain.models

data class Education(
    val degree: String,
    val institution: String,
    val year: String,
    val description: String,
    val gpa: String? = null
)
