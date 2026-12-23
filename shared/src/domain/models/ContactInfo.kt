package com.ranjan.myportfolio.domain.models

data class ContactInfo(
    val email: String = "",
    val linkedin: String = "",
    val github: String = "",
    val phone: String = "",
    val medium: String = "",
    val twitter: String? = null
)
