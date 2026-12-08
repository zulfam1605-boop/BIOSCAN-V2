package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.model.KingdomType
import com.example.ui.theme.BioBrightGreen
import com.example.ui.theme.BioCream
import com.example.ui.theme.BioDarkGreen
import com.example.ui.theme.BioLightBlue
import com.example.ui.theme.BioLightGreen
import com.example.ui.theme.BioLogoGreen
import com.example.ui.theme.BioWhite

@Composable
fun BioScanLogoBadge(
    size: Dp = 84.dp,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .size(size)
            .clip(RoundedCornerShape(size * 0.28f))
            .background(Color(0xFF074828))
            .border(3.dp, BioBrightGreen.copy(alpha = 0.6f), RoundedCornerShape(size * 0.28f)),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(id = R.drawable.ic_bioscan_logo),
            contentDescription = "Logo BIOSCAN",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )
    }
}

@Composable
fun SpecimenIllustration(
    kingdom: KingdomType,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(22.dp))
            .background(
                Brush.radialGradient(
                    colors = listOf(BioLightBlue, Color(0xFFEAF7DC))
                )
            )
            .border(2.dp, BioLightGreen.copy(alpha = 0.45f), RoundedCornerShape(22.dp))
            .padding(12.dp),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height
            val cx = w / 2f
            val cy = h / 2f

            // Subtle scanner reticle background
            drawCircle(
                color = BioLogoGreen.copy(alpha = 0.08f),
                radius = minOf(w, h) * 0.44f,
                center = Offset(cx, cy)
            )
            drawCircle(
                color = BioLightGreen.copy(alpha = 0.22f),
                radius = minOf(w, h) * 0.44f,
                center = Offset(cx, cy),
                style = Stroke(width = 3f)
            )

            when (kingdom) {
                KingdomType.PLANTAE -> {
                    // Damp rock base
                    val rockPath = Path().apply {
                        moveTo(w * 0.14f, h * 0.78f)
                        quadraticTo(w * 0.28f, h * 0.58f, w * 0.52f, h * 0.62f)
                        quadraticTo(w * 0.78f, h * 0.60f, w * 0.86f, h * 0.78f)
                        close()
                    }
                    drawPath(rockPath, Color(0xFF7B877A))

                    // Moss cushion (Tumbuhan Lumut)
                    val mossCenters = listOf(0.26f, 0.38f, 0.50f, 0.62f, 0.72f)
                    mossCenters.forEachIndexed { idx, xRatio ->
                        val yRatio = if (idx % 2 == 0) 0.60f else 0.56f
                        drawCircle(
                            color = if (idx % 2 == 0) BioDarkGreen else BioLightGreen,
                            radius = w * 0.11f,
                            center = Offset(w * xRatio, h * yRatio)
                        )
                    }
                    // Tiny upright moss sporophyte stalks & spore capsules
                    val stalks = listOf(0.32f, 0.44f, 0.54f, 0.66f)
                    stalks.forEachIndexed { i, xR ->
                        val topY = h * (0.28f + (i % 2) * 0.06f)
                        drawLine(
                            color = Color(0xFF456D2F),
                            start = Offset(w * xR, h * 0.56f),
                            end = Offset(w * xR, topY),
                            strokeWidth = 5f,
                            cap = StrokeCap.Round
                        )
                        drawOval(
                            color = Color(0xFFD6A836),
                            topLeft = Offset(w * xR - 8f, topY - 12f),
                            size = Size(16f, 20f)
                        )
                    }
                    // Small leafy shoots
                    for (i in 0..4) {
                        val sx = w * (0.24f + i * 0.12f)
                        drawLine(
                            color = BioBrightGreen,
                            start = Offset(sx, h * 0.62f),
                            end = Offset(sx - 10f, h * 0.48f),
                            strokeWidth = 4f,
                            cap = StrokeCap.Round
                        )
                        drawLine(
                            color = BioBrightGreen,
                            start = Offset(sx, h * 0.62f),
                            end = Offset(sx + 10f, h * 0.49f),
                            strokeWidth = 4f,
                            cap = StrokeCap.Round
                        )
                    }
                }

                KingdomType.FUNGI -> {
                    // Decaying wood log base
                    drawRoundRect(
                        color = Color(0xFF7D5A44),
                        topLeft = Offset(w * 0.12f, h * 0.66f),
                        size = Size(w * 0.76f, h * 0.16f),
                        cornerRadius = CornerRadius(24f, 24f)
                    )
                    // Layered Oyster Mushroom caps (Jamur Tiram)
                    val caps = listOf(
                        Triple(0.35f, 0.48f, 0.22f),
                        Triple(0.58f, 0.40f, 0.25f),
                        Triple(0.46f, 0.56f, 0.18f)
                    )
                    caps.forEach { (xr, yr, rr) ->
                        // Stem
                        drawLine(
                            color = Color(0xFFEDE4D3),
                            start = Offset(w * xr, h * yr + 12f),
                            end = Offset(w * xr, h * 0.68f),
                            strokeWidth = 18f,
                            cap = StrokeCap.Round
                        )
                        // Fan-shaped cream cap
                        drawOval(
                            color = Color(0xFFFAF5EA),
                            topLeft = Offset(w * xr - w * rr, h * yr - h * 0.09f),
                            size = Size(w * rr * 2f, h * 0.17f)
                        )
                        drawOval(
                            color = Color(0xFFD5C8B2),
                            topLeft = Offset(w * xr - w * rr, h * yr - h * 0.09f),
                            size = Size(w * rr * 2f, h * 0.17f),
                            style = Stroke(width = 3f)
                        )
                        // Gills lines underneath
                        for (g in -2..2) {
                            drawLine(
                                color = Color(0xFFCBBBA2),
                                start = Offset(w * xr + g * 14f, h * yr + 6f),
                                end = Offset(w * xr + g * 8f, h * yr + 22f),
                                strokeWidth = 2.5f
                            )
                        }
                    }
                }

                KingdomType.ANIMALIA -> {
                    // Savanna grass tufts
                    drawRoundRect(
                        color = BioLightGreen.copy(alpha = 0.55f),
                        topLeft = Offset(w * 0.15f, h * 0.74f),
                        size = Size(w * 0.70f, h * 0.10f),
                        cornerRadius = CornerRadius(20f, 20f)
                    )
                    // Lion mane (Singa)
                    drawCircle(
                        color = Color(0xFFB35C1E),
                        radius = minOf(w, h) * 0.26f,
                        center = Offset(cx, cy - h * 0.03f)
                    )
                    // Mane scallops
                    for (angleDeg in 0 until 360 step 30) {
                        val rad = Math.toRadians(angleDeg.toDouble())
                        val r = minOf(w, h) * 0.25f
                        drawCircle(
                            color = Color(0xFFA24E16),
                            radius = minOf(w, h) * 0.065f,
                            center = Offset(
                                cx + (r * kotlin.math.cos(rad)).toFloat(),
                                cy - h * 0.03f + (r * kotlin.math.sin(rad)).toFloat()
                            )
                        )
                    }
                    // Ears
                    drawCircle(
                        color = Color(0xFFF0B44A),
                        radius = w * 0.06f,
                        center = Offset(cx - w * 0.15f, cy - h * 0.21f)
                    )
                    drawCircle(
                        color = Color(0xFFF0B44A),
                        radius = w * 0.06f,
                        center = Offset(cx + w * 0.15f, cy - h * 0.21f)
                    )
                    // Face
                    drawCircle(
                        color = Color(0xFFF5C25C),
                        radius = minOf(w, h) * 0.18f,
                        center = Offset(cx, cy - h * 0.02f)
                    )
                    // Eyes
                    drawCircle(Color(0xFF2B1E12), w * 0.025f, Offset(cx - w * 0.065f, cy - h * 0.06f))
                    drawCircle(Color(0xFF2B1E12), w * 0.025f, Offset(cx + w * 0.065f, cy - h * 0.06f))
                    drawCircle(Color.White, w * 0.009f, Offset(cx - w * 0.072f, cy - h * 0.068f))
                    drawCircle(Color.White, w * 0.009f, Offset(cx + w * 0.058f, cy - h * 0.068f))
                    // Snout & nose
                    drawOval(
                        color = Color(0xFFFBE2A8),
                        topLeft = Offset(cx - w * 0.08f, cy - h * 0.01f),
                        size = Size(w * 0.16f, h * 0.11f)
                    )
                    val nose = Path().apply {
                        moveTo(cx - w * 0.035f, cy + h * 0.01f)
                        lineTo(cx + w * 0.035f, cy + h * 0.01f)
                        lineTo(cx, cy + h * 0.055f)
                        close()
                    }
                    drawPath(nose, Color(0xFF5A311D))
                }

                KingdomType.PROTISTA -> {
                    // Amoeba with irregular pseudopodia + distinct eukaryotic nucleus
                    val amoebaPath = Path().apply {
                        moveTo(cx - w * 0.22f, cy - h * 0.08f)
                        cubicTo(cx - w * 0.34f, cy - h * 0.28f, cx - w * 0.04f, cy - h * 0.32f, cx + w * 0.05f, cy - h * 0.20f)
                        cubicTo(cx + w * 0.20f, cy - h * 0.34f, cx + w * 0.36f, cy - h * 0.10f, cx + w * 0.22f, cy + h * 0.02f)
                        cubicTo(cx + w * 0.36f, cy + h * 0.18f, cx + w * 0.12f, cy + h * 0.34f, cx - w * 0.02f, cy + h * 0.22f)
                        cubicTo(cx - w * 0.18f, cy + h * 0.34f, cx - w * 0.35f, cy + h * 0.14f, cx - w * 0.22f, cy - h * 0.08f)
                        close()
                    }
                    drawPath(amoebaPath, Color(0xFF8BE2D6).copy(alpha = 0.72f))
                    drawPath(
                        amoebaPath,
                        Color(0xFF1F7A6E),
                        style = Stroke(width = 5f, join = StrokeJoin.Round)
                    )
                    // Prominent membrane-bound nucleus (eukaryote!)
                    drawCircle(
                        color = Color(0xFF285E8E),
                        radius = minOf(w, h) * 0.09f,
                        center = Offset(cx - w * 0.03f, cy - h * 0.02f)
                    )
                    drawCircle(
                        color = Color(0xFF163A5A),
                        radius = minOf(w, h) * 0.04f,
                        center = Offset(cx - w * 0.03f, cy - h * 0.02f)
                    )
                    // Contractile & food vacuoles
                    drawCircle(Color(0xFFE1FFFC), w * 0.04f, Offset(cx + w * 0.11f, cy + h * 0.07f))
                    drawCircle(
                        Color(0xFF2B8D80),
                        w * 0.04f,
                        Offset(cx + w * 0.11f, cy + h * 0.07f),
                        style = Stroke(width = 2.5f)
                    )
                    drawCircle(BioLightGreen, w * 0.025f, Offset(cx - w * 0.14f, cy + h * 0.10f))
                    drawCircle(Color(0xFF56B7AA), w * 0.02f, Offset(cx + w * 0.10f, cy - h * 0.11f))
                }

                KingdomType.MONERA -> {
                    // Prokaryotic rod-shaped bacteria (Bacillus) with flagella & nucleoid DNA loop (no nuclear membrane)
                    // Flagella wavy tails
                    val flag1 = Path().apply {
                        moveTo(cx - w * 0.20f, cy)
                        cubicTo(cx - w * 0.32f, cy - h * 0.12f, cx - w * 0.38f, cy + h * 0.12f, cx - w * 0.44f, cy - h * 0.04f)
                    }
                    val flag2 = Path().apply {
                        moveTo(cx - w * 0.18f, cy + h * 0.06f)
                        cubicTo(cx - w * 0.30f, cy + h * 0.18f, cx - w * 0.36f, cy + h * 0.02f, cx - w * 0.43f, cy + h * 0.15f)
                    }
                    drawPath(flag1, BioLogoGreen, style = Stroke(width = 4f, cap = StrokeCap.Round))
                    drawPath(flag2, BioLogoGreen, style = Stroke(width = 4f, cap = StrokeCap.Round))

                    // Capsule cell wall
                    drawRoundRect(
                        color = BioLightGreen,
                        topLeft = Offset(cx - w * 0.20f, cy - h * 0.13f),
                        size = Size(w * 0.46f, h * 0.26f),
                        cornerRadius = CornerRadius(80f, 80f)
                    )
                    drawRoundRect(
                        color = BioLogoGreen,
                        topLeft = Offset(cx - w * 0.20f, cy - h * 0.13f),
                        size = Size(w * 0.46f, h * 0.26f),
                        cornerRadius = CornerRadius(80f, 80f),
                        style = Stroke(width = 6f)
                    )
                    // Inner plasma membrane
                    drawRoundRect(
                        color = Color(0xFFDFF7BE),
                        topLeft = Offset(cx - w * 0.17f, cy - h * 0.095f),
                        size = Size(w * 0.40f, h * 0.19f),
                        cornerRadius = CornerRadius(64f, 64f)
                    )
                    // Tangled nucleoid DNA thread (no nuclear membrane!)
                    val dnaPath = Path().apply {
                        moveTo(cx - w * 0.08f, cy - h * 0.02f)
                        cubicTo(cx - w * 0.02f, cy - h * 0.07f, cx + w * 0.05f, cy + h * 0.07f, cx + w * 0.10f, cy - h * 0.02f)
                        cubicTo(cx + w * 0.14f, cy - h * 0.06f, cx + w * 0.04f, cy + h * 0.06f, cx - w * 0.04f, cy + h * 0.03f)
                    }
                    drawPath(dnaPath, Color(0xFF1F6E4A), style = Stroke(width = 4f, cap = StrokeCap.Round))

                    // Small pili hairs around capsule
                    for (px in listOf(-0.10f, 0.0f, 0.10f, 0.18f)) {
                        drawLine(BioLogoGreen, Offset(cx + w * px, cy - h * 0.13f), Offset(cx + w * px, cy - h * 0.18f), 3f)
                        drawLine(BioLogoGreen, Offset(cx + w * px, cy + h * 0.13f), Offset(cx + w * px, cy + h * 0.18f), 3f)
                    }
                }
            }
        }
    }
}

@Composable
fun TopicIllustrationBadge(
    illustrationKey: String,
    modifier: Modifier = Modifier
) {
    when (illustrationKey) {
        "monera" -> SpecimenIllustration(KingdomType.MONERA, modifier)
        "protista" -> SpecimenIllustration(KingdomType.PROTISTA, modifier)
        "fungi" -> SpecimenIllustration(KingdomType.FUNGI, modifier)
        "plantae" -> SpecimenIllustration(KingdomType.PLANTAE, modifier)
        "animalia" -> SpecimenIllustration(KingdomType.ANIMALIA, modifier)
        else -> {
            Box(
                modifier = modifier
                    .clip(RoundedCornerShape(16.dp))
                    .background(
                        Brush.linearGradient(listOf(BioLightBlue, BioCream))
                    )
                    .border(1.5.dp, BioLightGreen.copy(alpha = 0.5f), RoundedCornerShape(16.dp))
                    .padding(8.dp),
                contentAlignment = Alignment.Center
            ) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val w = size.width
                    val h = size.height
                    val cx = w / 2f
                    val cy = h / 2f

                    when (illustrationKey) {
                        "cell" -> {
                            drawRoundRect(
                                color = BioLightGreen.copy(alpha = 0.35f),
                                topLeft = Offset(w * 0.15f, h * 0.15f),
                                size = Size(w * 0.70f, h * 0.70f),
                                cornerRadius = CornerRadius(24f, 24f)
                            )
                            drawRoundRect(
                                color = BioLogoGreen,
                                topLeft = Offset(w * 0.15f, h * 0.15f),
                                size = Size(w * 0.70f, h * 0.70f),
                                cornerRadius = CornerRadius(24f, 24f),
                                style = Stroke(width = 4f)
                            )
                            drawCircle(BioDarkGreen, minOf(w, h) * 0.16f, Offset(cx, cy))
                            drawCircle(BioBrightGreen, minOf(w, h) * 0.06f, Offset(cx - w * 0.16f, cy - h * 0.14f))
                        }

                        "classification", "tree", "grouping", "compare", "benefits", "diversity", "five_kingdoms" -> {
                            // Hierarchical classification tree diagram
                            drawCircle(BioLogoGreen, w * 0.09f, Offset(cx, h * 0.24f))
                            drawLine(BioDarkGreen, Offset(cx, h * 0.33f), Offset(w * 0.28f, h * 0.68f), 4f)
                            drawLine(BioDarkGreen, Offset(cx, h * 0.33f), Offset(cx, h * 0.68f), 4f)
                            drawLine(BioDarkGreen, Offset(cx, h * 0.33f), Offset(w * 0.72f, h * 0.68f), 4f)
                            drawCircle(BioLightGreen, w * 0.08f, Offset(w * 0.28f, h * 0.74f))
                            drawCircle(BioBrightGreen, w * 0.08f, Offset(cx, h * 0.74f))
                            drawCircle(BioDarkGreen, w * 0.08f, Offset(w * 0.72f, h * 0.74f))
                        }

                        else -> {
                            // Organic sprouting leaf emblem
                            val leaf = Path().apply {
                                moveTo(cx, h * 0.80f)
                                quadraticTo(w * 0.18f, h * 0.56f, cx, h * 0.18f)
                                quadraticTo(w * 0.82f, h * 0.56f, cx, h * 0.80f)
                                close()
                            }
                            drawPath(leaf, BioLightGreen)
                            drawLine(
                                color = BioWhite,
                                start = Offset(cx, h * 0.76f),
                                end = Offset(cx, h * 0.30f),
                                strokeWidth = 3.5f,
                                cap = StrokeCap.Round
                            )
                            drawCircle(BioBrightGreen.copy(alpha = 0.4f), w * 0.12f, Offset(w * 0.76f, h * 0.26f))
                        }
                    }
                }
            }
        }
    }
}
