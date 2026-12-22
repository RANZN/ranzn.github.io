package com.ranjan.myportfolio.presentation.components.sections

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ranjan.myportfolio.domain.models.SkillGroup
import com.ranjan.myportfolio.domain.models.SkillItem
import com.ranjan.myportfolio.presentation.components.common.SectionTitleBody
import com.ranjan.myportfolio.presentation.design.DesignSystem
import com.ranjan.myportfolio.presentation.mappers.toDrawableRes
import com.ranjan.myportfolio.presentation.mappers.toTitleRes
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource

@Composable
fun ToolsSection(
    skillGroup: SkillGroup,
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(DesignSystem.Spacing.md)
    ) {
        SectionTitleBody(stringResource(skillGroup.category.toTitleRes()))

        FlowRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            skillGroup.items.forEach { tool ->
                ToolChip(tool)
            }
        }
    }
}

@Composable
private fun ToolChip(item: SkillItem) {
    val title = remember(item.title) {
        val words = item.title.split(' ')

        when {
            words.size == 1 -> words.first()
            words.all { it.length > 2 } -> words.joinToString("\n")
            else -> words.joinToString(" ")
        }
    }

    Surface(
        shape = RoundedCornerShape(12.dp),
        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.65f),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.75f))
    ) {
        Column(
            modifier = Modifier
                .widthIn(min = 96.dp)
                .padding(horizontal = 14.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = painterResource(item.icon.toDrawableRes()),
                contentDescription = item.title,
                modifier = Modifier.size(40.dp)
            )
            Text(
                text = title,
                fontSize = 13.sp,
                lineHeight = 16.sp,
                textAlign = TextAlign.Center,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}
