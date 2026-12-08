package com.example.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Pending
import androidx.compose.material.icons.filled.WarningAmber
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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.BioScanRepository
import com.example.model.UserProgressState
import com.example.ui.theme.BioDarkGreen
import com.example.ui.theme.BioGray
import com.example.ui.theme.BioLightGreen
import com.example.ui.theme.BioLogoGreen
import com.example.ui.theme.BioMutedInk
import com.example.ui.theme.BioRed
import com.example.ui.theme.BioSoftGraySurface
import com.example.ui.theme.BioSoftGreenSurface
import com.example.ui.theme.BioSoftRedSurface
import com.example.ui.theme.BioWhite

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ProgressScreen(
    contentPadding: PaddingValues,
    progressState: UserProgressState,
    onOpenMaterial: (Int) -> Unit,
    onOpenMission: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(contentPadding)
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column(
            modifier = Modifier.widthIn(max = 600.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Student Profile & Overall Completion Card
            Card(
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = BioWhite),
                elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.img_student_avatar),
                            contentDescription = "Avatar Siswa",
                            modifier = Modifier
                                .size(64.dp)
                                .clip(CircleShape)
                                .border(2.5.dp, BioLightGreen, CircleShape),
                            contentScale = ContentScale.Crop
                        )
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = progressState.username.ifBlank { "Siswa BIOSCAN" },
                                style = MaterialTheme.typography.headlineSmall,
                                color = BioLogoGreen,
                                fontWeight = FontWeight.ExtraBold
                            )
                            Text(
                                text = "Progres Pembelajaran Keseluruhan",
                                style = MaterialTheme.typography.bodySmall,
                                color = BioMutedInk
                            )
                        }
                        Text(
                            text = "${progressState.overallCompletionPercent}%",
                            style = MaterialTheme.typography.headlineMedium,
                            color = BioLogoGreen,
                            fontWeight = FontWeight.ExtraBold,
                            modifier = Modifier.testTag("progress_overall_percent")
                        )
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    LinearProgressIndicator(
                        progress = { progressState.overallCompletionPercent / 100f },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(12.dp)
                            .clip(CircleShape),
                        color = BioLightGreen,
                        trackColor = BioSoftGreenSurface
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    // Passed vs Unpassed counts
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        SummaryStatCard(
                            title = "Materi Tuntas",
                            value = "${progressState.passedMaterialsCount} dari 3",
                            textColor = BioLogoGreen,
                            bgColor = BioSoftGreenSurface,
                            modifier = Modifier.weight(1f)
                        )
                        SummaryStatCard(
                            title = "Belum Tuntas",
                            value = "${progressState.unpassedMaterialsCount} dari 3",
                            textColor = if (progressState.unpassedMaterialsCount > 0) BioRed else BioLogoGreen,
                            bgColor = if (progressState.unpassedMaterialsCount > 0) BioSoftRedSurface else BioSoftGreenSurface,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }

            // Scores per Material
            Text(
                text = "Nilai Setiap Materi (KKM 75)",
                style = MaterialTheme.typography.titleLarge,
                color = BioLogoGreen
            )

            BioScanRepository.materials.forEach { material ->
                val unlocked = progressState.isMaterialUnlocked(material.id)
                val result = progressState.quizResults[material.id]
                val isPassed = result?.isPassed == true
                val isFailed = result != null && !result.isPassed

                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = if (unlocked) BioWhite else BioSoftGraySurface
                    ),
                    elevation = CardDefaults.cardElevation(defaultElevation = if (unlocked) 2.dp else 0.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(20.dp))
                        .clickable(enabled = unlocked) { onOpenMaterial(material.id) }
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Icon(
                            imageVector = when {
                                !unlocked -> Icons.Filled.Lock
                                isPassed -> Icons.Filled.CheckCircle
                                isFailed -> Icons.Filled.WarningAmber
                                else -> Icons.Filled.Pending
                            },
                            contentDescription = null,
                            tint = when {
                                !unlocked -> BioGray
                                isPassed -> BioLightGreen
                                isFailed -> BioRed
                                else -> BioDarkGreen
                            },
                            modifier = Modifier.size(28.dp)
                        )

                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Materi ${material.id}: ${material.title}",
                                style = MaterialTheme.typography.titleSmall,
                                color = if (unlocked) BioLogoGreen else BioGray,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = when {
                                    !unlocked -> "Terkunci (selesaikan materi sebelumnya)"
                                    isPassed -> "Tuntas • Benar ${result!!.correctCount}/${result.totalCount}"
                                    isFailed -> "Belum Tuntas • Benar ${result!!.correctCount}/${result.totalCount}"
                                    else -> "Belum dikerjakan"
                                },
                                style = MaterialTheme.typography.bodySmall,
                                color = when {
                                    !unlocked -> BioGray
                                    isFailed -> BioRed
                                    else -> BioMutedInk
                                }
                            )
                        }

                        Surface(
                            color = when {
                                !unlocked -> BioGray.copy(alpha = 0.2f)
                                isPassed -> BioSoftGreenSurface
                                isFailed -> BioSoftRedSurface
                                else -> BioSoftGreenSurface
                            },
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text(
                                text = result?.score?.toString() ?: "-",
                                style = MaterialTheme.typography.titleMedium,
                                color = when {
                                    !unlocked -> BioGray
                                    isPassed -> BioLogoGreen
                                    isFailed -> BioRed
                                    else -> BioDarkGreen
                                },
                                fontWeight = FontWeight.ExtraBold,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                            )
                        }
                    }
                }
            }

            // Mission BioScan Progress
            Card(
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = BioWhite),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(22.dp))
                    .clickable(onClick = onOpenMission)
            ) {
                Column(
                    modifier = Modifier.padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Progres Mission BioScan",
                            style = MaterialTheme.typography.titleMedium,
                            color = BioLogoGreen,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "${progressState.completedMissionCount} / 5 Misi",
                            style = MaterialTheme.typography.titleSmall,
                            color = BioLightGreen,
                            fontWeight = FontWeight.ExtraBold
                        )
                    }

                    LinearProgressIndicator(
                        progress = { progressState.completedMissionCount / 5f },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(8.dp)
                            .clip(CircleShape),
                        color = BioLightGreen,
                        trackColor = BioSoftGreenSurface
                    )

                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        BioScanRepository.missions.forEach { mission ->
                            val completed = progressState.completedMissions.contains(mission.id)
                            Surface(
                                color = if (completed) BioSoftGreenSurface else BioSoftGraySurface,
                                shape = RoundedCornerShape(50)
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(5.dp)
                                ) {
                                    Icon(
                                        imageVector = if (completed) Icons.Filled.CheckCircle else Icons.Filled.Pending,
                                        contentDescription = null,
                                        tint = if (completed) BioLightGreen else BioGray,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Text(
                                        text = mission.kingdom.shortName,
                                        style = MaterialTheme.typography.labelMedium,
                                        color = if (completed) BioLogoGreen else BioGray,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun SummaryStatCard(
    title: String,
    value: String,
    textColor: androidx.compose.ui.graphics.Color,
    bgColor: androidx.compose.ui.graphics.Color,
    modifier: Modifier = Modifier
) {
    Surface(
        color = bgColor,
        shape = RoundedCornerShape(16.dp),
        modifier = modifier
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Text(
                text = title,
                style = MaterialTheme.typography.labelMedium,
                color = BioMutedInk
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = value,
                style = MaterialTheme.typography.titleLarge,
                color = textColor,
                fontWeight = FontWeight.ExtraBold
            )
        }
    }
}
