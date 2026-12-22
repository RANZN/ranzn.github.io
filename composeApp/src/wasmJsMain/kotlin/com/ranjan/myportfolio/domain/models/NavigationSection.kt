package com.ranjan.myportfolio.domain.models

enum class NavigationSection(val slug: String) {
    ABOUT("About"),
    SKILLS("Skills"),
    PROJECTS("Projects"),
    EXPERIENCE("Experience"),
    ARTICLES("Articles"),
    EDUCATION("Education"),
    CONTACT("Contact");

    companion object {
        fun fromSlug(name: String): NavigationSection? =
            entries.find { it.slug.equals(name, ignoreCase = true) }

        fun fromUrlHash(hash: String): NavigationSection =
            fromSlug(hash) ?: ABOUT
    }
}
