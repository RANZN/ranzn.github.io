package com.ranjan.myportfolio.presentation.components.sections

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ranjan.myportfolio.domain.models.ContactInfo
import com.ranjan.myportfolio.presentation.components.common.SectionTitle
import com.ranjan.myportfolio.presentation.design.DesignSystem
import compose.icons.FeatherIcons
import compose.icons.SimpleIcons
import compose.icons.feathericons.Download
import compose.icons.feathericons.Mail
import compose.icons.simpleicons.Github
import compose.icons.simpleicons.Linkedin
import compose.icons.simpleicons.Medium
import compose.icons.simpleicons.Twitter
import myportfolio.composeapp.generated.resources.Res
import myportfolio.composeapp.generated.resources.contact_email
import myportfolio.composeapp.generated.resources.contact_github
import myportfolio.composeapp.generated.resources.contact_headline
import myportfolio.composeapp.generated.resources.contact_linkedin
import myportfolio.composeapp.generated.resources.contact_medium
import myportfolio.composeapp.generated.resources.contact_resume_pdf
import myportfolio.composeapp.generated.resources.contact_subtitle
import myportfolio.composeapp.generated.resources.contact_twitter
import myportfolio.composeapp.generated.resources.section_contact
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
                val linkedInLabel = stringResource(Res.string.contact_linkedin)
                val githubLabel = stringResource(Res.string.contact_github)
                val twitterLabel = stringResource(Res.string.contact_twitter)
                val mediumLabel = stringResource(Res.string.contact_medium)
                val resumeLabel = stringResource(Res.string.contact_resume_pdf)

                val contactMethods = buildList {
                    add(
                        ContactMethod(
                            icon = FeatherIcons.Mail,
                            label = emailLabel,
                            action = { onClick("mailto:${contactInfo.email}") }
                        )
                    )
                    add(
                        ContactMethod(
                            icon = SimpleIcons.Linkedin,
                            label = linkedInLabel,
                            action = { onClick(contactInfo.linkedin) }
                        )
                    )
                    add(
                        ContactMethod(
                            icon = SimpleIcons.Github,
                            label = githubLabel,
                            action = { onClick(contactInfo.github) }
                        )
                    )
                    contactInfo.twitter?.let { twitterUrl ->
                        add(
                            ContactMethod(
                                icon = SimpleIcons.Twitter,
                                label = twitterLabel,
                                action = { onClick(twitterUrl) }
                            )
                        )
                    }
                    contactInfo.medium.let { mediumUrl ->
                        add(
                            ContactMethod(
                                icon = SimpleIcons.Medium,
                                label = mediumLabel,
                                action = { onClick(mediumUrl) }
                            )
                        )
                    }
                    add(
                        ContactMethod(
                            icon = FeatherIcons.Download,
                            label = resumeLabel,
                            isPrimary = true,
                            action = onDownloadResume
                        )
                    )
                }

                if (isLargeScreen) {
                    val chunkedMethods = contactMethods.chunked(2)
                    Column(
                        verticalArrangement = Arrangement.spacedBy(DesignSystem.Spacing.sm)
                    ) {
                        chunkedMethods.forEach { rowMethods ->
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(DesignSystem.Spacing.md),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                rowMethods.forEach { method ->
                                    ContactActionButton(
                                        method = method,
                                        modifier = Modifier.weight(1f)
                                    )
                                }
                                if (rowMethods.size == 1) {
                                    Spacer(modifier = Modifier.weight(1f))
                                }
                            }
                        }
                    }
                } else {
                    Column(
                        verticalArrangement = Arrangement.spacedBy(DesignSystem.Spacing.sm)
                    ) {
                        contactMethods.forEach { method ->
                            ContactActionButton(
                                method = method,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ContactActionButton(
    method: ContactMethod,
    modifier: Modifier = Modifier
) {
    val shape = RoundedCornerShape(12.dp)
    if (method.isPrimary) {
        Button(
            onClick = method.action,
            modifier = modifier.height(46.dp),
            shape = shape
        ) {
            Icon(
                imageVector = method.icon,
                contentDescription = method.label,
                modifier = Modifier.size(18.dp)
            )
            Spacer(modifier = Modifier.width(DesignSystem.Spacing.sm))
            Text(text = method.label, fontWeight = FontWeight.SemiBold)
        }
    } else {
        OutlinedButton(
            onClick = method.action,
            modifier = modifier.height(46.dp),
            shape = shape,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
        ) {
            Icon(
                imageVector = method.icon,
                contentDescription = method.label,
                modifier = Modifier.size(18.dp),
                tint = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.width(DesignSystem.Spacing.sm))
            Text(text = method.label, fontWeight = FontWeight.Medium)
        }
    }
}

data class ContactMethod(
    val icon: androidx.compose.ui.graphics.vector.ImageVector,
    val label: String,
    val isPrimary: Boolean = false,
    val action: () -> Unit
)
