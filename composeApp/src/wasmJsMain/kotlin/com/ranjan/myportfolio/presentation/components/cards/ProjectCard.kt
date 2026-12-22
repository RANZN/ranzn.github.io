package com.ranjan.myportfolio.presentation.components.cards

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.hoverable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsHoveredAsState
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ranjan.myportfolio.data.models.Project
import com.ranjan.myportfolio.presentation.design.DesignSystem
import compose.icons.FeatherIcons
import compose.icons.feathericons.ExternalLink
import myportfolio.composeapp.generated.resources.Res
import myportfolio.composeapp.generated.resources.android
import myportfolio.composeapp.generated.resources.badge_production
import myportfolio.composeapp.generated.resources.cd_open_link
import myportfolio.composeapp.generated.resources.jetpackcompose
import myportfolio.composeapp.generated.resources.kotlinMultiplatformIcon
import myportfolio.composeapp.generated.resources.link_docs
import myportfolio.composeapp.generated.resources.link_github
import myportfolio.composeapp.generated.resources.link_play_store
import myportfolio.composeapp.generated.resources.link_view
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource

@Composable
fun ProjectCard(
    project: Project,
    modifier: Modifier = Modifier,
    onClick: (String) -> Unit = {}
) {
    val hasLink = project.link.isNotBlank()
    val interactionSource = remember { MutableInteractionSource() }
    val isHovered by interactionSource.collectIsHoveredAsState()

    val borderColor by animateColorAsState(
        targetValue = when {
            hasLink && isHovered -> MaterialTheme.colorScheme.primary.copy(alpha = 0.85f)
            isHovered -> MaterialTheme.colorScheme.primary.copy(alpha = 0.55f)
            else -> MaterialTheme.colorScheme.primary.copy(alpha = 0.3f)
        }
    )

    val projectIcon = remember(project.technologies) {
        when {
            project.technologies.any {
                it.contains("Kotlin Multiplatform", ignoreCase = true) ||
                    it.contains("Compose Multiplatform", ignoreCase = true)
            } -> Res.drawable.kotlinMultiplatformIcon
            project.technologies.any { it.contains("Jetpack Compose", ignoreCase = true) } ->
                Res.drawable.jetpackcompose
            else -> Res.drawable.android
        }
    }

    val linkLabelRes = remember(project.link) {
        when {
            project.link.contains("github.com", ignoreCase = true) -> Res.string.link_github
            project.link.contains("play.google.com", ignoreCase = true) -> Res.string.link_play_store
            project.link.contains("docs.", ignoreCase = true) -> Res.string.link_docs
            else -> Res.string.link_view
        }
    }
    val linkLabel = stringResource(linkLabelRes)

    val cardModifier = modifier
        .clip(DesignSystem.Cards.shape)
        .hoverable(interactionSource = interactionSource)
        .then(
            if (hasLink) {
                Modifier.clickable(
                    interactionSource = interactionSource,
                    indication = null,
                    onClick = { onClick(project.link) }
                )
            } else {
                Modifier
            }
        )

    Surface(
        modifier = cardModifier,
        shape = DesignSystem.Cards.shape,
        color = MaterialTheme.colorScheme.surface,
        contentColor = MaterialTheme.colorScheme.onSurface,
        border = BorderStroke(1.dp, borderColor),
        tonalElevation = DesignSystem.Elevation.sm
    ) {
        Column(
            modifier = Modifier
                .padding(DesignSystem.Cards.padding)
                .fillMaxSize(),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(DesignSystem.Spacing.md),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        modifier = Modifier.size(42.dp),
                        shape = RoundedCornerShape(10.dp),
                        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.25f))
                    ) {
                        Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(8.dp)) {
                            Image(
                                painter = painterResource(projectIcon),
                                contentDescription = project.title,
                                modifier = Modifier.fillMaxSize()
                            )
                        }
                    }

                    Text(
                        text = project.title,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.weight(1f)
                    )

                    if (hasLink) {
                        Surface(
                            shape = RoundedCornerShape(999.dp),
                            color = MaterialTheme.colorScheme.primaryContainer,
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.35f))
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(5.dp)
                            ) {
                                Text(
                                    text = linkLabel,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer
                                )
                                Icon(
                                    imageVector = FeatherIcons.ExternalLink,
                                    contentDescription = stringResource(Res.string.cd_open_link, linkLabel),
                                    modifier = Modifier.size(13.dp),
                                    tint = MaterialTheme.colorScheme.onPrimaryContainer
                                )
                            }
                        }
                    } else {
                        Surface(
                            shape = RoundedCornerShape(999.dp),
                            color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.55f)
                        ) {
                            Text(
                                text = stringResource(Res.string.badge_production),
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Medium,
                                color = MaterialTheme.colorScheme.onSecondaryContainer,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(DesignSystem.Spacing.md))

                Text(
                    text = project.description,
                    style = MaterialTheme.typography.bodyMedium,
                    lineHeight = 22.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Column {
                Spacer(modifier = Modifier.height(DesignSystem.Spacing.lg))

                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(DesignSystem.Spacing.sm),
                    verticalArrangement = Arrangement.spacedBy(DesignSystem.Spacing.sm)
                ) {
                    project.technologies.forEach { tech ->
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.7f),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.2f))
                        ) {
                            Text(
                                text = tech,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Medium,
                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}
