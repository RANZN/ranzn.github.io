package com.ranjan.myportfolio.presentation.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ranjan.myportfolio.domain.models.NavigationSection
import com.ranjan.myportfolio.domain.navigation.NavigationManager
import com.ranjan.myportfolio.domain.usecase.GetArticlesUseCase
import com.ranjan.myportfolio.domain.usecase.GetPortfolioOverviewUseCase
import com.ranjan.myportfolio.domain.usecase.GetResumeDocumentUseCase
import kotlinx.collections.immutable.toPersistentList
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * ViewModel following Clean Architecture + MVI.
 * Depends only on domain use cases and abstractions.
 */
class PortfolioViewModel(
    private val getPortfolioOverviewUseCase: GetPortfolioOverviewUseCase,
    private val getArticlesUseCase: GetArticlesUseCase,
    private val getResumeDocumentUseCase: GetResumeDocumentUseCase,
    private val navigationManager: NavigationManager
) : ViewModel() {

    private val initialOverview = getPortfolioOverviewUseCase()
    private val initialSection = navigationManager.getCurrentSection()

    private val _uiState = MutableStateFlow(
        PortfolioUiState(
            portfolioState = PortfolioState(
                profile = initialOverview.profile,
                skillGroups = initialOverview.skillGroups.toPersistentList(),
                projects = initialOverview.projects.toPersistentList(),
                articlesState = ArticlesState.Success(
                    initialOverview.featuredArticles.toPersistentList(),
                    initialOverview.contactInfo.medium
                ),
                education = initialOverview.education.toPersistentList(),
                contactInfo = initialOverview.contactInfo,
                experience = initialOverview.experience.toPersistentList(),
                navigationSections = initialOverview.navigationSections.toPersistentList()
            ),
            selectedSection = initialSection,
            isLoading = false
        )
    )
    val uiState: StateFlow<PortfolioUiState> = _uiState.asStateFlow()

    private val _events = MutableSharedFlow<UiEvent>(extraBufferCapacity = 4)
    val events: SharedFlow<UiEvent> = _events.asSharedFlow()

    init {
        navigationManager.setupNavigationListener { section ->
            _uiState.update { it.copy(selectedSection = section) }
            viewModelScope.launch {
                _events.emit(UiEvent.ScrollToSection(section))
            }
        }
        if (initialSection != NavigationSection.ABOUT) {
            _events.tryEmit(UiEvent.ScrollToSection(initialSection))
        }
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
            is PortfolioIntent.ToggleSidebar -> toggleSidebar()
            is PortfolioIntent.SetSidebarCollapsed -> setSidebarCollapsed(intent.collapsed)
            is PortfolioIntent.SelectSection -> selectSection(intent.section)
            is PortfolioIntent.OnVisibleSectionChanged -> onVisibleSectionChanged(intent.section)
        }
    }

    private fun loadPortfolioData() {
        viewModelScope.launch {
            val overview = getPortfolioOverviewUseCase()
            val mediumUrl = overview.contactInfo.medium

            _uiState.update {
                it.copy(
                    portfolioState = it.portfolioState.copy(
                        profile = overview.profile,
                        skillGroups = overview.skillGroups.toPersistentList(),
                        projects = overview.projects.toPersistentList(),
                        education = overview.education.toPersistentList(),
                        contactInfo = overview.contactInfo,
                        experience = overview.experience.toPersistentList(),
                        navigationSections = overview.navigationSections.toPersistentList()
                    ),
                    isLoading = false,
                    error = null
                )
            }

            getArticlesUseCase()
                .onSuccess { articles ->
                    if (articles.isNotEmpty()) {
                        _uiState.update {
                            it.copy(
                                portfolioState = it.portfolioState.copy(
                                    articlesState = ArticlesState.Success(
                                        articles.toPersistentList(),
                                        mediumUrl
                                    )
                                )
                            )
                        }
                    }
                }
                .onFailure {
                    _uiState.update { state ->
                        val currentArticles = state.portfolioState.articlesState
                        val nextState = if (currentArticles is ArticlesState.Success) {
                            currentArticles
                        } else {
                            ArticlesState.Success(
                                overview.featuredArticles.toPersistentList(),
                                mediumUrl
                            )
                        }
                        state.copy(
                            portfolioState = state.portfolioState.copy(articlesState = nextState)
                        )
                    }
                }
        }
    }

    private fun selectSection(section: NavigationSection) {
        _uiState.update { it.copy(selectedSection = section) }
        viewModelScope.launch {
            _events.emit(UiEvent.ScrollToSection(section))
        }
    }

    private fun onVisibleSectionChanged(section: NavigationSection) {
        _uiState.update { current ->
            if (current.selectedSection == section) current else current.copy(selectedSection = section)
        }
    }

    private fun toggleDarkMode() {
        _uiState.update { it.copy(isDarkMode = !it.isDarkMode) }
    }

    private fun toggleSidebar() {
        _uiState.update { it.copy(isSidebarCollapsed = !it.isSidebarCollapsed) }
    }

    private fun setSidebarCollapsed(collapsed: Boolean) {
        _uiState.update { current ->
            if (current.isSidebarCollapsed == collapsed) current else current.copy(isSidebarCollapsed = collapsed)
        }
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
        val resume = getResumeDocumentUseCase()
        viewModelScope.launch {
            _events.emit(UiEvent.DownloadResume(resume.url, resume.fileName))
        }
    }
}
