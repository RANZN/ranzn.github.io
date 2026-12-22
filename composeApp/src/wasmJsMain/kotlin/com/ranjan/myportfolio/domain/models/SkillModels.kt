package com.ranjan.myportfolio.domain.models

enum class SkillCategory {
    AI_TOOLS,
    DEVELOPMENT_TOOLS,
    VERSION_CONTROL,
    DATABASES,
    BACKEND,
    MOBILE,
    LANGUAGES
}

enum class SkillIcon {
    KOTLIN,
    JAVA,
    ANDROID,
    KOTLIN_MULTIPLATFORM,
    JETPACK_COMPOSE,
    COMPOSE_MULTIPLATFORM,
    KTOR,
    FIREBASE,
    AUTH0,
    SQLITE,
    GIT,
    GITHUB,
    BITBUCKET,
    ANDROID_STUDIO,
    INTELLIJ_IDEA,
    POSTMAN,
    FIGMA,
    CURSOR,
    CLAUDE_CODE,
    CLAUDE,
    GEMINI
}

data class SkillItem(
    val title: String,
    val icon: SkillIcon,
    val description: String? = null
)

data class SkillGroup(
    val category: SkillCategory,
    val items: List<SkillItem>
)
