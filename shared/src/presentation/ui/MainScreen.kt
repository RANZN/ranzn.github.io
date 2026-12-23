package com.ranjan.myportfolio.presentation.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.ranjan.myportfolio.domain.models.NavigationSection
import com.ranjan.myportfolio.presentation.components.cards.ExperienceCard
import com.ranjan.myportfolio.presentation.components.common.SectionTitle
import com.ranjan.myportfolio.presentation.components.sections.*
import com.ranjan.myportfolio.presentation.design.DesignSystem
import com.ranjan.myportfolio.presentation.mappers.toSocialMediaPlatforms
import com.ranjan.myportfolio.resources.Res
import com.ranjan.myportfolio.resources.experience_badge
import com.ranjan.myportfolio.resources.section_experience
import com.ranjan.myportfolio.resources.section_tools
import org.jetbrains.compose.resources.stringResource

@Composable
fun MainContent(
    portfolioState: PortfolioState,
    onClick: (String) -> Unit = {},
    onDownloadResume: () -> Unit = {},
    modifier: Modifier = Modifier,
    isLargeScreen: Boolean,
    showEmbeddedProfile: Boolean = !isLargeScreen,
    showProfileDownloadResume: Boolean = true,
    scrollState: LazyListState = rememberLazyListState()
) {
    val socialPlatforms = remember(portfolioState.contactInfo) {
        portfolioState.contactInfo.toSocialMediaPlatforms()
    }

    LazyColumn(
        state = scrollState,
        modifier = modifier
            .fillMaxSize()
            .widthIn(max = DesignSystem.Layout.contentMaxWidth)
            .padding(horizontal = if (isLargeScreen) DesignSystem.Spacing.xxl else DesignSystem.Spacing.lg),
        contentPadding = PaddingValues(vertical = DesignSystem.Spacing.xl),
        verticalArrangement = Arrangement.spacedBy(DesignSystem.Spacing.lg),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        if (showEmbeddedProfile) item {
            ProfileUi(
                profile = portfolioState.profile,
                mediaPlatforms = socialPlatforms,
                modifier = Modifier,
                showDownloadResume = showProfileDownloadResume,
                onPlatformClick = onClick,
                onDownloadResume = onDownloadResume,
            )
        }

        item(key = NavigationSection.ABOUT) {
            AboutSection(
                profile = portfolioState.profile,
                isLargeScreen = isLargeScreen
            )
        }

        item(NavigationSection.SKILLS) {
            SectionTitle(
                title = stringResource(Res.string.section_tools),
                isLargeScreen = isLargeScreen
            )
        }

        items(portfolioState.skillGroups) { group ->
            ToolsSection(skillGroup = group)
        }

        item(NavigationSection.PROJECTS) {
            ProjectsSection(
                projects = portfolioState.projects,
                onClick = onClick,
                isLargeScreen = isLargeScreen
            )
        }

        item(NavigationSection.EXPERIENCE) {
            SectionTitle(
                title = stringResource(Res.string.section_experience),
                badge = stringResource(Res.string.experience_badge),
                isLargeScreen = isLargeScreen
            )
        }

        items(portfolioState.experience) { experience ->
            ExperienceCard(experience = experience)
        }

        item(NavigationSection.ARTICLES) {
            ArticlesSection(
                articlesState = portfolioState.articlesState,
                onClick = onClick,
                isLargeScreen = isLargeScreen
            )
        }

        item(NavigationSection.EDUCATION) {
            EducationSection(
                education = portfolioState.education,
                isLargeScreen = isLargeScreen
            )
        }

        item(NavigationSection.CONTACT) {
            ContactSection(
                contactInfo = portfolioState.contactInfo,
                onClick = onClick,
                onDownloadResume = onDownloadResume,
                isLargeScreen = isLargeScreen
            )
        }
    }
}
