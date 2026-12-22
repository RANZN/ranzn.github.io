package com.ranjan.myportfolio.domain.usecase

import com.ranjan.myportfolio.domain.models.Article
import com.ranjan.myportfolio.domain.repository.PortfolioRepository

class GetArticlesUseCase(
    private val repository: PortfolioRepository
) {
    suspend operator fun invoke(maxArticles: Int = DEFAULT_MAX_ARTICLES): Result<List<Article>> {
        val featured = repository.getFeaturedArticles()
        val liveArticles = repository.getLiveArticles().getOrDefault(emptyList())

        if (liveArticles.isEmpty()) {
            return Result.success(featured.take(maxArticles))
        }

        // Keep curated recruiter articles prioritized while surfacing any newer live posts
        val featuredUrls = featured.map { it.link.substringBefore("?") }.toSet()
        val extraLive = liveArticles.filterNot { it.link.substringBefore("?") in featuredUrls }
        return Result.success((featured + extraLive).take(maxArticles))
    }

    private companion object {
        const val DEFAULT_MAX_ARTICLES = 4
    }
}
