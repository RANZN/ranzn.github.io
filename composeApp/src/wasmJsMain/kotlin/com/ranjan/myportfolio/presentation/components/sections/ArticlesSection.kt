package com.ranjan.myportfolio.presentation.components.sections

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.BorderStroke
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
import com.ranjan.myportfolio.presentation.components.LoadingScreen
import com.ranjan.myportfolio.presentation.components.cards.ArticleCard
import com.ranjan.myportfolio.presentation.components.common.SectionTitle
import com.ranjan.myportfolio.presentation.design.DesignSystem
import com.ranjan.myportfolio.presentation.ui.ArticlesState
import compose.icons.FeatherIcons
import compose.icons.SimpleIcons
import compose.icons.feathericons.ExternalLink
import compose.icons.simpleicons.Medium
import myportfolio.composeapp.generated.resources.Res
import myportfolio.composeapp.generated.resources.articles_badge
import myportfolio.composeapp.generated.resources.articles_error_more
import myportfolio.composeapp.generated.resources.articles_view_all
import myportfolio.composeapp.generated.resources.section_articles
import org.jetbrains.compose.resources.stringResource

@Composable
fun ArticlesSection(
    articlesState: ArticlesState,
    onClick: (String) -> Unit = {},
    isLargeScreen: Boolean = true,
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(DesignSystem.Spacing.xl)
    ) {
        SectionTitle(
            title = stringResource(Res.string.section_articles),
            badge = stringResource(Res.string.articles_badge),
            isLargeScreen = isLargeScreen
        )

        when (articlesState) {
            is ArticlesState.Error -> {
                ArticlesMoreButton(
                    text = stringResource(Res.string.articles_error_more),
                    onClick = { onClick(articlesState.mediumUrl) }
                )
            }

            ArticlesState.Loading -> {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = DesignSystem.Cards.shape,
                    color = MaterialTheme.colorScheme.surface.copy(alpha = 0.65f),
                    contentColor = MaterialTheme.colorScheme.onSurface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.7f)),
                    tonalElevation = 0.dp
                ) {
                    LoadingScreen(modifier = Modifier.padding(vertical = 40.dp))
                }
            }

            is ArticlesState.Success -> {
                Column(
                    verticalArrangement = Arrangement.spacedBy(DesignSystem.Spacing.lg)
                ) {
                    articlesState.articles.forEach { article ->
                        ArticleCard(article, onClick)
                    }
                    ArticlesMoreButton(
                        text = stringResource(Res.string.articles_view_all),
                        onClick = { onClick(articlesState.mediumUrl) }
                    )
                }
            }
        }
    }
}

@Composable
fun ArticlesMoreButton(
    text: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isHovered by interactionSource.collectIsHoveredAsState()
    val borderColor by animateColorAsState(
        targetValue = if (isHovered) {
            MaterialTheme.colorScheme.primary.copy(alpha = 0.75f)
        } else {
            MaterialTheme.colorScheme.outline.copy(alpha = 0.7f)
        }
    )

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .clip(DesignSystem.Cards.shape)
            .hoverable(interactionSource = interactionSource)
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                onClick = onClick
            ),
        shape = DesignSystem.Cards.shape,
        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.65f),
        contentColor = MaterialTheme.colorScheme.onSurface,
        border = BorderStroke(1.dp, borderColor),
        tonalElevation = 0.dp
    ) {
        Row(
            modifier = Modifier.padding(horizontal = DesignSystem.Cards.padding, vertical = 18.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(DesignSystem.Spacing.md)
        ) {
            Surface(
                modifier = Modifier.size(38.dp),
                shape = RoundedCornerShape(10.dp),
                color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.75f)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = SimpleIcons.Medium,
                        contentDescription = text,
                        modifier = Modifier.size(20.dp),
                        tint = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }
            }

            Text(
                text = text,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.weight(1f)
            )

            Icon(
                imageVector = FeatherIcons.ExternalLink,
                contentDescription = text,
                modifier = Modifier.size(18.dp),
                tint = MaterialTheme.colorScheme.primary
            )
        }
    }
}
