package com.example.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.MenuBook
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
import com.example.model.KKM_PASSING_SCORE
import com.example.model.UserProgressState
import com.example.ui.theme.BioDarkGreen
import com.example.ui.theme.BioGray
import com.example.ui.theme.BioLightBlue
import com.example.ui.theme.BioLightGreen
import com.example.ui.theme.BioLogoGreen
import com.example.ui.theme.BioMutedInk
import com.example.ui.theme.BioRed
import com.example.ui.theme.BioSoftGraySurface
import com.example.ui.theme.BioSoftGreenSurface
import com.example.ui.theme.BioSoftRedSurface
import com.example.ui.theme.BioWhite

@Composable
fun MaterialsListScreen(
    contentPadding: PaddingValues,
    progressState: UserProgressState,
    onSelectMaterial: (Int) -> Unit,
    onLockedClick: (Int) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(contentPadding)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 18.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column(
            modifier = Modifier.widthIn(max = 600.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Hero Banner
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(148.dp)
                    .clip(RoundedCornerShape(24.dp))
            ) {
                Image(
                    painter = painterResource(id = R.drawable.img_kingdom_banner),
                    contentDescription = "Banner Materi Keanekaragaman Makhluk Hidup",
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(BioLogoGreen.copy(alpha = 0.52f))
                        .padding(18.dp),
                    contentAlignment = Alignment.BottomStart
                ) {
                    Column {
                        Text(
                            text = "MODUL PEMBELAJARAN IPA VII",
                            style = MaterialTheme.typography.labelMedium,
                            color = BioLightBlue,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "Karakteristik & Klasifikasi Makhluk Hidup",
                            style = MaterialTheme.typography.headlineSmall,
                            color = BioWhite,
                            fontWeight = FontWeight.ExtraBold
                        )
                    }
                }
            }

            // Progress Bar Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = BioWhite),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Penyelesaian Materi (${progressState.passedMaterialsCount} dari 3)",
                            style = MaterialTheme.typography.titleSmall,
                            color = BioLogoGreen
                        )
                        Text(
                            text = "${progressState.materialCompletionPercent}%",
                            style = MaterialTheme.typography.titleMedium,
                            color = BioLightGreen,
                            fontWeight = FontWeight.ExtraBold
                        )
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    LinearProgressIndicator(
                        progress = { progressState.materialCompletionPercent / 100f },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(10.dp)
                            .clip(CircleShape),
                        color = BioLightGreen,
                        trackColor = BioSoftGreenSurface
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "Selesaikan latihan soal tiap materi dengan nilai minimal $KKM_PASSING_SCORE (KKM) untuk membuka materi berikutnya.",
                        style = MaterialTheme.typography.bodySmall,
                        color = BioMutedInk
                    )
                }
            }

            // 3 Material Cards
            BioScanRepository.materials.forEach { material ->
                val isUnlocked = progressState.isMaterialUnlocked(material.id)
                val result = progressState.quizResults[material.id]
                val isPassed = result?.isPassed == true
                val isFailedAttempt = result != null && !result.isPassed

                val cardBg = when {
                    !isUnlocked -> BioSoftGraySurface
                    else -> BioWhite
                }

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(22.dp))
                        .clickable {
                            if (isUnlocked) onSelectMaterial(material.id) else onLockedClick(material.id)
                        }
                        .testTag("material_card_${material.id}"),
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(containerColor = cardBg),
                    elevation = CardDefaults.cardElevation(defaultElevation = if (isUnlocked) 3.dp else 0.dp)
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
                                .size(56.dp)
                                .clip(RoundedCornerShape(16.dp))
                                .background(
                                    when {
                                        !isUnlocked -> BioGray.copy(alpha = 0.2f)
                                        isPassed -> BioLightGreen.copy(alpha = 0.22f)
                                        isFailedAttempt -> BioSoftRedSurface
                                        else -> BioSoftGreenSurface
                                    }
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = when {
                                    !isUnlocked -> Icons.Filled.Lock
                                    isPassed -> Icons.Filled.CheckCircle
                                    isFailedAttempt -> Icons.Filled.WarningAmber
                                    else -> Icons.Filled.MenuBook
                                },
                                contentDescription = material.title,
                                tint = when {
                                    !isUnlocked -> BioGray
                                    isPassed -> BioLogoGreen
                                    isFailedAttempt -> BioRed
                                    else -> BioDarkGreen
                                },
                                modifier = Modifier.size(28.dp)
                            )
                        }

                        Column(modifier = Modifier.weight(1f)) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Text(
                                    text = material.codeLabel,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = if (isUnlocked) BioDarkGreen else BioGray,
                                    fontWeight = FontWeight.Bold
                                )

                                when {
                                    !isUnlocked -> StatusPill("Terkunci", BioGray, BioGray.copy(alpha = 0.16f))
                                    isPassed -> StatusPill("Tuntas • ${result!!.score}", BioLogoGreen, BioLightGreen.copy(alpha = 0.24f))
                                    isFailedAttempt -> StatusPill("Belum Tuntas • ${result!!.score}", BioRed, BioSoftRedSurface)
                                    else -> StatusPill("Siap Dipelajari", BioDarkGreen, BioLightBlue)
                                }
                            }

                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = material.title,
                                style = MaterialTheme.typography.titleMedium,
                                color = if (isUnlocked) BioLogoGreen else BioGray,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = if (isUnlocked) material.subtitle else "Capai nilai ≥ $KKM_PASSING_SCORE di Materi ${material.id - 1} untuk membuka",
                                style = MaterialTheme.typography.bodySmall,
                                color = if (isUnlocked) BioMutedInk else BioGray
                            )
                        }

                        if (isUnlocked) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                contentDescription = "Buka Materi ${material.id}",
                                tint = BioLogoGreen
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun StatusPill(
    text: String,
    textColor: androidx.compose.ui.graphics.Color,
    bgColor: androidx.compose.ui.graphics.Color
) {
    Surface(color = bgColor, shape = RoundedCornerShape(50)) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelSmall,
            color = textColor,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
        )
    }
}
