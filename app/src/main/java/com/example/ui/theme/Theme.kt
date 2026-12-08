package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val BioScanLightColorScheme = lightColorScheme(
    primary = BioLightGreen,
    onPrimary = BioWhite,
    primaryContainer = BioSoftGreenSurface,
    onPrimaryContainer = BioLogoGreen,
    secondary = BioDarkGreen,
    onSecondary = BioWhite,
    secondaryContainer = BioLightBlue,
    onSecondaryContainer = BioLogoGreen,
    tertiary = BioLogoGreen,
    onTertiary = BioWhite,
    tertiaryContainer = BioBrightGreen,
    onTertiaryContainer = BioDeepInk,
    background = BioCream,
    onBackground = BioDeepInk,
    surface = BioWhite,
    onSurface = BioDeepInk,
    surfaceVariant = BioSoftGreenSurface,
    onSurfaceVariant = BioMutedInk,
    outline = BioBorderGreen,
    outlineVariant = BioGray,
    error = BioRed,
    onError = BioWhite,
    errorContainer = BioSoftRedSurface,
    onErrorContainer = BioRed
)

val BioScanShapes = Shapes(
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(18.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(32.dp)
)

@Composable
fun BioScanTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = BioScanLightColorScheme,
        typography = BioScanTypography,
        shapes = BioScanShapes,
        content = content
    )
}
