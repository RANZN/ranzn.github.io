package com.ranjan.myportfolio.presentation.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.ranjan.myportfolio.data.models.Profile
import com.ranjan.myportfolio.presentation.components.common.SocialMediaButton
import com.ranjan.myportfolio.presentation.design.DesignSystem
import compose.icons.FeatherIcons
import compose.icons.feathericons.Download
import kotlinx.collections.immutable.PersistentList
import myportfolio.composeapp.generated.resources.Res
import myportfolio.composeapp.generated.resources.action_download_resume
import myportfolio.composeapp.generated.resources.cd_profile_picture
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource

@Composable
fun ProfileUi(
    profile: Profile,
    mediaPlatforms: PersistentList<SocialMediaPlatform>,
    modifier: Modifier = Modifier,
    onPlatformClick: (String) -> Unit,
    onDownloadResume: () -> Unit = {},
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(24.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = DesignSystem.Cards.defaultElevationDp),
        colors = CardDefaults.cardColors(containerColor = Color.White, contentColor = Color.Black),
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Card(
                modifier = Modifier.padding(horizontal = 48.dp, vertical = 24.dp),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = DesignSystem.Cards.defaultElevationDp),
            ) {
                Image(
                    painter = painterResource(profile.profileImageRes),
                    contentDescription = stringResource(Res.string.cd_profile_picture),
                    modifier = Modifier
                )
            }
            Text(
                profile.name,
                style = MaterialTheme.typography.headlineLarge,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(horizontal = 16.dp)
            )
            Spacer(modifier = Modifier.weight(1f))
            Text(
                profile.title,
                style = MaterialTheme.typography.titleLarge,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)
            )

            Row(
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp, Alignment.CenterHorizontally)
            ) {
                mediaPlatforms.forEach { platform ->
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = Color(0xFFF6F8FA),
                        border = BorderStroke(1.dp, Color(0xFFD0D7DE))
                    ) {
                        SocialMediaButton(
                            icon = platform.icon,
                            label = platform.label,
                            url = platform.url,
                            onClick = onPlatformClick,
                            modifier = Modifier.size(44.dp)
                        )
                    }
                }
            }

            Button(
                onClick = onDownloadResume,
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF0969DA),
                    contentColor = Color.White
                ),
                modifier = Modifier.padding(bottom = 16.dp)
            ) {
                Icon(
                    imageVector = FeatherIcons.Download,
                    contentDescription = stringResource(Res.string.action_download_resume),
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = stringResource(Res.string.action_download_resume),
                    fontWeight = FontWeight.SemiBold
                )
            }
            Spacer(modifier = Modifier.height(4.dp))
        }
    }
}