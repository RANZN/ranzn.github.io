package com.ranjan.myportfolio.data.source

import com.ranjan.myportfolio.domain.models.Article

interface ArticlesRemoteDataSource {
    suspend fun fetchArticles(username: String): List<Article>
}
