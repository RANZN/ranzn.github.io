package com.ranjan.myportfolio.presentation.components.common

import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp

@Composable
fun SocialMediaButton(
    icon: ImageVector,
    label: String,
    url: String,
    onClick: (String) -> Unit = {},
    modifier: Modifier = Modifier
) {
    val iconTint = when (label.lowercase()) {
        "email" -> Color(0xFFD93025)
        "phone" -> Color(0xFF16A34A)
        "linkedin" -> Color(0xFF0A66C2)
        "github" -> Color(0xFF6E5494)
        "medium" -> Color(0xFF1A8917)
        "twitter" -> Color(0xFF1DA1F2)
        else -> Color(0xFF0969DA)
    }

    IconButton(
        onClick = { onClick(url) },
        modifier = modifier.height(56.dp),
    ) {
        Icon(
            imageVector = icon,
            contentDescription = label,
            tint = iconTint,
            modifier = Modifier.size(22.dp)
        )
    }
}
