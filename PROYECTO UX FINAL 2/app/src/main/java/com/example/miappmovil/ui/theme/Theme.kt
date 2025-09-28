package com.example.miappmovil.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.material3.Shapes
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.unit.dp
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

private val AppTypography = Typography(
    headlineMedium = TextStyle( // usamos esto para los títulos de la TopBar
        fontSize = 28.sp,
        lineHeight = 32.sp,
        fontWeight = FontWeight.SemiBold
    ),
    titleLarge = TextStyle(
        fontSize = 22.sp,
        lineHeight = 26.sp,
        fontWeight = FontWeight.SemiBold
    ),
    bodyMedium = Typography().bodyMedium
)

// Colores estilo Figma
val Emerald = Color(0xFF10B981)          // primario
val EmeraldDark = Color(0xFF0E9E6E)
val EmeraldContainer = Color(0xFFE9FBF4)  // pill/brand suave
val GrayBg = Color(0xFFF5F6F8)            // fondo app
val TextMain = Color(0xFF0F172A)          // texto casi negro
val OutlinePill = Color(0xFFB7E7D5)       // borde chips/CTA suave

private val Light = lightColorScheme(
    primary = Emerald,
    onPrimary = Color.White,
    primaryContainer = EmeraldContainer,
    onPrimaryContainer = EmeraldDark,
    background = GrayBg,
    onBackground = TextMain,
    surface = Color.White,
    onSurface = TextMain,
    surfaceVariant = Color(0xFFE9FBF4),
    outline = OutlinePill
)

private val Dark = darkColorScheme() // forzamos claro en esta entrega

private val AppShapes = Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun MiAppMovilTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = Light,
        typography = AppTypography,
        shapes = AppShapes,
        content = content
    )
}