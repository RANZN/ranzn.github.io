package com.ranjan.myportfolio.presentation.ui

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.Stable
import androidx.compose.ui.graphics.vector.ImageVector
import com.ranjan.myportfolio.domain.models.Article
import com.ranjan.myportfolio.domain.models.ContactInfo
import com.ranjan.myportfolio.domain.models.Education
import com.ranjan.myportfolio.domain.models.Experience
import com.ranjan.myportfolio.domain.models.NavigationSection
import com.ranjan.myportfolio.domain.models.Profile
import com.ranjan.myportfolio.domain.models.Project
import com.ranjan.myportfolio.domain.models.SkillGroup
import kotlinx.collections.immutable.PersistentList
import kotlinx.collections.immutable.persistentListOf

@Stable
data class PortfolioUiState(
    val portfolioState: PortfolioState = PortfolioState(),
    val selectedSection: NavigationSection = NavigationSection.ABOUT,
    val isSidebarCollapsed: Boolean = false,
    val isDarkMode: Boolean = true,
    val isLoading: Boolean = false,
    val error: String? = null
)

@Stable
data class PortfolioState(
    val profile: Profile = Profile(),
    val skillGroups: PersistentList<SkillGroup> = persistentListOf(),
    val projects: PersistentList<Project> = persistentListOf(),
    val articlesState: ArticlesState = ArticlesState.Loading,
    val education: PersistentList<Education> = persistentListOf(),
    val contactInfo: ContactInfo = ContactInfo(),
    val experience: PersistentList<Experience> = persistentListOf(),
    val navigationSections: PersistentList<NavigationSection> = persistentListOf()
)

@Stable
sealed interface ArticlesState {
    data object Loading : ArticlesState
    data class Success(val articles: PersistentList<Article>, val mediumUrl: String) : ArticlesState
    data class Error(val mediumUrl: String) : ArticlesState
}

@Stable
data class SocialMediaPlatform(
    val icon: ImageVector,
    val label: String,
    val url: String
)

@Immutable
sealed class PortfolioIntent {
    data object LoadPortfolioData : PortfolioIntent()
    data object RefreshData : PortfolioIntent()
    data object ClearError : PortfolioIntent()
    data object ToggleDarkMode : PortfolioIntent()
    data object ToggleSidebar : PortfolioIntent()
    data class SetSidebarCollapsed(val collapsed: Boolean) : PortfolioIntent()
    data class SelectSection(val section: NavigationSection) : PortfolioIntent()
    data class OnVisibleSectionChanged(val section: NavigationSection) : PortfolioIntent()
}

sealed interface UiEvent {
    data class OpenUrl(val url: String) : UiEvent
    data class DownloadResume(val url: String, val fileName: String) : UiEvent
    data class ScrollToSection(val section: NavigationSection) : UiEvent
}
