package com.ranjan.myportfolio.domain.models

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import org.jetbrains.compose.resources.DrawableResource

enum class SkillCategory {
    LANGUAGES,
    KMP,
    ANDROID,
    ARCHITECTURE,
    DEPENDENCY_INJECTION,
    BACKEND,
    DATABASES,
    DEVELOPMENT_TOOLS,
    VERSION_CONTROL,
    AI_TOOLS
}

sealed interface SkillIcon {
    data class Resource(val drawableRes: DrawableResource) : SkillIcon
    data class Vector(val imageVector: ImageVector, val tintColor: Color) : SkillIcon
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
