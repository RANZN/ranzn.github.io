package com.ranjan.myportfolio.data.mapper

import com.ranjan.myportfolio.data.models.RssItem
import com.ranjan.myportfolio.domain.models.Article

fun RssItem.toArticle(): Article {
    val cleanDescription = (description.takeIf(String::isNotBlank) ?: content)
        .stripHtml()
        .let { text ->
            if (text.length > MAX_PREVIEW_LENGTH) "${text.take(MAX_PREVIEW_LENGTH)}..." else text
        }
    return Article(
        title = title,
        link = link,
        description = cleanDescription,
        pubDate = pubDate,
        categories = categories
    )
}

private fun String.stripHtml(): String =
    replace(Regex("<[^>]*>"), " ")
        .replace(Regex("\\s+"), " ")
        .trim()

private const val MAX_PREVIEW_LENGTH = 140
