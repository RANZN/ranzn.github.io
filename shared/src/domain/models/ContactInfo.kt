package com.ranjan.myportfolio.domain.models

data class ContactInfo(
    val email: String = "",
    val linkedin: String = "",
    val github: String = "",
    val phone: String = "",
    val medium: String = "",
    val twitter: String? = null
) {
    fun mailtoUri(): String? = email.trim().takeIf(String::isNotEmpty)?.let { "mailto:$it" }

    fun telUri(): String? = phone.filterNot(Char::isWhitespace).takeIf(String::isNotEmpty)?.let { "tel:$it" }
}
