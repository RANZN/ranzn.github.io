package com.ranjan.myportfolio.data.repository

import com.ranjan.myportfolio.data.source.PortfolioLocalDataSource
import com.ranjan.myportfolio.domain.models.Article
import com.ranjan.myportfolio.domain.models.PortfolioOverview
import com.ranjan.myportfolio.domain.models.ResumeDocument
import com.ranjan.myportfolio.domain.repository.PortfolioRepository

class PortfolioRepositoryImpl(
    private val localDataSource: PortfolioLocalDataSource,
    private val articlesRepository: ArticlesRepository
) : PortfolioRepository {

    override fun getPortfolioOverview(): PortfolioOverview = localDataSource.getPortfolioOverview()

    override suspend fun getArticles(): Result<List<Article>> {
        val featured = localDataSource.getFeaturedArticles()
        val fetched = runCatching {
            articlesRepository.fetchArticles(localDataSource.mediumUsername)
        }.onFailure {
            println("Error fetching articles: ${it.message}")
        }.getOrDefault(emptyList())

        if (fetched.isEmpty()) {
            return Result.success(featured)
        }

        val featuredUrls = featured.map { it.link.substringBefore("?") }.toSet()
        val extraLive = fetched.filterNot { it.link.substringBefore("?") in featuredUrls }
        return Result.success(featured + extraLive)
    }

    override fun getResumeDocument(): ResumeDocument = localDataSource.getResumeDocument()
}
