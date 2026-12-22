package com.ranjan.myportfolio.presentation.components.common

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun SectionTitle(
    line1: String,
    line2: String? = null,
    icon: ImageVector? = null,
    isLargeScreen: Boolean = true,
    modifier: Modifier = Modifier
) {
    val primarySize = if (isLargeScreen) 48.sp else 34.sp
    val secondarySize = if (isLargeScreen) 44.sp else 32.sp
    val lineHeight = if (isLargeScreen) 52.sp else 38.sp

    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        icon?.let {
            Icon(imageVector = icon, contentDescription = line2 ?: line1)
        }
        Text(
            text = buildAnnotatedString {
                withStyle(
                    SpanStyle(
                        color = Color.White,
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = primarySize,
                        letterSpacing = (-0.5).sp
                    )
                ) {
                    append(line1)
                }
                line2?.let { second ->
                    appendLine()
                    withStyle(
                        SpanStyle(
                            color = Color.Gray,
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = secondarySize,
                            letterSpacing = (-0.5).sp
                        )
                    ) {
                        append(second)
                    }
                }
            },
            style = MaterialTheme.typography.displayMedium,
            lineHeight = lineHeight
        )
    }
}
