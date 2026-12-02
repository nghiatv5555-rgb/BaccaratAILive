package com.baccaratai.live.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

object AppColors {
    val Background = Color(0xFF0B0F14)
    val Surface = Color(0xFF121821)
    val SurfaceHigh = Color(0xFF1A222D)
    val Outline = Color(0xFF2A3442)
    val Gold = Color(0xFFD4AF37)
    val GoldLight = Color(0xFFF1D77A)
    val GoldDark = Color(0xFF9C7A1E)
    val Banker = Color(0xFFE53935)
    val Player = Color(0xFF1E88E5)
    val Tie = Color(0xFF43A047)
    val TextPrimary = Color(0xFFF2F4F7)
    val TextSecondary = Color(0xFF98A2B3)
    val Ok = Color(0xFF32D583)
    val Warn = Color(0xFFFDB022)
    val Bad = Color(0xFFF97066)
}

private val DarkScheme = darkColorScheme(
    primary = AppColors.Gold,
    onPrimary = Color(0xFF1A1300),
    secondary = AppColors.Player,
    tertiary = AppColors.Tie,
    error = AppColors.Banker,
    background = AppColors.Background,
    onBackground = AppColors.TextPrimary,
    surface = AppColors.Surface,
    onSurface = AppColors.TextPrimary,
    surfaceVariant = AppColors.SurfaceHigh,
    onSurfaceVariant = AppColors.TextSecondary,
    outline = AppColors.Outline,
)

private val AppTypography = Typography(
    headlineMedium = TextStyle(fontWeight = FontWeight.ExtraBold, fontSize = 26.sp, letterSpacing = 1.5.sp),
    titleLarge = TextStyle(fontWeight = FontWeight.Bold, fontSize = 20.sp),
    titleMedium = TextStyle(fontWeight = FontWeight.SemiBold, fontSize = 16.sp),
    bodyMedium = TextStyle(fontSize = 14.sp, lineHeight = 20.sp),
    bodySmall = TextStyle(fontSize = 12.sp, lineHeight = 16.sp),
    labelLarge = TextStyle(fontWeight = FontWeight.Bold, fontSize = 14.sp, letterSpacing = 1.sp),
)

@Composable
fun BaccaratTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = DarkScheme, typography = AppTypography, content = content)
}
