package com.ranjan.myportfolio.presentation.mappers

import com.ranjan.myportfolio.domain.models.ContactInfo
import com.ranjan.myportfolio.domain.models.NavigationSection
import com.ranjan.myportfolio.domain.models.SkillCategory
import com.ranjan.myportfolio.domain.models.SkillIcon
import com.ranjan.myportfolio.presentation.ui.SocialMediaPlatform
import compose.icons.SimpleIcons
import compose.icons.simpleicons.Github
import compose.icons.simpleicons.Linkedin
import compose.icons.simpleicons.Medium
import compose.icons.simpleicons.Twitter
import kotlinx.collections.immutable.PersistentList
import kotlinx.collections.immutable.toPersistentList
import myportfolio.composeapp.generated.resources.*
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
    SkillCategory.AI_TOOLS -> Res.string.tools_ai
    SkillCategory.DEVELOPMENT_TOOLS -> Res.string.tools_development
    SkillCategory.VERSION_CONTROL -> Res.string.tools_version_control
    SkillCategory.DATABASES -> Res.string.tools_databases
    SkillCategory.BACKEND -> Res.string.tools_backend
    SkillCategory.MOBILE -> Res.string.tools_mobile
    SkillCategory.LANGUAGES -> Res.string.tools_languages
}

fun SkillIcon.toDrawableRes(): DrawableResource = when (this) {
    SkillIcon.KOTLIN -> Res.drawable.kotlin
    SkillIcon.JAVA -> Res.drawable.java
    SkillIcon.ANDROID -> Res.drawable.android
    SkillIcon.KOTLIN_MULTIPLATFORM -> Res.drawable.kotlinMultiplatformIcon
    SkillIcon.JETPACK_COMPOSE -> Res.drawable.jetpackcompose
    SkillIcon.COMPOSE_MULTIPLATFORM -> Res.drawable.composeMultiplatformIcon
    SkillIcon.KTOR -> Res.drawable.ktor
    SkillIcon.FIREBASE -> Res.drawable.firebase
    SkillIcon.AUTH0 -> Res.drawable.auth0
    SkillIcon.SQLITE -> Res.drawable.sqlite
    SkillIcon.GIT -> Res.drawable.git
    SkillIcon.GITHUB -> Res.drawable.github
    SkillIcon.BITBUCKET -> Res.drawable.bitbucket
    SkillIcon.ANDROID_STUDIO -> Res.drawable.androidstudio
    SkillIcon.INTELLIJ_IDEA -> Res.drawable.intellijidea
    SkillIcon.POSTMAN -> Res.drawable.postman
    SkillIcon.FIGMA -> Res.drawable.figma
    SkillIcon.CURSOR -> Res.drawable.cursor
    SkillIcon.CLAUDE_CODE -> Res.drawable.claudecode
    SkillIcon.CLAUDE -> Res.drawable.claude
    SkillIcon.GEMINI -> Res.drawable.googlegemini
}

fun ContactInfo.toSocialMediaPlatforms(): PersistentList<SocialMediaPlatform> = buildList {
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
