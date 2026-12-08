package com.example.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.Biotech
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.model.UserProgressState
import com.example.ui.theme.BioBrightGreen
import com.example.ui.theme.BioDarkGreen
import com.example.ui.theme.BioLightBlue
import com.example.ui.theme.BioLightGreen
import com.example.ui.theme.BioLogoGreen
import com.example.ui.theme.BioMutedInk
import com.example.ui.theme.BioSoftGreenSurface
import com.example.ui.theme.BioWhite

@Composable
fun HomeScreen(
    contentPadding: PaddingValues,
    progressState: UserProgressState,
    onOpenMateri: () -> Unit,
    onOpenMission: () -> Unit,
    onOpenProgress: () -> Unit
) {
    val displayUser = progressState.username.ifBlank { "Siswa" }.uppercase()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(contentPadding)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column(
            modifier = Modifier.widthIn(max = 600.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            // Greeting & Student Avatar Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(26.dp),
                colors = CardDefaults.cardColors(containerColor = BioWhite),
                elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            Brush.horizontalGradient(
                                listOf(BioWhite, BioLightBlue.copy(alpha = 0.55f))
                            )
                        )
                        .padding(20.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.img_student_avatar),
                        contentDescription = "Avatar siswa BIOSCAN",
                        modifier = Modifier
                            .size(82.dp)
                            .clip(CircleShape)
                            .border(3.dp, BioLightGreen, CircleShape),
                        contentScale = ContentScale.Crop
                    )

                    Column(modifier = Modifier.weight(1f)) {
                        Surface(
                            color = BioSoftGreenSurface,
                            shape = RoundedCornerShape(50)
                        ) {
                            Text(
                                text = "Penjelajah IPA VII",
                                style = MaterialTheme.typography.labelSmall,
                                color = BioLogoGreen,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "HALO, $displayUser",
                            style = MaterialTheme.typography.headlineMedium,
                            color = BioLogoGreen,
                            fontWeight = FontWeight.ExtraBold
                        )
                        Text(
                            text = "Siap belajar hari ini?",
                            style = MaterialTheme.typography.bodyLarge,
                            color = BioMutedInk
                        )
                    }
                }
            }

            // Section Title
            Text(
                text = "Menu Belajar Utama",
                style = MaterialTheme.typography.titleLarge,
                color = BioLogoGreen,
                fontWeight = FontWeight.Bold
            )

            // Main Card A: MATERI
            HomeFeatureCard(
                code = "A",
                title = "MATERI",
                subtitle = "Pelajari 3 topik utama karakteristik & klasifikasi makhluk hidup lengkap dengan video dan kuis.",
                badgeText = "Materi ${progressState.passedMaterialsCount} dari 3 Tuntas",
                icon = Icons.Filled.MenuBook,
                accentColor = BioLightGreen,
                bgGradient = listOf(BioLogoGreen, BioDarkGreen),
                testTag = "home_card_materi",
                onClick = onOpenMateri
            )

            // Main Card B: BIOSCAN
            HomeFeatureCard(
                code = "B",
                title = "BIOSCAN",
                subtitle = "Ayo bermain Mission BioScan! Amati spesimen organisme dan identifikasi kingdom-nya.",
                badgeText = "${progressState.completedMissionCount} dari 5 Misi Selesai",
                icon = Icons.Filled.Biotech,
                accentColor = BioBrightGreen,
                bgGradient = listOf(BioDarkGreen, BioLightGreen),
                testTag = "home_card_bioscan",
                onClick = onOpenMission
            )

            // Quick Progress Summary Card
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(22.dp))
                    .clickable(onClick = onOpenProgress)
                    .testTag("home_card_progress"),
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = BioWhite),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(42.dp)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(BioSoftGreenSurface),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.BarChart,
                                    contentDescription = null,
                                    tint = BioLogoGreen
                                )
                            }
                            Column {
                                Text(
                                    text = "Progres Belajar Kamu",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = BioLogoGreen
                                )
                                Text(
                                    text = "Lihat rincian nilai & ketuntasan",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = BioMutedInk
                                )
                            }
                        }

                        Text(
                            text = "${progressState.overallCompletionPercent}%",
                            style = MaterialTheme.typography.headlineSmall,
                            color = BioLogoGreen,
                            fontWeight = FontWeight.ExtraBold
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    LinearProgressIndicator(
                        progress = { progressState.overallCompletionPercent / 100f },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(10.dp)
                            .clip(CircleShape),
                        color = BioLightGreen,
                        trackColor = BioSoftGreenSurface
                    )
                }
            }
        }
    }
}

@Composable
private fun HomeFeatureCard(
    code: String,
    title: String,
    subtitle: String,
    badgeText: String,
    icon: ImageVector,
    accentColor: Color,
    bgGradient: List<Color>,
    testTag: String,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(26.dp))
            .clickable(onClick = onClick)
            .testTag(testTag),
        shape = RoundedCornerShape(26.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 5.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Brush.linearGradient(bgGradient))
                .padding(22.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(72.dp)
                        .clip(RoundedCornerShape(20.dp))
                        .background(BioWhite.copy(alpha = 0.18f))
                        .border(1.5.dp, accentColor.copy(alpha = 0.7f), RoundedCornerShape(20.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = title,
                        tint = BioWhite,
                        modifier = Modifier.size(38.dp)
                    )
                }

                Column(modifier = Modifier.weight(1f)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Surface(
                            color = accentColor,
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Text(
                                text = code,
                                style = MaterialTheme.typography.labelMedium,
                                color = BioLogoGreen,
                                fontWeight = FontWeight.ExtraBold,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                            )
                        }
                        Text(
                            text = title,
                            style = MaterialTheme.typography.headlineSmall,
                            color = BioWhite,
                            fontWeight = FontWeight.ExtraBold
                        )
                    }

                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = subtitle,
                        style = MaterialTheme.typography.bodyMedium,
                        color = BioWhite.copy(alpha = 0.92f)
                    )
                    Spacer(modifier = Modifier.height(10.dp))

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Surface(
                            color = BioWhite.copy(alpha = 0.2f),
                            shape = RoundedCornerShape(50)
                        ) {
                            Text(
                                text = badgeText,
                                style = MaterialTheme.typography.labelSmall,
                                color = BioLightBlue,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }

                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = "Buka $title",
                            tint = BioWhite
                        )
                    }
                }
            }
        }
    }
}
