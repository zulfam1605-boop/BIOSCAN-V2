package com.example.ui.screens

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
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
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Refresh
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
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.BioScanRepository
import com.example.model.KKM_PASSING_SCORE
import com.example.model.QuizResult
import com.example.model.UserProgressState
import com.example.ui.theme.BioDarkGreen
import com.example.ui.theme.BioLightGreen
import com.example.ui.theme.BioLogoGreen
import com.example.ui.theme.BioMutedInk
import com.example.ui.theme.BioRed
import com.example.ui.theme.BioSoftGreenSurface
import com.example.ui.theme.BioSoftRedSurface
import com.example.ui.theme.BioWhite

@Composable
fun QuizResultScreen(
    contentPadding: PaddingValues,
    materialId: Int,
    result: QuizResult,
    progressState: UserProgressState,
    onReviewMaterial: (Int) -> Unit,
    onRetryQuiz: (Int) -> Unit,
    onGoToNextMaterial: (Int) -> Unit,
    onViewProgress: () -> Unit
) {
    val material = remember(materialId) { BioScanRepository.getMaterialById(materialId) }
    val isPassed = result.isPassed
    val wrongCount = result.totalCount - result.correctCount
    val statusColor = if (isPassed) BioLightGreen else BioRed
    val titleColor = if (isPassed) BioLogoGreen else BioRed

    val animatedSweep = remember(result.score) { Animatable(0f) }
    LaunchedEffect(result.score) {
        animatedSweep.animateTo(
            targetValue = (result.score / 100f) * 360f,
            animationSpec = tween(durationMillis = 850, easing = FastOutSlowInEasing)
        )
    }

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
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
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
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = material.codeLabel,
                        style = MaterialTheme.typography.labelLarge,
                        color = BioDarkGreen
                    )
                    Text(
                        text = material.title,
                        style = MaterialTheme.typography.titleMedium,
                        color = BioLogoGreen,
                        textAlign = TextAlign.Center
                    )

                    Spacer(modifier = Modifier.height(22.dp))

                    // Big Score Circle
                    Box(
                        modifier = Modifier
                            .size(176.dp)
                            .testTag("quiz_result_score_circle"),
                        contentAlignment = Alignment.Center
                    ) {
                        Canvas(modifier = Modifier.fillMaxSize()) {
                            val stroke = 18.dp.toPx()
                            drawArc(
                                color = statusColor.copy(alpha = 0.16f),
                                startAngle = -90f,
                                sweepAngle = 360f,
                                useCenter = false,
                                style = Stroke(width = stroke, cap = StrokeCap.Round)
                            )
                            drawArc(
                                color = statusColor,
                                startAngle = -90f,
                                sweepAngle = animatedSweep.value,
                                useCenter = false,
                                style = Stroke(width = stroke, cap = StrokeCap.Round)
                            )
                        }
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                text = "${result.score}",
                                fontSize = 44.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = titleColor
                            )
                            Text(
                                text = "KKM $KKM_PASSING_SCORE",
                                style = MaterialTheme.typography.labelMedium,
                                color = BioMutedInk
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(18.dp))

                    Surface(
                        color = if (isPassed) BioSoftGreenSurface else BioSoftRedSurface,
                        shape = RoundedCornerShape(50)
                    ) {
                        Text(
                            text = if (isPassed) "SELAMAT, KAMU TUNTAS!" else "BELUM TUNTAS",
                            style = MaterialTheme.typography.titleMedium,
                            color = titleColor,
                            fontWeight = FontWeight.ExtraBold,
                            modifier = Modifier
                                .padding(horizontal = 20.dp, vertical = 8.dp)
                                .testTag("quiz_result_status_text")
                        )
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // Correct vs Wrong Count Row
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        CountStatChip(
                            icon = Icons.Filled.CheckCircle,
                            label = "Jawaban Benar",
                            count = result.correctCount,
                            tint = BioLogoGreen,
                            bg = BioSoftGreenSurface,
                            modifier = Modifier.weight(1f)
                        )
                        CountStatChip(
                            icon = Icons.Filled.Cancel,
                            label = "Jawaban Salah",
                            count = wrongCount,
                            tint = BioRed,
                            bg = BioSoftRedSurface,
                            modifier = Modifier.weight(1f)
                        )
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // Feedback Text
                    Surface(
                        color = if (isPassed) BioSoftGreenSurface else BioSoftRedSurface,
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                text = if (isPassed) {
                                    "Hebat! Pemahamanmu pada ${material.title} sudah melampaui KKM ($KKM_PASSING_SCORE). Progres belajar telah diperbarui."
                                } else {
                                    "Nilaimu masih di bawah KKM ($KKM_PASSING_SCORE). Jangan menyerah! Pelajari kembali pokok bahasan berikut sebelum mengulang soal:"
                                },
                                style = MaterialTheme.typography.bodyMedium,
                                color = if (isPassed) BioLogoGreen else BioRed,
                                fontWeight = FontWeight.SemiBold
                            )

                            if (!isPassed) {
                                Spacer(modifier = Modifier.height(8.dp))
                                material.topics.take(4).forEach { topic ->
                                    Text(
                                        text = "• $topic",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = BioMutedInk
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Overall Material Progress Card
            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = BioWhite),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "Progres Materi: ${progressState.passedMaterialsCount} dari 3 Tuntas",
                            style = MaterialTheme.typography.labelLarge,
                            color = BioLogoGreen
                        )
                        Text(
                            text = "${progressState.materialCompletionPercent}%",
                            style = MaterialTheme.typography.labelLarge,
                            color = BioLightGreen
                        )
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    LinearProgressIndicator(
                        progress = { progressState.materialCompletionPercent / 100f },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(8.dp)
                            .clip(CircleShape),
                        color = BioLightGreen,
                        trackColor = BioSoftGreenSurface
                    )
                }
            }

            // Action Buttons according to KKM rule
            if (isPassed) {
                if (materialId < 3) {
                    Button(
                        onClick = { onGoToNextMaterial(materialId + 1) },
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = BioLightGreen,
                            contentColor = BioWhite
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp)
                            .testTag("result_next_material_button")
                    ) {
                        Text("LANJUT KE MATERI ${materialId + 1}", fontWeight = FontWeight.ExtraBold)
                        Spacer(modifier = Modifier.width(6.dp))
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = null
                        )
                    }
                } else {
                    Button(
                        onClick = onViewProgress,
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = BioLogoGreen,
                            contentColor = BioWhite
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp)
                            .testTag("result_view_progress_button")
                    ) {
                        Text("LIHAT PROGRES BELAJAR", fontWeight = FontWeight.ExtraBold)
                    }
                }

                OutlinedButton(
                    onClick = { onRetryQuiz(materialId) },
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                ) {
                    Icon(Icons.Filled.Refresh, contentDescription = null, tint = BioDarkGreen)
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Kerjakan Ulang Soal", color = BioDarkGreen)
                }
            } else {
                Button(
                    onClick = { onReviewMaterial(materialId) },
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = BioLogoGreen,
                        contentColor = BioWhite
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                        .testTag("result_review_material_button")
                ) {
                    Icon(Icons.Filled.MenuBook, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("PELAJARI KEMBALI", fontWeight = FontWeight.ExtraBold)
                }

                Button(
                    onClick = { onRetryQuiz(materialId) },
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = BioLightGreen,
                        contentColor = BioWhite
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                        .testTag("result_retry_quiz_button")
                ) {
                    Icon(Icons.Filled.Refresh, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("ULANGI SOAL", fontWeight = FontWeight.ExtraBold)
                }
            }
        }
    }
}

@Composable
private fun CountStatChip(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    count: Int,
    tint: androidx.compose.ui.graphics.Color,
    bg: androidx.compose.ui.graphics.Color,
    modifier: Modifier = Modifier
) {
    Surface(
        color = bg,
        shape = RoundedCornerShape(16.dp),
        modifier = modifier
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Icon(icon, contentDescription = null, tint = tint, modifier = Modifier.size(24.dp))
            Column {
                Text(
                    text = "$count Soal",
                    style = MaterialTheme.typography.titleMedium,
                    color = tint,
                    fontWeight = FontWeight.ExtraBold
                )
                Text(
                    text = label,
                    style = MaterialTheme.typography.labelSmall,
                    color = BioMutedInk
                )
            }
        }
    }
}
