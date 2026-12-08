package com.example.ui.screens

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Eco
import androidx.compose.material.icons.filled.Pets
import androidx.compose.material.icons.filled.Spa
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.ui.components.BioScanLogoBadge
import com.example.ui.theme.BioBrightGreen
import com.example.ui.theme.BioCream
import com.example.ui.theme.BioDarkGreen
import com.example.ui.theme.BioLightBlue
import com.example.ui.theme.BioLightGreen
import com.example.ui.theme.BioLogoGreen
import com.example.ui.theme.BioMutedInk
import com.example.ui.theme.BioWhite
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(
    isDataLoaded: Boolean,
    isAlreadyLoggedIn: Boolean,
    onNavigateToLogin: () -> Unit,
    onNavigateToHome: () -> Unit
) {
    val scaleAnim = remember { Animatable(0.84f) }
    val alphaAnim = remember { Animatable(0f) }

    LaunchedEffect(Unit) {
        scaleAnim.animateTo(1f, animationSpec = tween(700, easing = FastOutSlowInEasing))
    }
    LaunchedEffect(Unit) {
        alphaAnim.animateTo(1f, animationSpec = tween(650))
    }

    LaunchedEffect(isDataLoaded) {
        if (isDataLoaded) {
            delay(2000L)
            if (isAlreadyLoggedIn) {
                onNavigateToHome()
            } else {
                onNavigateToLogin()
            }
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(BioCream)
            .windowInsetsPadding(WindowInsets.safeDrawing)
            .padding(24.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .widthIn(max = 460.dp)
                .fillMaxSize()
                .alpha(alphaAnim.value),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            // Top subtle pill
            Surface(
                color = BioLightBlue,
                shape = RoundedCornerShape(50),
                modifier = Modifier.padding(top = 8.dp)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Filled.Eco,
                        contentDescription = null,
                        tint = BioLogoGreen,
                        modifier = Modifier.size(16.dp)
                    )
                    Text(
                        text = "IPA Kelas VII SMP",
                        style = MaterialTheme.typography.labelMedium,
                        color = BioLogoGreen
                    )
                }
            }

            // Center Brand + Nature Illustration
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.scale(scaleAnim.value)
            ) {
                BioScanLogoBadge(size = 88.dp)
                Spacer(modifier = Modifier.height(14.dp))
                Text(
                    text = "BIOSCAN",
                    style = MaterialTheme.typography.displayLarge,
                    color = BioLogoGreen,
                    fontWeight = FontWeight.ExtraBold
                )
                Text(
                    text = "Explore the Living World",
                    style = MaterialTheme.typography.titleMedium,
                    color = BioDarkGreen,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(22.dp))

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(250.dp)
                        .clip(RoundedCornerShape(28.dp))
                        .border(2.dp, BioLightGreen.copy(alpha = 0.4f), RoundedCornerShape(28.dp))
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.img_splash_nature),
                        contentDescription = "Ilustrasi alam, tumbuhan, dan hewan BIOSCAN",
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                Row(
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    NatureBadgeChip(Icons.Filled.Eco, "Tumbuhan")
                    NatureBadgeChip(Icons.Filled.Pets, "Hewan")
                    NatureBadgeChip(Icons.Filled.Spa, "Mikroorganisme")
                }
            }

            // Bottom loading indicator
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.padding(bottom = 12.dp)
            ) {
                LinearProgressIndicator(
                    modifier = Modifier
                        .widthIn(max = 200.dp)
                        .fillMaxWidth()
                        .height(6.dp)
                        .clip(CircleShape),
                    color = BioLightGreen,
                    trackColor = BioLightGreen.copy(alpha = 0.22f)
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Menyiapkan laboratorium belajar...",
                    style = MaterialTheme.typography.bodySmall,
                    color = BioMutedInk
                )
            }
        }
    }
}

@Composable
private fun NatureBadgeChip(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String
) {
    Surface(
        color = BioWhite,
        shape = RoundedCornerShape(50),
        tonalElevation = 1.dp
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = BioDarkGreen,
                modifier = Modifier.size(14.dp)
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = BioDarkGreen
            )
        }
    }
}
