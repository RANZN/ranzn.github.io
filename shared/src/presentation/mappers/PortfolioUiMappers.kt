package com.ranjan.myportfolio.presentation.mappers

import com.ranjan.myportfolio.domain.models.ContactInfo
import com.ranjan.myportfolio.domain.models.NavigationSection
import com.ranjan.myportfolio.domain.models.SkillCategory
import com.ranjan.myportfolio.presentation.ui.SocialMediaPlatform
import compose.icons.FeatherIcons
import compose.icons.SimpleIcons
import compose.icons.feathericons.Mail
import compose.icons.feathericons.Phone
import compose.icons.simpleicons.Github
import compose.icons.simpleicons.Linkedin
import compose.icons.simpleicons.Medium
import compose.icons.simpleicons.Twitter
import kotlinx.collections.immutable.PersistentList
import kotlinx.collections.immutable.toPersistentList
import com.ranjan.myportfolio.resources.*
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.StringResource

fun NavigationSection.toTitleRes(): StringResource = when (this) {
    NavigationSection.ABOUT -> Res.string.nav_about
    NavigationSection.SKILLS -> Res.string.nav_skills
    NavigationSection.PROJECTS -> Res.string.nav_projects
    NavigationSection.EXPERIENCE -> Res.string.nav_experience
    NavigationSection.ARTICLES -> Res.string.nav_articles
    NavigationSection.EDUCATION -> Res.string.nav_education
    NavigationSection.CONTACT -> Res.string.nav_contact
}

fun NavigationSection.toIconRes(): DrawableResource = when (this) {
    NavigationSection.ABOUT -> Res.drawable.user
    NavigationSection.SKILLS -> Res.drawable.star
    NavigationSection.PROJECTS -> Res.drawable.briefcase
    NavigationSection.EXPERIENCE -> Res.drawable.briefcase
    NavigationSection.ARTICLES -> Res.drawable.file_text
    NavigationSection.EDUCATION -> Res.drawable.book_open
    NavigationSection.CONTACT -> Res.drawable.mail
}

fun SkillCategory.toTitleRes(): StringResource = when (this) {
    SkillCategory.LANGUAGES -> Res.string.tools_languages
    SkillCategory.KMP -> Res.string.tools_kmp
    SkillCategory.ANDROID -> Res.string.tools_android
    SkillCategory.ARCHITECTURE -> Res.string.tools_architecture
    SkillCategory.DEPENDENCY_INJECTION -> Res.string.tools_di
    SkillCategory.BACKEND -> Res.string.tools_backend
    SkillCategory.DATABASES -> Res.string.tools_databases
    SkillCategory.DEVELOPMENT_TOOLS -> Res.string.tools_development
    SkillCategory.VERSION_CONTROL -> Res.string.tools_version_control
    SkillCategory.AI_TOOLS -> Res.string.tools_ai
}

fun ContactInfo.toSocialMediaPlatforms(): PersistentList<SocialMediaPlatform> = buildList {
    mailtoUri()?.let { uri ->
        add(
            SocialMediaPlatform(
                icon = FeatherIcons.Mail,
                label = "Email",
                url = uri
            )
        )
    }
    telUri()?.let { uri ->
        add(
            SocialMediaPlatform(
                icon = FeatherIcons.Phone,
                label = "Phone",
                url = uri
            )
        )
    }
    add(
        SocialMediaPlatform(
            icon = SimpleIcons.Linkedin,
            label = "LinkedIn",
            url = linkedin
        )
    )
    add(
        SocialMediaPlatform(
            icon = SimpleIcons.Medium,
            label = "Medium",
            url = medium
        )
    )
    twitter?.let { twitterUrl ->
        add(
            SocialMediaPlatform(
                icon = SimpleIcons.Twitter,
                label = "Twitter",
                url = twitterUrl
            )
        )
    }
    add(
        SocialMediaPlatform(
            icon = SimpleIcons.Github,
            label = "GitHub",
            url = github
        )
    )
}.toPersistentList()
