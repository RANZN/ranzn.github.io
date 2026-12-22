package com.ranjan.myportfolio.data.repository

import com.ranjan.myportfolio.UserData
import com.ranjan.myportfolio.data.models.*
import com.ranjan.myportfolio.domain.models.Article
import com.ranjan.myportfolio.domain.repository.PortfolioRepository
import kotlinx.collections.immutable.PersistentList

class PortfolioRepositoryImpl(
    private val articlesRepository: ArticlesRepository
) : PortfolioRepository {

    override fun getProfile(): Profile {
        return Profile(
            name = UserData.NAME,
            title = UserData.JOB_TITLE,
            profileImageRes = UserData.PROFILE,
            aboutDescription = UserData.ABOUT_DESCRIPTION
        )
    }

    override suspend fun getSkills(): List<FeaturedItem> = listOf(
        UserData.LANGUAGES,
        UserData.MOBILE,
        UserData.ARCHITECTURE,
        UserData.BACKEND,
        UserData.DATABASES,
        UserData.DEPENDENCY_INJECTION,
        UserData.VERSION_CONTROL,
        UserData.DEVELOPMENT_TOOLS,
        UserData.AI_TOOLS,
    ).flatten()

    override suspend fun getProjects(): PersistentList<Project> {
        return UserData.PROJECTS
    }

    override suspend fun getArticles(): Result<List<Article>> {
        val fetched = runCatching {
            articlesRepository.fetchArticles(UserData.MEDIUM_USERNAME)
        }.onFailure {
            println("Error fetching articles: ${it.message}")
        }.getOrDefault(emptyList())

        if (fetched.isEmpty()) {
            return Result.success(UserData.FEATURED_ARTICLES)
        }

        // Keep highlighted recruiter articles visible while surfacing any newer live Medium posts
        val featuredUrls = UserData.FEATURED_ARTICLES.map { it.link.substringBefore("?") }.toSet()
        val extraLive = fetched.filterNot { it.link.substringBefore("?") in featuredUrls }
        val combined = (UserData.FEATURED_ARTICLES + extraLive).take(4)
        return Result.success(combined)
    }

    override fun getEducation(): PersistentList<Education> {
        return UserData.EDUCATION
    }

    override fun getContactInfo(): ContactInfo {
        return ContactInfo(
            email = UserData.EMAIL,
            linkedin = UserData.LINKEDIN_LINK,
            github = UserData.GITHUB_LINK,
            phone = UserData.CONTACT,
            medium = UserData.MEDIUM_LINK
        )
    }

    override fun getNavigationSections(): List<NavigationSection> {
        return NavigationSection.entries
    }

    override fun getExperience(): PersistentList<Experience> = UserData.EXPERIENCE
}
