package com.ranjan.myportfolio

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.ranjan.myportfolio.domain.models.NavigationSection
import com.ranjan.myportfolio.presentation.components.AnimatedBackground
import com.ranjan.myportfolio.presentation.components.ErrorScreen
import com.ranjan.myportfolio.presentation.components.LoadingScreen
import com.ranjan.myportfolio.presentation.components.navigation.NavigationSidebar
import com.ranjan.myportfolio.presentation.components.navigation.TopNavigationBar
import com.ranjan.myportfolio.presentation.design.DesignSystem
import com.ranjan.myportfolio.presentation.mappers.toSocialMediaPlatforms
import com.ranjan.myportfolio.presentation.navigation.SectionScrollMapper
import com.ranjan.myportfolio.presentation.theme.PortfolioDarkColorScheme
import com.ranjan.myportfolio.presentation.theme.PortfolioLightColorScheme
import com.ranjan.myportfolio.presentation.ui.*
import com.ranjan.myportfolio.presentation.util.forwardScrollTo
import kotlinx.browser.document
import kotlinx.browser.window
import kotlinx.coroutines.flow.distinctUntilChanged
import myportfolio.composeapp.generated.resources.Res
import myportfolio.composeapp.generated.resources.document_title
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel
import org.w3c.dom.HTMLAnchorElement

@Composable
fun App() {
    val viewModel: PortfolioViewModel = koinViewModel()
    val uiState by viewModel.uiState.collectAsState()
    val portfolioState = uiState.portfolioState

    val documentTitle = stringResource(Res.string.document_title, portfolioState.profile.name)
    LaunchedEffect(documentTitle) {
        document.title = documentTitle
    }

    MaterialTheme(
        colorScheme = if (uiState.isDarkMode) PortfolioDarkColorScheme else PortfolioLightColorScheme
    ) {
        BoxWithConstraints(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
        ) {
            AnimatedBackground(modifier = Modifier.fillMaxSize())

            val showSidebar = maxWidth >= 900.dp
            val shouldCollapseSidebar = maxWidth < 1200.dp
            val isLargeContent = maxWidth >= 1150.dp
            val isCompactTopBar = maxWidth < 640.dp
            val hasEmbeddedProfile = !showSidebar
            val sharedScrollState = rememberLazyListState()
            val skillGroupsCount = portfolioState.skillGroups.size
            val experienceCount = portfolioState.experience.size

            LaunchedEffect(shouldCollapseSidebar) {
                if (showSidebar) {
                    viewModel.handleIntent(PortfolioIntent.SetSidebarCollapsed(shouldCollapseSidebar))
                }
            }

            LaunchedEffect(viewModel, hasEmbeddedProfile, skillGroupsCount, experienceCount) {
                viewModel.events.collect { event ->
                    when (event) {
                        is UiEvent.OpenUrl -> window.open(event.url, "_blank")
                        is UiEvent.DownloadResume -> triggerResumeDownload(event.url, event.fileName)
                        is UiEvent.ScrollToSection -> {
                            sharedScrollState.animateScrollToItem(
                                SectionScrollMapper.sectionStartIndex(
                                    section = event.section,
                                    hasEmbeddedProfile = hasEmbeddedProfile,
                                    skillGroupsCount = skillGroupsCount,
                                    experienceCount = experienceCount
                                )
                            )
                        }
                    }
                }
            }

            when {
                uiState.isLoading -> LoadingScreen()
                uiState.error != null -> ErrorScreen(
                    error = uiState.error!!,
                    onRetry = { viewModel.handleIntent(PortfolioIntent.RefreshData) },
                    onDismiss = { viewModel.handleIntent(PortfolioIntent.ClearError) }
                )

                else -> {
                    val visibleSection by remember(hasEmbeddedProfile, skillGroupsCount, experienceCount) {
                        derivedStateOf {
                            SectionScrollMapper.resolveVisibleSection(
                                scrollState = sharedScrollState,
                                hasEmbeddedProfile = hasEmbeddedProfile,
                                skillGroupsCount = skillGroupsCount,
                                experienceCount = experienceCount
                            )
                        }
                    }

                    LaunchedEffect(Unit) {
                        if (uiState.selectedSection != NavigationSection.ABOUT) {
                            sharedScrollState.scrollToItem(
                                SectionScrollMapper.sectionStartIndex(
                                    section = uiState.selectedSection,
                                    hasEmbeddedProfile = hasEmbeddedProfile,
                                    skillGroupsCount = skillGroupsCount,
                                    experienceCount = experienceCount
                                )
                            )
                        }
                    }

                    LaunchedEffect(hasEmbeddedProfile, skillGroupsCount, experienceCount) {
                        snapshotFlow { visibleSection }
                            .distinctUntilChanged()
                            .collect { section ->
                                viewModel.handleIntent(PortfolioIntent.OnVisibleSectionChanged(section))
                            }
                    }

                    val socialPlatforms = remember(portfolioState.contactInfo) {
                        portfolioState.contactInfo.toSocialMediaPlatforms()
                    }

                    if (showSidebar) {
                        Row(modifier = Modifier.fillMaxSize()) {
                            NavigationSidebar(
                                navigationSections = portfolioState.navigationSections,
                                selectedSection = { uiState.selectedSection },
                                onSectionSelected = {
                                    viewModel.handleIntent(PortfolioIntent.SelectSection(it))
                                },
                                isCollapsed = uiState.isSidebarCollapsed,
                                onToggleCollapse = {
                                    viewModel.handleIntent(PortfolioIntent.ToggleSidebar)
                                },
                                isDarkMode = uiState.isDarkMode,
                                onToggleDarkMode = {
                                    viewModel.handleIntent(PortfolioIntent.ToggleDarkMode)
                                },
                            )
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .fillMaxHeight()
                                    .forwardScrollTo(sharedScrollState),
                                contentAlignment = Alignment.Center
                            ) {
                                Row(
                                    modifier = Modifier
                                        .widthIn(max = DesignSystem.Layout.contentMaxWidth)
                                        .fillMaxHeight()
                                        .padding(horizontal = DesignSystem.Spacing.lg),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    ProfileUi(
                                        profile = portfolioState.profile,
                                        mediaPlatforms = socialPlatforms,
                                        modifier = Modifier
                                            .weight(0.38f)
                                            .padding(vertical = DesignSystem.Spacing.lg),
                                        onPlatformClick = { viewModel.launchUrl(it) },
                                        onDownloadResume = { viewModel.downloadResume() },
                                    )
                                    MainContent(
                                        portfolioState = portfolioState,
                                        onClick = { viewModel.launchUrl(it) },
                                        onDownloadResume = { viewModel.downloadResume() },
                                        modifier = Modifier.weight(1f).fillMaxHeight(),
                                        isLargeScreen = isLargeContent,
                                        showEmbeddedProfile = false,
                                        scrollState = sharedScrollState,
                                    )
                                }
                            }
                        }
                    } else {
                        Column(modifier = Modifier.fillMaxSize()) {
                            TopNavigationBar(
                                navigationSections = portfolioState.navigationSections,
                                selectedSection = { uiState.selectedSection },
                                onSectionSelected = {
                                    viewModel.handleIntent(PortfolioIntent.SelectSection(it))
                                },
                                isCompact = isCompactTopBar,
                                isDarkMode = uiState.isDarkMode,
                                onToggleDarkMode = { viewModel.handleIntent(PortfolioIntent.ToggleDarkMode) },
                            )
                            MainContent(
                                portfolioState = portfolioState,
                                onClick = { viewModel.launchUrl(it) },
                                onDownloadResume = { viewModel.downloadResume() },
                                modifier = Modifier.weight(1f),
                                isLargeScreen = isLargeContent,
                                showEmbeddedProfile = true,
                                scrollState = sharedScrollState
                            )
                        }
                    }
                }
            }
        }
    }
}

private fun triggerResumeDownload(url: String, fileName: String) {
    val anchor = document.createElement("a") as HTMLAnchorElement
    anchor.href = url
    anchor.download = fileName
    anchor.target = "_blank"
    anchor.rel = "noopener"
    document.body?.appendChild(anchor)
    anchor.click()
    document.body?.removeChild(anchor)
}
