package com.ranjan.myportfolio.data.repository

import com.ranjan.myportfolio.data.source.ArticlesRemoteDataSource
import com.ranjan.myportfolio.data.source.PortfolioLocalDataSource
import com.ranjan.myportfolio.domain.models.Article
import com.ranjan.myportfolio.domain.models.PortfolioOverview
import com.ranjan.myportfolio.domain.models.ResumeDocument
import com.ranjan.myportfolio.domain.repository.PortfolioRepository

class PortfolioRepositoryImpl(
    private val localDataSource: PortfolioLocalDataSource,
    private val remoteDataSource: ArticlesRemoteDataSource
) : PortfolioRepository {

    override fun getPortfolioOverview(): PortfolioOverview = localDataSource.getPortfolioOverview()

    override fun getFeaturedArticles(): List<Article> = localDataSource.getFeaturedArticles()

    override suspend fun getLiveArticles(): Result<List<Article>> = runCatching {
        remoteDataSource.fetchArticles(localDataSource.mediumUsername)
    }.onFailure {
        println("Error fetching articles: ${it.message}")
    }

    override fun getResumeDocument(): ResumeDocument = localDataSource.getResumeDocument()
}
