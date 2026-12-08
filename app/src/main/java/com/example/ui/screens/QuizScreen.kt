package com.example.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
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
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.HelpOutline
import androidx.compose.material3.AlertDialog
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
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.BioScanRepository
import com.example.ui.QuizSessionState
import com.example.ui.theme.BioBorderGreen
import com.example.ui.theme.BioDarkGreen
import com.example.ui.theme.BioLightGreen
import com.example.ui.theme.BioLogoGreen
import com.example.ui.theme.BioMutedInk
import com.example.ui.theme.BioSoftGreenSurface
import com.example.ui.theme.BioWhite

@Composable
fun QuizScreen(
    contentPadding: PaddingValues,
    quizSession: QuizSessionState,
    onSelectOption: (Int, Int) -> Unit,
    onPrevious: () -> Unit,
    onNext: () -> Unit,
    onRequestSubmit: (Boolean) -> Unit,
    onConfirmSubmit: () -> Unit
) {
    val material = remember(quizSession.materialId) {
        BioScanRepository.getMaterialById(quizSession.materialId)
    }
    val questions = material.quiz
    val qIndex = quizSession.currentQuestionIndex.coerceIn(0, questions.lastIndex)
    val currentQuestion = questions[qIndex]
    val selectedOption = quizSession.selectedAnswers[qIndex]
    val answeredCount = quizSession.selectedAnswers.size
    val isLastQuestion = qIndex == questions.lastIndex

    if (quizSession.showSubmitConfirmDialog) {
        val unanswered = questions.size - answeredCount
        AlertDialog(
            onDismissRequest = { onRequestSubmit(false) },
            icon = {
                Icon(
                    imageVector = Icons.Filled.HelpOutline,
                    contentDescription = null,
                    tint = BioLogoGreen
                )
            },
            title = {
                Text(
                    text = "Kumpulkan Jawaban?",
                    style = MaterialTheme.typography.titleLarge,
                    color = BioLogoGreen
                )
            },
            text = {
                val extraMsg = if (unanswered > 0) {
                    "Masih ada $unanswered soal yang belum dijawab. "
                } else {
                    "Semua 5 soal sudah terjawab. "
                }
                Text(
                    text = "${extraMsg}Apakah kamu yakin ingin mengumpulkan jawaban dan melihat nilaimu?",
                    style = MaterialTheme.typography.bodyMedium
                )
            },
            confirmButton = {
                Button(
                    onClick = onConfirmSubmit,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = BioLightGreen,
                        contentColor = BioWhite
                    ),
                    modifier = Modifier.testTag("quiz_confirm_submit_button")
                ) {
                    Text("Ya, Kumpulkan", fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(
                    onClick = { onRequestSubmit(false) },
                    modifier = Modifier.testTag("quiz_cancel_submit_button")
                ) {
                    Text("Periksa Lagi", color = BioDarkGreen)
                }
            }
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
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Question Number Indicator & Progress
            Card(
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
                            text = "Soal ${qIndex + 1} dari ${questions.size}",
                            style = MaterialTheme.typography.titleMedium,
                            color = BioLogoGreen,
                            fontWeight = FontWeight.Bold
                        )
                        Surface(
                            color = BioSoftGreenSurface,
                            shape = RoundedCornerShape(50)
                        ) {
                            Text(
                                text = "Terjawab $answeredCount/${questions.size}",
                                style = MaterialTheme.typography.labelSmall,
                                color = BioDarkGreen,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    LinearProgressIndicator(
                        progress = { (qIndex + 1).toFloat() / questions.size.toFloat() },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(8.dp)
                            .clip(CircleShape),
                        color = BioLightGreen,
                        trackColor = BioSoftGreenSurface
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    // Number step pills
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        questions.indices.forEach { idx ->
                            val isCurrent = idx == qIndex
                            val isAnswered = quizSession.selectedAnswers.containsKey(idx)
                            Box(
                                modifier = Modifier
                                    .size(34.dp)
                                    .clip(CircleShape)
                                    .background(
                                        when {
                                            isCurrent -> BioLogoGreen
                                            isAnswered -> BioLightGreen
                                            else -> BioSoftGreenSurface
                                        }
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "${idx + 1}",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = if (isCurrent || isAnswered) BioWhite else BioDarkGreen,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
            }

            // Question Card (1 question per page, no correct answer shown during quiz)
            AnimatedContent(
                targetState = qIndex,
                transitionSpec = { fadeIn() togetherWith fadeOut() },
                label = "quiz_question_transition"
            ) { animatedIndex ->
                val question = questions[animatedIndex]
                val chosenOption = quizSession.selectedAnswers[animatedIndex]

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
                        Text(
                            text = question.question,
                            style = MaterialTheme.typography.titleMedium,
                            color = BioLogoGreen,
                            fontWeight = FontWeight.Bold
                        )

                        val letters = listOf("A", "B", "C", "D")
                        question.options.forEachIndexed { optionIndex, optionText ->
                            val isSelected = chosenOption == optionIndex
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
                                    .clickable { onSelectOption(animatedIndex, optionIndex) }
                                    .testTag("quiz_option_${letters[optionIndex]}")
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
                                            .size(34.dp)
                                            .clip(CircleShape)
                                            .background(if (isSelected) BioLogoGreen else BioSoftGreenSurface),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            text = letters[optionIndex],
                                            style = MaterialTheme.typography.labelLarge,
                                            color = if (isSelected) BioWhite else BioLogoGreen,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }

                                    Text(
                                        text = optionText,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = if (isSelected) BioLogoGreen else MaterialTheme.colorScheme.onSurface,
                                        fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Normal,
                                        modifier = Modifier.weight(1f)
                                    )

                                    if (isSelected) {
                                        Icon(
                                            imageVector = Icons.Filled.Check,
                                            contentDescription = "Dipilih",
                                            tint = BioLogoGreen,
                                            modifier = Modifier.size(20.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Navigation Buttons: Sebelumnya & Berikutnya / SELESAI
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                OutlinedButton(
                    onClick = onPrevious,
                    enabled = qIndex > 0,
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .weight(1f)
                        .height(52.dp)
                        .testTag("quiz_prev_button")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = null
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Sebelumnya")
                }

                if (isLastQuestion) {
                    Button(
                        onClick = { onRequestSubmit(true) },
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = BioLogoGreen,
                            contentColor = BioWhite
                        ),
                        modifier = Modifier
                            .weight(1.3f)
                            .height(52.dp)
                            .testTag("quiz_finish_button")
                    ) {
                        Text("SELESAI", fontWeight = FontWeight.ExtraBold)
                    }
                } else {
                    Button(
                        onClick = onNext,
                        enabled = selectedOption != null,
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = BioLightGreen,
                            contentColor = BioWhite
                        ),
                        modifier = Modifier
                            .weight(1.3f)
                            .height(52.dp)
                            .testTag("quiz_next_button")
                    ) {
                        Text("Berikutnya")
                        Spacer(modifier = Modifier.width(6.dp))
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = null
                        )
                    }
                }
            }

            if (!isLastQuestion && selectedOption == null) {
                Text(
                    text = "Pilih salah satu jawaban (A, B, C, atau D) untuk melanjutkan.",
                    style = MaterialTheme.typography.bodySmall,
                    color = BioMutedInk
                )
            }
        }
    }
}
