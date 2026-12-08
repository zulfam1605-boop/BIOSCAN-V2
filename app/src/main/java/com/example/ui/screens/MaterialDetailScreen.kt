package com.example.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Flag
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.OpenInNew
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.PlayCircle
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.SkipNext
import androidx.compose.material.icons.filled.SkipPrevious
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.BioScanRepository
import com.example.model.LearningMaterial
import com.example.model.VideoLessonInfo
import com.example.ui.components.TopicIllustrationBadge
import com.example.ui.theme.BioBrightGreen
import com.example.ui.theme.BioCream
import com.example.ui.theme.BioDarkGreen
import com.example.ui.theme.BioLightBlue
import com.example.ui.theme.BioLightGreen
import com.example.ui.theme.BioLogoGreen
import com.example.ui.theme.BioMutedInk
import com.example.ui.theme.BioSoftGreenSurface
import com.example.ui.theme.BioWhite
import kotlinx.coroutines.delay

@Composable
fun MaterialDetailScreen(
    contentPadding: PaddingValues,
    materialId: Int,
    initialPage: Int = 0, // 0 = Tujuan Pembelajaran, 1 = Isi Materi & Video
    onBackToMaterials: () -> Unit,
    onStartQuiz: (Int) -> Unit
) {
    val material = remember(materialId) { BioScanRepository.getMaterialById(materialId) }
    var currentPage by remember(materialId, initialPage) { mutableIntStateOf(initialPage) }

    BackHandler(enabled = currentPage == 1) {
        currentPage = 0
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(contentPadding),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Step Indicator Bar
        Surface(
            color = BioWhite,
            tonalElevation = 1.dp,
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                StepChip(
                    label = "1. Tujuan Belajar",
                    active = currentPage == 0,
                    onClick = { currentPage = 0 }
                )
                StepChip(
                    label = "2. Isi Materi & Video",
                    active = currentPage == 1,
                    onClick = { currentPage = 1 }
                )
            }
        }

        AnimatedContent(
            targetState = currentPage,
            transitionSpec = { fadeIn() togetherWith fadeOut() },
            label = "material_page_transition",
            modifier = Modifier.weight(1f)
        ) { page ->
            if (page == 0) {
                MaterialObjectivePage(
                    material = material,
                    onBack = onBackToMaterials,
                    onNext = { currentPage = 1 }
                )
            } else {
                MaterialContentPage(
                    material = material,
                    onBack = { currentPage = 0 },
                    onStartQuiz = { onStartQuiz(material.id) }
                )
            }
        }
    }
}

@Composable
private fun StepChip(
    label: String,
    active: Boolean,
    onClick: () -> Unit
) {
    Surface(
        onClick = onClick,
        color = if (active) BioLogoGreen else BioSoftGreenSurface,
        shape = RoundedCornerShape(50)
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = if (active) BioWhite else BioDarkGreen,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 7.dp)
        )
    }
}

@Composable
private fun MaterialObjectivePage(
    material: LearningMaterial,
    onBack: () -> Unit,
    onNext: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column(
            modifier = Modifier.widthIn(max = 600.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Header Card with Banner
            Card(
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = BioWhite),
                elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
            ) {
                Column {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(150.dp)
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.img_kingdom_banner),
                            contentDescription = material.title,
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.Crop
                        )
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(
                                    Brush.verticalGradient(
                                        listOf(
                                            BioLogoGreen.copy(alpha = 0.25f),
                                            BioLogoGreen.copy(alpha = 0.78f)
                                        )
                                    )
                                )
                                .padding(18.dp),
                            contentAlignment = Alignment.BottomStart
                        ) {
                            Column {
                                Surface(
                                    color = BioBrightGreen,
                                    shape = RoundedCornerShape(50)
                                ) {
                                    Text(
                                        text = material.codeLabel,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = BioLogoGreen,
                                        fontWeight = FontWeight.ExtraBold,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 3.dp)
                                    )
                                }
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = material.title,
                                    style = MaterialTheme.typography.headlineMedium,
                                    color = BioWhite,
                                    fontWeight = FontWeight.ExtraBold
                                )
                            }
                        }
                    }

                    Column(modifier = Modifier.padding(20.dp)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(40.dp)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(BioSoftGreenSurface),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Flag,
                                    contentDescription = null,
                                    tint = BioLogoGreen
                                )
                            }
                            Text(
                                text = "Tujuan Pembelajaran",
                                style = MaterialTheme.typography.titleLarge,
                                color = BioLogoGreen
                            )
                        }
                        Spacer(modifier = Modifier.height(10.dp))
                        Surface(
                            color = BioLightBlue.copy(alpha = 0.75f),
                            shape = RoundedCornerShape(16.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = material.objective,
                                style = MaterialTheme.typography.bodyLarge,
                                color = BioLogoGreen,
                                fontWeight = FontWeight.Medium,
                                modifier = Modifier.padding(16.dp)
                            )
                        }
                    }
                }
            }

            // Topics Outline Card
            Card(
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = BioWhite),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        text = "Pokok Bahasan yang Akan Dipelajari",
                        style = MaterialTheme.typography.titleMedium,
                        color = BioLogoGreen
                    )
                    material.topics.forEach { topic ->
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.CheckCircle,
                                contentDescription = null,
                                tint = BioLightGreen,
                                modifier = Modifier.size(20.dp)
                            )
                            Text(
                                text = topic,
                                style = MaterialTheme.typography.bodyMedium,
                                color = BioMutedInk
                            )
                        }
                    }
                }
            }

            // Navigation Buttons (Kembali & Lanjut)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 4.dp, bottom = 12.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                OutlinedButton(
                    onClick = onBack,
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .weight(1f)
                        .height(50.dp)
                        .testTag("material_objective_back_button")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = null,
                        tint = BioDarkGreen
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Kembali", color = BioDarkGreen)
                }

                Button(
                    onClick = onNext,
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = BioLightGreen,
                        contentColor = BioWhite
                    ),
                    modifier = Modifier
                        .weight(1.4f)
                        .height(50.dp)
                        .testTag("material_objective_next_button")
                ) {
                    Text("Lanjut ke Materi")
                    Spacer(modifier = Modifier.width(6.dp))
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                        contentDescription = null
                    )
                }
            }
        }
    }
}

@Composable
private fun MaterialContentPage(
    material: LearningMaterial,
    onBack: () -> Unit,
    onStartQuiz: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column(
            modifier = Modifier.widthIn(max = 600.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Title Banner
            Surface(
                color = BioLogoGreen,
                shape = RoundedCornerShape(20.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(18.dp)) {
                    Text(
                        text = material.codeLabel,
                        style = MaterialTheme.typography.labelMedium,
                        color = BioBrightGreen
                    )
                    Text(
                        text = material.title,
                        style = MaterialTheme.typography.headlineSmall,
                        color = BioWhite,
                        fontWeight = FontWeight.ExtraBold
                    )
                    Text(
                        text = material.subtitle,
                        style = MaterialTheme.typography.bodySmall,
                        color = BioLightBlue
                    )
                }
            }

            // Section Cards
            material.sections.forEach { section ->
                Card(
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(containerColor = BioWhite),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(14.dp)
                        ) {
                            TopicIllustrationBadge(
                                illustrationKey = section.illustrationKey,
                                modifier = Modifier.size(72.dp)
                            )
                            Text(
                                text = section.title,
                                style = MaterialTheme.typography.titleMedium,
                                color = BioLogoGreen,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.weight(1f)
                            )
                        }

                        Text(
                            text = section.summary,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )

                        Surface(
                            color = BioCream,
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .border(
                                    1.dp,
                                    BioLightGreen.copy(alpha = 0.45f),
                                    RoundedCornerShape(14.dp)
                                )
                        ) {
                            Row(
                                modifier = Modifier.padding(12.dp),
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                                verticalAlignment = Alignment.Top
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Lightbulb,
                                    contentDescription = null,
                                    tint = BioDarkGreen,
                                    modifier = Modifier.size(20.dp)
                                )
                                Column {
                                    Text(
                                        text = section.exampleLabel,
                                        style = MaterialTheme.typography.labelMedium,
                                        color = BioLogoGreen,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(
                                        text = section.everydayExample,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = BioMutedInk
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Embedded Interactive Video Learning Section
            InteractiveVideoLessonCard(video = material.videoLesson)

            // Bottom Action Bar: Kembali & SOAL
            Card(
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = BioSoftGreenSurface),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = "Sudah paham semua materi di atas?",
                        style = MaterialTheme.typography.titleMedium,
                        color = BioLogoGreen
                    )
                    Text(
                        text = "Kerjakan 5 soal latihan dan raih nilai minimal 75 agar materi ini tuntas!",
                        style = MaterialTheme.typography.bodySmall,
                        color = BioMutedInk
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        OutlinedButton(
                            onClick = onBack,
                            shape = RoundedCornerShape(16.dp),
                            modifier = Modifier
                                .weight(1f)
                                .height(50.dp)
                                .testTag("material_content_back_button")
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = null,
                                tint = BioDarkGreen
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Kembali", color = BioDarkGreen)
                        }

                        Button(
                            onClick = onStartQuiz,
                            shape = RoundedCornerShape(16.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = BioLightGreen,
                                contentColor = BioWhite
                            ),
                            modifier = Modifier
                                .weight(1.4f)
                                .height(50.dp)
                                .testTag("material_soal_button")
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Quiz,
                                contentDescription = null
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("SOAL", fontWeight = FontWeight.ExtraBold)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun InteractiveVideoLessonCard(video: VideoLessonInfo) {
    val context = LocalContext.current
    var isPlaying by remember(video) { mutableStateOf(false) }
    var slideIndex by remember(video) { mutableIntStateOf(0) }

    LaunchedEffect(isPlaying, slideIndex, video) {
        if (isPlaying) {
            delay(4500L)
            if (slideIndex < video.slides.lastIndex) {
                slideIndex++
            } else {
                isPlaying = false
            }
        }
    }

    val currentSlide = video.slides[slideIndex]

    Card(
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = BioWhite),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("video_lesson_card")
    ) {
        Column(modifier = Modifier.padding(18.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Icon(
                    imageVector = Icons.Filled.PlayCircle,
                    contentDescription = null,
                    tint = BioLogoGreen,
                    modifier = Modifier.size(28.dp)
                )
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = video.title,
                        style = MaterialTheme.typography.titleMedium,
                        color = BioLogoGreen
                    )
                    Text(
                        text = video.durationLabel,
                        style = MaterialTheme.typography.labelSmall,
                        color = BioDarkGreen
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Video Viewport
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp)
                    .clip(RoundedCornerShape(18.dp))
            ) {
                Image(
                    painter = painterResource(id = R.drawable.img_video_lesson_cover),
                    contentDescription = "Pemutar Video Pembelajaran",
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(BioLogoGreen.copy(alpha = 0.72f))
                        .padding(16.dp)
                ) {
                    Column(
                        modifier = Modifier.fillMaxSize(),
                        verticalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Surface(
                                color = BioBrightGreen,
                                shape = RoundedCornerShape(50)
                            ) {
                                Text(
                                    text = "Slide ${slideIndex + 1}/${video.slides.size} • ${currentSlide.timestampLabel}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = BioLogoGreen,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 3.dp)
                                )
                            }

                            Text(
                                text = if (isPlaying) "SEDANG DIPUTAR" else "JEDA",
                                style = MaterialTheme.typography.labelSmall,
                                color = BioLightBlue,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        Column {
                            Text(
                                text = currentSlide.heading,
                                style = MaterialTheme.typography.titleMedium,
                                color = BioWhite,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = currentSlide.narration,
                                style = MaterialTheme.typography.bodySmall,
                                color = BioWhite.copy(alpha = 0.94f)
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            LinearProgressIndicator(
                progress = { (slideIndex + 1).toFloat() / video.slides.size.toFloat() },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(6.dp)
                    .clip(CircleShape),
                color = BioLightGreen,
                trackColor = BioSoftGreenSurface
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Controls Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    IconButton(
                        onClick = { if (slideIndex > 0) slideIndex-- },
                        enabled = slideIndex > 0,
                        modifier = Modifier.size(48.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.SkipPrevious,
                            contentDescription = "Slide sebelumnya",
                            tint = if (slideIndex > 0) BioLogoGreen else BioMutedInk.copy(alpha = 0.4f)
                        )
                    }

                    Button(
                        onClick = { isPlaying = !isPlaying },
                        shape = RoundedCornerShape(50),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = BioLogoGreen,
                            contentColor = BioWhite
                        ),
                        modifier = Modifier.testTag("video_play_pause_button")
                    ) {
                        Icon(
                            imageVector = if (isPlaying) Icons.Filled.Pause else Icons.Filled.PlayArrow,
                            contentDescription = if (isPlaying) "Jeda video" else "Putar video"
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(if (isPlaying) "Jeda" else "Putar")
                    }

                    IconButton(
                        onClick = { if (slideIndex < video.slides.lastIndex) slideIndex++ },
                        enabled = slideIndex < video.slides.lastIndex,
                        modifier = Modifier.size(48.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.SkipNext,
                            contentDescription = "Slide berikutnya",
                            tint = if (slideIndex < video.slides.lastIndex) BioLogoGreen else BioMutedInk.copy(alpha = 0.4f)
                        )
                    }
                }

                OutlinedButton(
                    onClick = {
                        runCatching {
                            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(video.videoEmbedUrl))
                            context.startActivity(intent)
                        }
                    },
                    shape = RoundedCornerShape(50),
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp),
                    modifier = Modifier.testTag("video_external_link_button")
                ) {
                    Icon(
                        imageVector = Icons.Filled.OpenInNew,
                        contentDescription = "Buka referensi video",
                        tint = BioDarkGreen,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Video Web", style = MaterialTheme.typography.labelMedium, color = BioDarkGreen)
                }
            }
        }
    }
}
