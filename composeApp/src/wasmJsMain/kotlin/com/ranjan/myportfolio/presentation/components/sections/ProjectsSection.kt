package com.ranjan.myportfolio.presentation.components.sections

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.ranjan.myportfolio.data.models.Project
import com.ranjan.myportfolio.presentation.components.cards.ProjectCard
import com.ranjan.myportfolio.presentation.components.common.SectionTitle
import com.ranjan.myportfolio.presentation.design.DesignSystem
import kotlinx.collections.immutable.PersistentList
import myportfolio.composeapp.generated.resources.Res
import myportfolio.composeapp.generated.resources.section_projects_line1
import myportfolio.composeapp.generated.resources.section_projects_line2
import org.jetbrains.compose.resources.stringResource

@Composable
fun ProjectsSection(
    projects: PersistentList<Project>,
    onClick: (String) -> Unit = {},
    isLargeScreen: Boolean
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(DesignSystem.Spacing.xl)
    ) {
        SectionTitle(
            line1 = stringResource(Res.string.section_projects_line1),
            line2 = stringResource(Res.string.section_projects_line2),
            isLargeScreen = isLargeScreen
        )

        if (isLargeScreen) {
            Column(
                verticalArrangement = Arrangement.spacedBy(DesignSystem.Spacing.lg)
            ) {
                projects.chunked(2).forEach { rowProjects ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(IntrinsicSize.Max),
                        horizontalArrangement = Arrangement.spacedBy(DesignSystem.Spacing.lg)
                    ) {
                        rowProjects.forEach { project ->
                            ProjectCard(
                                project = project,
                                modifier = Modifier
                                    .weight(1f)
                                    .fillMaxHeight(),
                                onClick = onClick
                            )
                        }
                        if (rowProjects.size == 1) {
                            Spacer(modifier = Modifier.weight(1f))
                        }
                    }
                }
            }
        } else {
            Column(
                verticalArrangement = Arrangement.spacedBy(DesignSystem.Spacing.lg)
            ) {
                projects.forEach { project ->
                    ProjectCard(
                        project = project,
                        modifier = Modifier.fillMaxWidth(),
                        onClick = onClick
                    )
                }
            }
        }
    }
}
