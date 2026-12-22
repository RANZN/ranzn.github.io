package com.ranjan.myportfolio.presentation.components.navigation

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ranjan.myportfolio.domain.models.NavigationSection
import com.ranjan.myportfolio.presentation.design.DesignSystem
import com.ranjan.myportfolio.presentation.mappers.toIconRes
import com.ranjan.myportfolio.presentation.mappers.toTitleRes
import compose.icons.FeatherIcons
import compose.icons.feathericons.Moon
import compose.icons.feathericons.Sun
import myportfolio.composeapp.generated.resources.Res
import myportfolio.composeapp.generated.resources.cd_dark_mode
import myportfolio.composeapp.generated.resources.cd_light_mode
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource

@Composable
fun TopNavigationBar(
    navigationSections: List<NavigationSection>,
    selectedSection: () -> NavigationSection,
    onSectionSelected: (NavigationSection) -> Unit,
    isCompact: Boolean,
    isDarkMode: Boolean,
    onToggleDarkMode: () -> Unit,
    modifier: Modifier = Modifier
) {
    val activeSection = selectedSection()

    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.background.copy(alpha = 0.65f))
    ) {
        Box(
            modifier = Modifier.fillMaxWidth(),
            contentAlignment = Alignment.Center
        ) {
            Row(
                modifier = Modifier
                    .widthIn(max = DesignSystem.Layout.contentMaxWidth)
                    .fillMaxWidth()
                    .padding(
                        horizontal = if (isCompact) DesignSystem.Spacing.md else DesignSystem.Spacing.xxl,
                        vertical = DesignSystem.Spacing.sm
                    ),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    modifier = Modifier
                        .weight(1f)
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(if (isCompact) 4.dp else 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    navigationSections.forEach { section ->
                        SectionNavTab(
                            section = section,
                            isSelected = activeSection == section,
                            showIcon = isCompact,
                            showLabel = !isCompact || activeSection == section,
                            onClick = { onSectionSelected(section) }
                        )
                    }
                }

                IconButton(
                    onClick = onToggleDarkMode,
                    modifier = Modifier.size(36.dp)
                ) {
                    Icon(
                        imageVector = if (isDarkMode) FeatherIcons.Sun else FeatherIcons.Moon,
                        contentDescription = stringResource(
                            if (isDarkMode) Res.string.cd_light_mode else Res.string.cd_dark_mode
                        ),
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
        }

        HorizontalDivider(
            thickness = 1.dp,
            color = MaterialTheme.colorScheme.outline.copy(alpha = 0.45f)
        )
    }
}

@Composable
private fun SectionNavTab(
    section: NavigationSection,
    isSelected: Boolean,
    showIcon: Boolean,
    showLabel: Boolean,
    onClick: () -> Unit
) {
    val contentColor by animateColorAsState(
        targetValue = if (isSelected) {
            MaterialTheme.colorScheme.onBackground
        } else {
            MaterialTheme.colorScheme.onSurfaceVariant
        }
    )
    val indicatorColor by animateColorAsState(
        targetValue = if (isSelected) {
            MaterialTheme.colorScheme.primary
        } else {
            Color.Transparent
        }
    )
    val containerColor by animateColorAsState(
        targetValue = if (isSelected) {
            MaterialTheme.colorScheme.surface.copy(alpha = 0.85f)
        } else {
            Color.Transparent
        }
    )

    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(8.dp),
        color = containerColor
    ) {
        val sectionTitle = stringResource(section.toTitleRes())
        Column(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                if (showIcon) {
                    Icon(
                        painter = painterResource(section.toIconRes()),
                        contentDescription = sectionTitle,
                        modifier = Modifier.size(15.dp),
                        tint = contentColor
                    )
                }
                if (showLabel) {
                    Text(
                        text = sectionTitle,
                        fontSize = 14.sp,
                        fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Medium,
                        color = contentColor,
                        maxLines = 1
                    )
                }
            }
            Box(
                modifier = Modifier
                    .width(if (isSelected) 20.dp else 0.dp)
                    .height(2.dp)
                    .clip(RoundedCornerShape(999.dp))
                    .background(indicatorColor)
            )
        }
    }
}
