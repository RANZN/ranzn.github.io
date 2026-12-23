package com.ranjan.myportfolio.presentation.components.sections

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ranjan.myportfolio.domain.models.ContactInfo
import com.ranjan.myportfolio.presentation.components.common.SectionTitle
import com.ranjan.myportfolio.presentation.design.DesignSystem
import compose.icons.FeatherIcons
import compose.icons.SimpleIcons
import compose.icons.feathericons.Download
import compose.icons.feathericons.ExternalLink
import compose.icons.feathericons.Mail
import compose.icons.feathericons.Phone
import compose.icons.simpleicons.Github
import compose.icons.simpleicons.Linkedin
import compose.icons.simpleicons.Medium
import compose.icons.simpleicons.Twitter
import com.ranjan.myportfolio.resources.Res
import com.ranjan.myportfolio.resources.contact_email
import com.ranjan.myportfolio.resources.contact_github
import com.ranjan.myportfolio.resources.contact_headline
import com.ranjan.myportfolio.resources.contact_linkedin
import com.ranjan.myportfolio.resources.contact_medium
import com.ranjan.myportfolio.resources.contact_phone
import com.ranjan.myportfolio.resources.contact_resume_pdf
import com.ranjan.myportfolio.resources.contact_subtitle
import com.ranjan.myportfolio.resources.contact_twitter
import com.ranjan.myportfolio.resources.section_contact
import org.jetbrains.compose.resources.stringResource

@Composable
fun ContactSection(
    contactInfo: ContactInfo,
    onClick: (String) -> Unit = {},
    onDownloadResume: () -> Unit = {},
    isLargeScreen: Boolean
) {
    Column(verticalArrangement = Arrangement.spacedBy(DesignSystem.Spacing.xl)) {
        SectionTitle(
            title = stringResource(Res.string.section_contact),
            isLargeScreen = isLargeScreen
        )

        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = DesignSystem.Cards.shape,
            color = MaterialTheme.colorScheme.surface.copy(alpha = 0.65f),
            contentColor = MaterialTheme.colorScheme.onSurface,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.7f)),
            tonalElevation = 0.dp
        ) {
            Column(
                modifier = Modifier.padding(DesignSystem.Cards.padding),
                verticalArrangement = Arrangement.spacedBy(DesignSystem.Spacing.md)
            ) {
                Text(
                    text = stringResource(Res.string.contact_headline),
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = stringResource(Res.string.contact_subtitle),
                    style = MaterialTheme.typography.bodyLarge,
                    lineHeight = 24.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Spacer(modifier = Modifier.height(DesignSystem.Spacing.sm))

                val emailLabel = stringResource(Res.string.contact_email)
                val phoneLabel = stringResource(Res.string.contact_phone)
                val linkedInLabel = stringResource(Res.string.contact_linkedin)
                val githubLabel = stringResource(Res.string.contact_github)
                val twitterLabel = stringResource(Res.string.contact_twitter)
                val mediumLabel = stringResource(Res.string.contact_medium)
                val resumeLabel = stringResource(Res.string.contact_resume_pdf)

                val contactMethods = buildList {
                    contactInfo.mailtoUri()?.let { uri ->
                        add(
                            ContactMethod(
                                icon = FeatherIcons.Mail,
                                iconTint = Color(0xFFD93025),
                                label = emailLabel,
                                detail = contactInfo.email,
                                action = { onClick(uri) }
                            )
                        )
                    }
                    contactInfo.telUri()?.let { uri ->
                        add(
                            ContactMethod(
                                icon = FeatherIcons.Phone,
                                iconTint = Color(0xFF16A34A),
                                label = phoneLabel,
                                detail = contactInfo.phone,
                                action = { onClick(uri) }
                            )
                        )
                    }
                    if (contactInfo.linkedin.isNotBlank()) {
                        add(
                            ContactMethod(
                                icon = SimpleIcons.Linkedin,
                                iconTint = Color(0xFF0A66C2),
                                label = linkedInLabel,
                                detail = contactInfo.linkedin,
                                action = { onClick(contactInfo.linkedin) }
                            )
                        )
                    }
                    if (contactInfo.github.isNotBlank()) {
                        add(
                            ContactMethod(
                                icon = SimpleIcons.Github,
                                iconTint = Color(0xFF6E5494),
                                label = githubLabel,
                                detail = contactInfo.github,
                                action = { onClick(contactInfo.github) }
                            )
                        )
                    }
                    contactInfo.twitter?.takeIf(String::isNotBlank)?.let { twitterUrl ->
                        add(
                            ContactMethod(
                                icon = SimpleIcons.Twitter,
                                iconTint = Color(0xFF1DA1F2),
                                label = twitterLabel,
                                detail = twitterUrl,
                                action = { onClick(twitterUrl) }
                            )
                        )
                    }
                    if (contactInfo.medium.isNotBlank()) {
                        add(
                            ContactMethod(
                                icon = SimpleIcons.Medium,
                                iconTint = Color(0xFF1A8917),
                                label = mediumLabel,
                                detail = contactInfo.medium,
                                action = { onClick(contactInfo.medium) }
                            )
                        )
                    }
                }

                if (isLargeScreen) {
                    Column(verticalArrangement = Arrangement.spacedBy(DesignSystem.Spacing.sm)) {
                        contactMethods.chunked(2).forEach { rowMethods ->
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(DesignSystem.Spacing.md),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(IntrinsicSize.Max)
                            ) {
                                rowMethods.forEach { method ->
                                    ContactMethodCard(
                                        method = method,
                                        modifier = Modifier
                                            .weight(1f)
                                            .fillMaxHeight()
                                    )
                                }
                                if (rowMethods.size == 1) {
                                    Spacer(modifier = Modifier.weight(1f))
                                }
                            }
                        }
                    }
                } else {
                    Column(verticalArrangement = Arrangement.spacedBy(DesignSystem.Spacing.sm)) {
                        contactMethods.forEach { method ->
                            ContactMethodCard(
                                method = method,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(DesignSystem.Spacing.xs))

                Button(
                    onClick = onDownloadResume,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(46.dp),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Icon(
                        imageVector = FeatherIcons.Download,
                        contentDescription = resumeLabel,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(DesignSystem.Spacing.sm))
                    Text(text = resumeLabel, fontWeight = FontWeight.SemiBold)
                }
            }
        }
    }
}

@Composable
private fun ContactMethodCard(
    method: ContactMethod,
    modifier: Modifier = Modifier
) {
    Surface(
        onClick = method.action,
        modifier = modifier,
        shape = RoundedCornerShape(12.dp),
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f),
        contentColor = MaterialTheme.colorScheme.onSurface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.7f)),
        tonalElevation = 0.dp
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Surface(
                shape = RoundedCornerShape(10.dp),
                color = method.iconTint.copy(alpha = 0.14f)
            ) {
                Box(
                    modifier = Modifier.size(36.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = method.icon,
                        contentDescription = method.label,
                        tint = method.iconTint,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(2.dp)
            ) {
                Text(
                    text = method.label,
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = method.detail,
                    fontSize = 13.sp,
                    lineHeight = 18.sp,
                    fontWeight = FontWeight.Medium,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }

            Icon(
                imageVector = FeatherIcons.ExternalLink,
                contentDescription = method.label,
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.size(16.dp)
            )
        }
    }
}

private data class ContactMethod(
    val icon: ImageVector,
    val iconTint: Color,
    val label: String,
    val detail: String,
    val action: () -> Unit
)
