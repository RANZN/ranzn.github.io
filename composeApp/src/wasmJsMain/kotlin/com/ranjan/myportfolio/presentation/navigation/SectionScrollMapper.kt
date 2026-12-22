package com.ranjan.myportfolio.presentation.navigation

import androidx.compose.foundation.lazy.LazyListState
import com.ranjan.myportfolio.domain.models.NavigationSection

object SectionScrollMapper {

    fun sectionStartIndex(
        section: NavigationSection,
        hasEmbeddedProfile: Boolean,
        skillGroupsCount: Int,
        experienceCount: Int,
    ): Int {
        val base = if (hasEmbeddedProfile) 1 else 0
        val projectsIndex = base + 2 + skillGroupsCount
        val experienceIndex = projectsIndex + 1
        val articlesIndex = experienceIndex + 1 + experienceCount
        val educationIndex = articlesIndex + 1
        val contactIndex = educationIndex + 1

        return when (section) {
            NavigationSection.ABOUT -> base
            NavigationSection.SKILLS -> base + 1
            NavigationSection.PROJECTS -> projectsIndex
            NavigationSection.EXPERIENCE -> experienceIndex
            NavigationSection.ARTICLES -> articlesIndex
            NavigationSection.EDUCATION -> educationIndex
            NavigationSection.CONTACT -> contactIndex
        }
    }

    fun resolveVisibleSection(
        scrollState: LazyListState,
        hasEmbeddedProfile: Boolean,
        skillGroupsCount: Int,
        experienceCount: Int,
    ): NavigationSection {
        val firstVisible = scrollState.layoutInfo.visibleItemsInfo.firstOrNull()
            ?: return NavigationSection.ABOUT

        if (!scrollState.canScrollForward && scrollState.firstVisibleItemIndex > 0) {
            return NavigationSection.CONTACT
        }

        val effectiveIndex = if (firstVisible.size > 0 && firstVisible.offset < -(firstVisible.size * 0.55f)) {
            firstVisible.index + 1
        } else {
            firstVisible.index
        }

        val base = if (hasEmbeddedProfile) 1 else 0
        val skillsEndIndex = base + 1 + skillGroupsCount
        val projectsIndex = skillsEndIndex + 1
        val experienceEndIndex = projectsIndex + 1 + experienceCount
        val articlesIndex = experienceEndIndex + 1
        val educationIndex = articlesIndex + 1

        return when {
            effectiveIndex <= base -> NavigationSection.ABOUT
            effectiveIndex <= skillsEndIndex -> NavigationSection.SKILLS
            effectiveIndex == projectsIndex -> NavigationSection.PROJECTS
            effectiveIndex <= experienceEndIndex -> NavigationSection.EXPERIENCE
            effectiveIndex == articlesIndex -> NavigationSection.ARTICLES
            effectiveIndex == educationIndex -> NavigationSection.EDUCATION
            else -> NavigationSection.CONTACT
        }
    }
}
