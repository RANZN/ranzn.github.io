package com.ranjan.myportfolio.presentation.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.ranjan.myportfolio.UserData
import com.ranjan.myportfolio.data.models.NavigationSection
import com.ranjan.myportfolio.presentation.components.cards.ExperienceCard
import com.ranjan.myportfolio.presentation.components.common.SectionTitle
import com.ranjan.myportfolio.presentation.components.sections.*
import com.ranjan.myportfolio.presentation.design.DesignSystem
import myportfolio.composeapp.generated.resources.Res
import myportfolio.composeapp.generated.resources.section_experience_line1
import myportfolio.composeapp.generated.resources.section_experience_line2
import myportfolio.composeapp.generated.resources.section_tools_line1
import myportfolio.composeapp.generated.resources.section_tools_line2
import myportfolio.composeapp.generated.resources.tools_ai
import myportfolio.composeapp.generated.resources.tools_backend
import myportfolio.composeapp.generated.resources.tools_databases
import myportfolio.composeapp.generated.resources.tools_development
import myportfolio.composeapp.generated.resources.tools_languages
import myportfolio.composeapp.generated.resources.tools_mobile
import myportfolio.composeapp.generated.resources.tools_version_control
import org.jetbrains.compose.resources.stringResource

@Composable
fun MainContent(
    portfolioState: PortfolioState,
    onClick: (String) -> Unit = {},
    onDownloadResume: () -> Unit = {},
    modifier: Modifier = Modifier,
    isLargeScreen: Boolean,
    scrollState: LazyListState = rememberLazyListState()
) {
    LazyColumn(
        state = scrollState,
        modifier = modifier
            .fillMaxSize()
            .widthIn(max = DesignSystem.Layout.contentMaxWidth)
            .padding(horizontal = if (isLargeScreen) DesignSystem.Spacing.xxl else DesignSystem.Spacing.lg),
        contentPadding = PaddingValues(vertical = DesignSystem.Spacing.xl),
        verticalArrangement = Arrangement.spacedBy(DesignSystem.Spacing.xxl),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        if (isLargeScreen.not()) item {
            ProfileUi(
                profile = portfolioState.profile,
                mediaPlatforms = portfolioState.mediaPlatforms,
                modifier = Modifier,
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
                line1 = stringResource(Res.string.section_tools_line1),
                line2 = stringResource(Res.string.section_tools_line2),
                isLargeScreen = isLargeScreen
            )
        }

        item {
            ToolsSection(
                title = stringResource(Res.string.tools_ai),
                tools = UserData.AI_TOOLS,
            )
        }

        item {
            ToolsSection(
                title = stringResource(Res.string.tools_development),
                tools = UserData.DEVELOPMENT_TOOLS,
            )
        }

        item {
            ToolsSection(
                title = stringResource(Res.string.tools_version_control),
                tools = UserData.VERSION_CONTROL,
            )
        }

        item {
            ToolsSection(
                title = stringResource(Res.string.tools_databases),
                tools = UserData.DATABASES,
            )
        }

        item {
            ToolsSection(
                title = stringResource(Res.string.tools_backend),
                tools = UserData.BACKEND,
            )
        }

        item {
            ToolsSection(
                title = stringResource(Res.string.tools_mobile),
                tools = UserData.MOBILE,
            )
        }

        item {
            ToolsSection(
                title = stringResource(Res.string.tools_languages),
                tools = UserData.LANGUAGES,
            )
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
                line1 = stringResource(Res.string.section_experience_line1),
                line2 = stringResource(Res.string.section_experience_line2),
                isLargeScreen = isLargeScreen
            )
        }

        items(portfolioState.experience) {
            ExperienceCard(experience = it)
        }

        item(NavigationSection.ARTICLES) {
            ArticlesSection(
                articlesState = portfolioState.articlesState,
                onClick = onClick,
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
