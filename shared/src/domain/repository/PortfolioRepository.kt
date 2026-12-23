package com.ranjan.myportfolio.domain.repository

import com.ranjan.myportfolio.domain.models.Article
import com.ranjan.myportfolio.domain.models.PortfolioOverview
import com.ranjan.myportfolio.domain.models.ResumeDocument

interface PortfolioRepository {
    fun getPortfolioOverview(): PortfolioOverview
    fun getFeaturedArticles(): List<Article>
    suspend fun getLiveArticles(): Result<List<Article>>
    fun getResumeDocument(): ResumeDocument
}
