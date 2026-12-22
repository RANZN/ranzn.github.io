package com.ranjan.myportfolio.presentation.components.sections

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ranjan.myportfolio.domain.models.SkillGroup
import com.ranjan.myportfolio.domain.models.SkillIcon
import com.ranjan.myportfolio.domain.models.SkillItem
import com.ranjan.myportfolio.presentation.components.common.SectionTitleBody
import com.ranjan.myportfolio.presentation.design.DesignSystem
import com.ranjan.myportfolio.presentation.mappers.toTitleRes
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource

@Composable
fun ToolsSection(
    skillGroup: SkillGroup,
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(DesignSystem.Spacing.sm)
    ) {
        SectionTitleBody(stringResource(skillGroup.category.toTitleRes()))

        FlowRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            skillGroup.items.forEach { tool ->
                ToolPill(tool)
            }
        }
    }
}

@Composable
private fun ToolPill(item: SkillItem) {
    Surface(
        shape = RoundedCornerShape(10.dp),
        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.68f),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.78f))
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            when (val icon = item.icon) {
                is SkillIcon.Resource -> {
                    Image(
                        painter = painterResource(icon.drawableRes),
                        contentDescription = item.title,
                        modifier = Modifier.size(18.dp)
                    )
                }

                is SkillIcon.Vector -> {
                    Icon(
                        imageVector = icon.imageVector,
                        contentDescription = item.title,
                        tint = icon.tintColor,
                        modifier = Modifier.size(17.dp)
                    )
                }
            }

            Text(
                text = item.title,
                fontSize = 13.sp,
                fontWeight = FontWeight.Medium,
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 1
            )
        }
    }
}
