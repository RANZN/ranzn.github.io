package com.ranjan.myportfolio.domain.models

data class ResumeDocument(
    val url: String,
    val fileName: String
)

data class PortfolioOverview(
    val profile: Profile,
    val skillGroups: List<SkillGroup>,
    val projects: List<Project>,
    val featuredArticles: List<Article>,
    val education: List<Education>,
    val experience: List<Experience>,
    val contactInfo: ContactInfo,
    val navigationSections: List<NavigationSection>
)
