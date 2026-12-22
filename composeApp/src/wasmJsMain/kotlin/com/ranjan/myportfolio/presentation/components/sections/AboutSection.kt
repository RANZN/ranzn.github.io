package com.ranjan.myportfolio.presentation.components.sections

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ranjan.myportfolio.data.models.Profile
import com.ranjan.myportfolio.presentation.design.DesignSystem
import myportfolio.composeapp.generated.resources.Res
import myportfolio.composeapp.generated.resources.about_highlight_android
import myportfolio.composeapp.generated.resources.about_highlight_fintech
import myportfolio.composeapp.generated.resources.about_highlight_kmp
import org.jetbrains.compose.resources.stringResource

@Composable
fun AboutSection(
    profile: Profile,
    isLargeScreen: Boolean = true
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = DesignSystem.Spacing.xs),
        shape = DesignSystem.Cards.shape,
        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.88f),
        contentColor = MaterialTheme.colorScheme.onSurface
    ) {
        Column(
            modifier = Modifier.padding(DesignSystem.Cards.padding),
            verticalArrangement = Arrangement.spacedBy(DesignSystem.Spacing.lg)
        ) {
            val primaryColor = MaterialTheme.colorScheme.onSurface
            val secondaryColor = MaterialTheme.colorScheme.onSurfaceVariant

            val roleText = remember(profile.role, isLargeScreen, primaryColor, secondaryColor) {
                val role = profile.role.split(" ").filter { it.isNotBlank() }
                val primarySize = if (isLargeScreen) 76.sp else 46.sp
                val secondarySize = if (isLargeScreen) 72.sp else 44.sp

                buildAnnotatedString {
                    if (role.isNotEmpty()) {
                        withStyle(
                            SpanStyle(
                                color = primaryColor,
                                fontSize = primarySize
                            )
                        ) {
                            append(role.first())
                        }

                        role.drop(1).forEach { part ->
                            withStyle(
                                SpanStyle(
                                    color = secondaryColor,
                                    fontSize = secondarySize
                                )
                            ) {
                                append("\n")
                                append(part)
                            }
                        }
                    }
                }
            }

            Text(
                text = roleText,
                style = MaterialTheme.typography.displayLarge,
                fontWeight = FontWeight.ExtraBold,
                lineHeight = if (isLargeScreen) 80.sp else 50.sp
            )

            Text(
                text = profile.aboutDescription,
                style = MaterialTheme.typography.bodyLarge,
                lineHeight = 26.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.fillMaxWidth()
            )

            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(DesignSystem.Spacing.sm),
                verticalArrangement = Arrangement.spacedBy(DesignSystem.Spacing.sm)
            ) {
                AboutHighlightPill(stringResource(Res.string.about_highlight_android))
                AboutHighlightPill(stringResource(Res.string.about_highlight_kmp))
                AboutHighlightPill(stringResource(Res.string.about_highlight_fintech))
            }
        }
    }
}

@Composable
private fun AboutHighlightPill(text: String) {
    Surface(
        shape = RoundedCornerShape(10.dp),
        color = MaterialTheme.colorScheme.primaryContainer
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(6.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.onPrimaryContainer)
            )
            Text(
                text = text,
                fontSize = 13.sp,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )
        }
    }
}
