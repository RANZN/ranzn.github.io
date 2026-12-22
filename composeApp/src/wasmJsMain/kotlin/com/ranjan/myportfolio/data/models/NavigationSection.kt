package com.ranjan.myportfolio.data.models

import myportfolio.composeapp.generated.resources.*
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.StringResource

enum class NavigationSection(
    val title: String,
    val titleRes: StringResource,
    val icon: DrawableResource
) {
    ABOUT("About", Res.string.nav_about, Res.drawable.user),
    SKILLS("Skills", Res.string.nav_skills, Res.drawable.star),
    EXPERIENCE("Experience", Res.string.nav_experience, Res.drawable.briefcase),
    PROJECTS("Projects", Res.string.nav_projects, Res.drawable.briefcase),
    ARTICLES("Articles", Res.string.nav_articles, Res.drawable.file_text),
    EDUCATION("Education", Res.string.nav_education, Res.drawable.book_open),
    CONTACT("Contact", Res.string.nav_contact, Res.drawable.mail);

    companion object {
        fun fromString(name: String): NavigationSection? {
            return entries.find { it.title.equals(name, ignoreCase = true) }
        }

        fun fromUrlHash(hash: String): NavigationSection {
            return fromString(hash) ?: ABOUT
        }
    }
}