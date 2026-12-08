package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Biotech
import androidx.compose.material.icons.filled.BubbleChart
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Coronavirus
import androidx.compose.material.icons.filled.Eco
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LocalFlorist
import androidx.compose.material.icons.filled.Pets
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Spa
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.data.BioScanRepository
import com.example.model.KingdomType
import com.example.model.UserProgressState
import com.example.ui.MissionCheckFeedback
import com.example.ui.MissionSessionState
import com.example.ui.components.SpecimenIllustration
import com.example.ui.theme.BioBorderGreen
import com.example.ui.theme.BioBrightGreen
import com.example.ui.theme.BioCream
import com.example.ui.theme.BioDarkGreen
import com.example.ui.theme.BioLightBlue
import com.example.ui.theme.BioLightGreen
import com.example.ui.theme.BioLogoGreen
import com.example.ui.theme.BioMutedInk
import com.example.ui.theme.BioRed
import com.example.ui.theme.BioSoftGreenSurface
import com.example.ui.theme.BioSoftRedSurface
import com.example.ui.theme.BioWhite

private fun kingdomIcon(kingdom: KingdomType): ImageVector = when (kingdom) {
    KingdomType.PLANTAE -> Icons.Filled.LocalFlorist
    KingdomType.FUNGI -> Icons.Filled.Spa
    KingdomType.ANIMALIA -> Icons.Filled.Pets
    KingdomType.PROTISTA -> Icons.Filled.BubbleChart
    KingdomType.MONERA -> Icons.Filled.Coronavirus
}

// ==================== 1. MISSION HUB ("AYO BERMAIN!") ====================
@Composable
fun MissionHubScreen(
    contentPadding: PaddingValues,
    progressState: UserProgressState,
    onSelectMission: (String) -> Unit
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
            // Hero Header Card
            Card(
                shape = RoundedCornerShape(26.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            Brush.linearGradient(listOf(BioLogoGreen, BioDarkGreen, BioLightGreen))
                        )
                        .padding(22.dp)
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Biotech,
                                contentDescription = null,
                                tint = BioBrightGreen,
                                modifier = Modifier.size(28.dp)
                            )
                            Text(
                                text = "MISSION BIOSCAN",
                                style = MaterialTheme.typography.labelLarge,
                                color = BioLightBlue,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Text(
                            text = "AYO BERMAIN!",
                            style = MaterialTheme.typography.headlineLarge,
                            color = BioWhite,
                            fontWeight = FontWeight.ExtraBold
                        )
                        Text(
                            text = "Pilih salah satu kartu misi di bawah, amati spesimen di laboratorium BioScan, dan identifikasi kingdom-nya!",
                            style = MaterialTheme.typography.bodyMedium,
                            color = BioWhite.copy(alpha = 0.92f)
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        LinearProgressIndicator(
                            progress = { progressState.completedMissionCount / 5f },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(8.dp)
                                .clip(CircleShape),
                            color = BioBrightGreen,
                            trackColor = BioWhite.copy(alpha = 0.25f)
                        )
                        Text(
                            text = "${progressState.completedMissionCount} dari 5 Misi Selesai",
                            style = MaterialTheme.typography.labelSmall,
                            color = BioLightBlue
                        )
                    }
                }
            }

            // 5 Kingdom Mission Cards
            BioScanRepository.missions.forEach { mission ->
                val isDone = progressState.completedMissions.contains(mission.id)
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(22.dp))
                        .clickable { onSelectMission(mission.id) }
                        .testTag("mission_card_${mission.kingdom.name.lowercase()}"),
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(containerColor = BioWhite),
                    elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(18.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(58.dp)
                                .clip(RoundedCornerShape(18.dp))
                                .background(mission.kingdom.badgeColor.copy(alpha = 0.16f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = kingdomIcon(mission.kingdom),
                                contentDescription = mission.kingdom.displayName,
                                tint = mission.kingdom.badgeColor,
                                modifier = Modifier.size(30.dp)
                            )
                        }

                        Column(modifier = Modifier.weight(1f)) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Text(
                                    text = mission.kingdom.displayName,
                                    style = MaterialTheme.typography.titleMedium,
                                    color = BioLogoGreen,
                                    fontWeight = FontWeight.ExtraBold
                                )
                                if (isDone) {
                                    Surface(
                                        color = BioSoftGreenSurface,
                                        shape = RoundedCornerShape(50)
                                    ) {
                                        Row(
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                                        ) {
                                            Icon(
                                                Icons.Filled.CheckCircle,
                                                contentDescription = null,
                                                tint = BioLightGreen,
                                                modifier = Modifier.size(13.dp)
                                            )
                                            Text(
                                                text = "Selesai",
                                                style = MaterialTheme.typography.labelSmall,
                                                color = BioLogoGreen,
                                                fontWeight = FontWeight.Bold
                                            )
                                        }
                                    }
                                }
                            }
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = mission.kingdom.tagline,
                                style = MaterialTheme.typography.bodySmall,
                                color = BioMutedInk
                            )
                        }

                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = "Buka misi",
                            tint = BioLogoGreen
                        )
                    }
                }
            }
        }
    }
}

// ==================== 2. MISSION GUIDE ====================
@Composable
fun MissionGuideScreen(
    contentPadding: PaddingValues,
    missionId: String,
    onStartSpecimen: () -> Unit
) {
    val mission = remember(missionId) { BioScanRepository.getMissionById(missionId) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(contentPadding)
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        contentAlignment = Alignment.Center
    ) {
        Card(
            modifier = Modifier.widthIn(max = 520.dp),
            shape = RoundedCornerShape(28.dp),
            colors = CardDefaults.cardColors(containerColor = BioWhite),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(26.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(84.dp)
                        .clip(CircleShape)
                        .background(BioLightBlue),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Filled.Explore,
                        contentDescription = null,
                        tint = BioLogoGreen,
                        modifier = Modifier.size(44.dp)
                    )
                }

                Surface(
                    color = BioSoftGreenSurface,
                    shape = RoundedCornerShape(50)
                ) {
                    Text(
                        text = mission.kingdom.displayName,
                        style = MaterialTheme.typography.labelLarge,
                        color = BioLogoGreen,
                        fontWeight = FontWeight.ExtraBold,
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 5.dp)
                    )
                }

                Text(
                    text = "Petunjuk Permainan",
                    style = MaterialTheme.typography.headlineSmall,
                    color = BioLogoGreen,
                    fontWeight = FontWeight.ExtraBold
                )

                Surface(
                    color = BioCream,
                    shape = RoundedCornerShape(18.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(1.5.dp, BioBorderGreen, RoundedCornerShape(18.dp))
                ) {
                    Text(
                        text = "Amati dengan teliti ciri-ciri organisme yang ditampilkan. Lalu, identifikasi jenisnya dengan benar.",
                        style = MaterialTheme.typography.bodyLarge,
                        color = BioLogoGreen,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(18.dp)
                    )
                }

                Button(
                    onClick = onStartSpecimen,
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = BioLightGreen,
                        contentColor = BioWhite
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(54.dp)
                        .testTag("mission_start_button")
                ) {
                    Icon(Icons.Filled.PlayArrow, contentDescription = null)
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("MULAI", fontWeight = FontWeight.ExtraBold)
                }
            }
        }
    }
}

// ==================== 3. MISSION SPECIMEN ====================
@Composable
fun MissionSpecimenScreen(
    contentPadding: PaddingValues,
    missionId: String,
    onContinueToIdentify: () -> Unit
) {
    val mission = remember(missionId) { BioScanRepository.getMissionById(missionId) }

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
            Card(
                shape = RoundedCornerShape(26.dp),
                colors = CardDefaults.cardColors(containerColor = BioWhite),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            color = BioLightBlue,
                            shape = RoundedCornerShape(50)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Icon(
                                    Icons.Filled.Search,
                                    contentDescription = null,
                                    tint = BioLogoGreen,
                                    modifier = Modifier.size(16.dp)
                                )
                                Text(
                                    text = "PEMINDAIAN SPESIMEN",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = BioLogoGreen,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }

                        Text(
                            text = mission.scientificName,
                            style = MaterialTheme.typography.labelMedium,
                            color = BioDarkGreen
                        )
                    }

                    SpecimenIllustration(
                        kingdom = mission.kingdom,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(220.dp)
                    )

                    Text(
                        text = mission.specimenName,
                        style = MaterialTheme.typography.headlineMedium,
                        color = BioLogoGreen,
                        fontWeight = FontWeight.ExtraBold
                    )

                    Surface(
                        color = BioCream,
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = mission.observationHint,
                            style = MaterialTheme.typography.bodyMedium,
                            color = BioDarkGreen,
                            fontWeight = FontWeight.SemiBold,
                            modifier = Modifier.padding(12.dp)
                        )
                    }

                    Text(
                        text = "Deskripsi Karakteristik",
                        style = MaterialTheme.typography.titleMedium,
                        color = BioLogoGreen
                    )
                    Text(
                        text = mission.description,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    Text(
                        text = "Ciri-Ciri Organisme yang Teramati",
                        style = MaterialTheme.typography.titleMedium,
                        color = BioLogoGreen
                    )
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        mission.characteristics.forEach { trait ->
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                                verticalAlignment = Alignment.Top
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Eco,
                                    contentDescription = null,
                                    tint = BioLightGreen,
                                    modifier = Modifier
                                        .padding(top = 2.dp)
                                        .size(18.dp)
                                )
                                Text(
                                    text = trait,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = BioMutedInk
                                )
                            }
                        }
                    }
                }
            }

            Button(
                onClick = onContinueToIdentify,
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = BioLightGreen,
                    contentColor = BioWhite
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp)
                    .testTag("mission_continue_identify_button")
            ) {
                Text("LANJUT IDENTIFIKASI", fontWeight = FontWeight.ExtraBold)
                Spacer(modifier = Modifier.width(8.dp))
                Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null)
            }
        }
    }
}

// ==================== 4. MISSION IDENTIFY ====================
@Composable
fun MissionIdentifyScreen(
    contentPadding: PaddingValues,
    missionSession: MissionSessionState,
    onSelectKingdom: (KingdomType) -> Unit,
    onCheckAnswer: () -> Unit,
    onRetry: () -> Unit,
    onContinueToResult: () -> Unit
) {
    val mission = remember(missionSession.missionId) {
        BioScanRepository.getMissionById(missionSession.missionId)
    }
    val orderedKingdoms = listOf(
        KingdomType.MONERA,
        KingdomType.PROTISTA,
        KingdomType.FUNGI,
        KingdomType.PLANTAE,
        KingdomType.ANIMALIA
    )
    val feedback = missionSession.feedback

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
            Card(
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = BioWhite),
                elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        SpecimenIllustration(
                            kingdom = mission.kingdom,
                            modifier = Modifier.size(64.dp)
                        )
                        Column {
                            Text(
                                text = "Spesimen: ${mission.specimenName}",
                                style = MaterialTheme.typography.labelLarge,
                                color = BioDarkGreen
                            )
                            Text(
                                text = "Menurut pengamatanmu, organisme tersebut termasuk kelompok apa?",
                                style = MaterialTheme.typography.titleMedium,
                                color = BioLogoGreen,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }

                    orderedKingdoms.forEach { kingdom ->
                        val isSelected = missionSession.selectedKingdom == kingdom
                        val isCorrectLocked = feedback is MissionCheckFeedback.Correct
                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = if (isSelected) BioSoftGreenSurface else BioWhite,
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(16.dp))
                                .border(
                                    width = if (isSelected) 2.dp else 1.dp,
                                    color = if (isSelected) BioLogoGreen else BioBorderGreen,
                                    shape = RoundedCornerShape(16.dp)
                                )
                                .clickable(enabled = !isCorrectLocked) {
                                    onSelectKingdom(kingdom)
                                }
                                .testTag("identify_choice_${kingdom.name.lowercase()}")
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(38.dp)
                                        .clip(CircleShape)
                                        .background(
                                            if (isSelected) BioLogoGreen else BioSoftGreenSurface
                                        ),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = kingdomIcon(kingdom),
                                        contentDescription = null,
                                        tint = if (isSelected) BioWhite else BioLogoGreen,
                                        modifier = Modifier.size(20.dp)
                                    )
                                }

                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = kingdom.shortName,
                                        style = MaterialTheme.typography.titleSmall,
                                        color = BioLogoGreen,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(
                                        text = kingdom.tagline,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = BioMutedInk
                                    )
                                }

                                if (isSelected) {
                                    Icon(
                                        imageVector = Icons.Filled.Check,
                                        contentDescription = "Dipilih",
                                        tint = BioLogoGreen
                                    )
                                }
                            }
                        }
                    }
                }
            }

            if (feedback is MissionCheckFeedback.None) {
                Button(
                    onClick = onCheckAnswer,
                    enabled = missionSession.selectedKingdom != null,
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = BioLightGreen,
                        contentColor = BioWhite
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(54.dp)
                        .testTag("mission_check_answer_button")
                ) {
                    Text("PERIKSA JAWABAN", fontWeight = FontWeight.ExtraBold)
                }
            }

            // Correct Feedback Card (Green + Check Icon + Explanation + LANJUT)
            AnimatedVisibility(visible = feedback is MissionCheckFeedback.Correct) {
                if (feedback is MissionCheckFeedback.Correct) {
                    Card(
                        shape = RoundedCornerShape(22.dp),
                        colors = CardDefaults.cardColors(containerColor = BioSoftGreenSurface),
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(2.dp, BioLightGreen, RoundedCornerShape(22.dp))
                            .testTag("mission_feedback_correct")
                    ) {
                        Column(
                            modifier = Modifier.padding(18.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.CheckCircle,
                                    contentDescription = "Jawaban Benar",
                                    tint = BioLogoGreen,
                                    modifier = Modifier.size(30.dp)
                                )
                                Text(
                                    text = "Jawaban Benar!",
                                    style = MaterialTheme.typography.titleLarge,
                                    color = BioLogoGreen,
                                    fontWeight = FontWeight.ExtraBold
                                )
                            }
                            Text(
                                text = feedback.explanation,
                                style = MaterialTheme.typography.bodyMedium,
                                color = BioLogoGreen
                            )
                            Button(
                                onClick = onContinueToResult,
                                shape = RoundedCornerShape(16.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = BioLogoGreen,
                                    contentColor = BioWhite
                                ),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(50.dp)
                                    .testTag("mission_correct_continue_button")
                            ) {
                                Text("LANJUT", fontWeight = FontWeight.ExtraBold)
                                Spacer(modifier = Modifier.width(6.dp))
                                Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null)
                            }
                        }
                    }
                }
            }

            // Wrong Feedback Card (Red + Characteristic Hint + COBA LAGI, does NOT reveal answer)
            AnimatedVisibility(visible = feedback is MissionCheckFeedback.Wrong) {
                if (feedback is MissionCheckFeedback.Wrong) {
                    Card(
                        shape = RoundedCornerShape(22.dp),
                        colors = CardDefaults.cardColors(containerColor = BioSoftRedSurface),
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(2.dp, BioRed, RoundedCornerShape(22.dp))
                            .testTag("mission_feedback_wrong")
                    ) {
                        Column(
                            modifier = Modifier.padding(18.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.ErrorOutline,
                                    contentDescription = "Belum Tepat",
                                    tint = BioRed,
                                    modifier = Modifier.size(28.dp)
                                )
                                Text(
                                    text = "Belum Tepat, Ayo Amati Lagi!",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = BioRed,
                                    fontWeight = FontWeight.ExtraBold
                                )
                            }
                            Text(
                                text = "Petunjuk: ${feedback.hint}",
                                style = MaterialTheme.typography.bodyMedium,
                                color = BioMutedInk
                            )
                            Button(
                                onClick = onRetry,
                                shape = RoundedCornerShape(16.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = BioRed,
                                    contentColor = BioWhite
                                ),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(50.dp)
                                    .testTag("mission_retry_button")
                            ) {
                                Icon(Icons.Filled.Refresh, contentDescription = null)
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("COBA LAGI", fontWeight = FontWeight.ExtraBold)
                            }
                        }
                    }
                }
            }
        }
    }
}

// ==================== 5. MISSION RESULT ====================
@Composable
fun MissionResultScreen(
    contentPadding: PaddingValues,
    missionId: String,
    onChooseAnotherMission: () -> Unit,
    onBackToHome: () -> Unit
) {
    val mission = remember(missionId) { BioScanRepository.getMissionById(missionId) }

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
            Card(
                shape = RoundedCornerShape(26.dp),
                colors = CardDefaults.cardColors(containerColor = BioWhite),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(22.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Surface(
                        color = BioSoftGreenSurface,
                        shape = RoundedCornerShape(50)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(
                                Icons.Filled.Verified,
                                contentDescription = null,
                                tint = BioLogoGreen,
                                modifier = Modifier.size(18.dp)
                            )
                            Text(
                                text = "MISI SELESAI • TUNTAS",
                                style = MaterialTheme.typography.labelLarge,
                                color = BioLogoGreen,
                                fontWeight = FontWeight.ExtraBold
                            )
                        }
                    }

                    Text(
                        text = mission.kingdom.displayName,
                        style = MaterialTheme.typography.headlineMedium,
                        color = BioLogoGreen,
                        fontWeight = FontWeight.ExtraBold,
                        textAlign = TextAlign.Center
                    )

                    SpecimenIllustration(
                        kingdom = mission.kingdom,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(200.dp)
                    )

                    Text(
                        text = "${mission.specimenName} (${mission.scientificName})",
                        style = MaterialTheme.typography.titleLarge,
                        color = BioDarkGreen,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center
                    )

                    Surface(
                        color = BioLightBlue.copy(alpha = 0.7f),
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = "Hasil Identifikasi: Teridentifikasi Benar (${mission.kingdom.shortName})",
                                style = MaterialTheme.typography.labelLarge,
                                color = BioLogoGreen,
                                fontWeight = FontWeight.ExtraBold
                            )
                            Text(
                                text = mission.successExplanation,
                                style = MaterialTheme.typography.bodyMedium,
                                color = BioLogoGreen
                            )
                        }
                    }
                }
            }

            Button(
                onClick = onChooseAnotherMission,
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = BioLightGreen,
                    contentColor = BioWhite
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
                    .testTag("mission_choose_another_button")
            ) {
                Icon(Icons.Filled.Biotech, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text("PILIH MISI LAIN", fontWeight = FontWeight.ExtraBold)
            }

            OutlinedButton(
                onClick = onBackToHome,
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
                    .testTag("mission_back_home_button")
            ) {
                Icon(Icons.Filled.Home, contentDescription = null, tint = BioDarkGreen)
                Spacer(modifier = Modifier.width(8.dp))
                Text("KEMBALI KE BERANDA", color = BioDarkGreen, fontWeight = FontWeight.Bold)
            }
        }
    }
}
