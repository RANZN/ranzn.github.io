package com.ranjan.myportfolio.domain.usecase

import com.ranjan.myportfolio.domain.models.Article
import com.ranjan.myportfolio.domain.repository.PortfolioRepository

class GetArticlesUseCase(
    private val repository: PortfolioRepository
) {
    suspend operator fun invoke(maxArticles: Int = DEFAULT_MAX_ARTICLES): Result<List<Article>> {
        return repository.getArticles().map { articles ->
            articles.take(maxArticles)
        }
    }

    private companion object {
        const val DEFAULT_MAX_ARTICLES = 4
    }
}
