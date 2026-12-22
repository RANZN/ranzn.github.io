package com.ranjan.myportfolio.presentation.components.sections

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import com.ranjan.myportfolio.domain.models.Education
import com.ranjan.myportfolio.presentation.components.cards.EducationCard
import com.ranjan.myportfolio.presentation.components.common.SectionTitle
import com.ranjan.myportfolio.presentation.design.DesignSystem
import kotlinx.collections.immutable.PersistentList
import myportfolio.composeapp.generated.resources.Res
import myportfolio.composeapp.generated.resources.section_education
import org.jetbrains.compose.resources.stringResource

@Composable
fun EducationSection(education: PersistentList<Education>, isLargeScreen: Boolean) {
    Column(
        verticalArrangement = Arrangement.spacedBy(DesignSystem.Spacing.xl)
    ) {
        SectionTitle(
            title = stringResource(Res.string.section_education),
            isLargeScreen = isLargeScreen
        )

        Column(
            verticalArrangement = Arrangement.spacedBy(DesignSystem.Spacing.lg)
        ) {
            education.forEach { edu ->
                EducationCard(edu)
            }
        }
    }
}
