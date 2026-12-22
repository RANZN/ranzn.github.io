package com.ranjan.myportfolio.presentation.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ranjan.myportfolio.UserData
import com.ranjan.myportfolio.data.models.ContactInfo
import com.ranjan.myportfolio.domain.repository.PortfolioRepository
import com.ranjan.myportfolio.navigation.NavigationManager
import compose.icons.SimpleIcons
import compose.icons.simpleicons.Github
import compose.icons.simpleicons.Linkedin
import compose.icons.simpleicons.Medium
import compose.icons.simpleicons.Twitter
import kotlinx.collections.immutable.PersistentList
import kotlinx.collections.immutable.toPersistentList
import kotlinx.coroutines.async
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

/**
 * ViewModel following MVI (Model-View-Intent) architecture
 * Handles all user intents and updates the single source of truth state
 * Separates domain state (data) from UI state (navigation, theme, etc.)
 */
class PortfolioViewModel(
    private val repository: PortfolioRepository,
    private val navigationManager: NavigationManager
) : ViewModel() {

    private val initialContactInfo = repository.getContactInfo()

    private val _uiState = MutableStateFlow(
        PortfolioUiState(
            portfolioState = PortfolioState(
                profile = repository.getProfile(),
                mediaPlatforms = buildSocialMediaPlatforms(initialContactInfo),
                projects = UserData.PROJECTS,
                articlesState = ArticlesState.Success(
                    UserData.FEATURED_ARTICLES,
                    initialContactInfo.medium
                ),
                education = repository.getEducation(),
                contactInfo = initialContactInfo,
                experience = repository.getExperience(),
            ),
            isLoading = false
        )
    )
    val uiState: StateFlow<PortfolioUiState> = _uiState.asStateFlow()

    private val _events = MutableSharedFlow<UiEvent>()
    val events: SharedFlow<UiEvent> = _events.asSharedFlow()

    init {
        handleIntent(PortfolioIntent.LoadPortfolioData)
    }

    override fun onCleared() {
        super.onCleared()
        navigationManager.removeNavigationListener()
    }

    fun handleIntent(intent: PortfolioIntent) {
        when (intent) {
            is PortfolioIntent.LoadPortfolioData -> loadPortfolioData()
            is PortfolioIntent.RefreshData -> refreshData()
            is PortfolioIntent.ClearError -> clearError()
            is PortfolioIntent.ToggleDarkMode -> toggleDarkMode()
        }
    }

    private fun loadPortfolioData() {
        // Launch static data loading and live Medium RSS fetch concurrently without blocking initial render
        viewModelScope.launch {
            val skillsDeferred = async { repository.getSkills() }
            val projectsDeferred = async { repository.getProjects() }
            val contactInfoDeferred = async { repository.getContactInfo() }
            val articlesDeferred = async { repository.getArticles() }

            try {
                val skills = skillsDeferred.await()
                val projects = projectsDeferred.await()
                val contactInfo = contactInfoDeferred.await()
                val socialMediaPlatforms = buildSocialMediaPlatforms(contactInfo)

                _uiState.update {
                    it.copy(
                        portfolioState = it.portfolioState.copy(
                            mediaPlatforms = socialMediaPlatforms,
                            skills = skills.toPersistentList(),
                            projects = projects,
                            contactInfo = contactInfo,
                        ),
                        isLoading = false,
                        error = null
                    )
                }
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        error = "Failed to load portfolio data: ${e.message}"
                    )
                }
            }

            val mediumUrl = _uiState.value.portfolioState.contactInfo.medium
            articlesDeferred.await()
                .onSuccess { articles ->
                    if (articles.isNotEmpty()) {
                        _uiState.update {
                            it.copy(
                                portfolioState = it.portfolioState.copy(
                                    articlesState = ArticlesState.Success(
                                        articles.take(4).toPersistentList(),
                                        mediumUrl
                                    )
                                )
                            )
                        }
                    }
                }
                .onFailure {
                    // Keep pre-populated featured articles visible if network feed fails
                    _uiState.update { state ->
                        val currentArticles = state.portfolioState.articlesState
                        val nextState = if (currentArticles is ArticlesState.Success) {
                            currentArticles
                        } else {
                            ArticlesState.Success(UserData.FEATURED_ARTICLES, mediumUrl)
                        }
                        state.copy(
                            portfolioState = state.portfolioState.copy(articlesState = nextState)
                        )
                    }
                }
        }
    }

    private fun buildSocialMediaPlatforms(contactInfo: ContactInfo): PersistentList<SocialMediaPlatform> =
        buildList {
            add(
                SocialMediaPlatform(
                    icon = SimpleIcons.Linkedin,
                    label = "LinkedIn",
                    url = contactInfo.linkedin
                )
            )
            add(
                SocialMediaPlatform(
                    icon = SimpleIcons.Medium,
                    label = "Medium",
                    url = contactInfo.medium
                )
            )
            contactInfo.twitter?.let { twitterUrl ->
                add(
                    SocialMediaPlatform(
                        icon = SimpleIcons.Twitter,
                        label = "Twitter",
                        url = twitterUrl
                    )
                )
            }
            add(
                SocialMediaPlatform(
                    icon = SimpleIcons.Github,
                    label = "GitHub",
                    url = contactInfo.github
                )
            )
        }.toPersistentList()

    private fun toggleDarkMode() {
        _uiState.update { it.copy(isDarkMode = !it.isDarkMode) }
    }

    private fun refreshData() {
        loadPortfolioData()
    }

    private fun clearError() {
        _uiState.update { it.copy(error = null) }
    }

    fun launchUrl(url: String) {
        if (url.isNotBlank()) {
            viewModelScope.launch {
                _events.emit(UiEvent.OpenUrl(url))
            }
        }
    }

    fun downloadResume() {
        viewModelScope.launch {
            _events.emit(UiEvent.DownloadResume(UserData.RESUME_FILE, UserData.RESUME_FILE))
        }
    }
}
