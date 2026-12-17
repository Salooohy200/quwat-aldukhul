package com.example.quwatuldukhul.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val BuyGreenPrimary = Color(0xFF15803D)
val BuyGreenDarkPrimary = Color(0xFF22C55E)
val BuyGreenContainerLight = Color(0xFFDCFCE7)
val BuyGreenContainerDark = Color(0xFF052E16)
val OnBuyGreenContainerLight = Color(0xFF14532D)
val OnBuyGreenContainerDark = Color(0xFFDCFCE7)

val SellRedPrimary = Color(0xFFB91C1C)
val SellRedDarkPrimary = Color(0xFFEF4444)
val SellRedContainerLight = Color(0xFFFEE2E2)
val SellRedContainerDark = Color(0xFF450A0A)
val OnSellRedContainerLight = Color(0xFF7F1D1D)
val OnSellRedContainerDark = Color(0xFFFEE2E2)

private val LightColors = lightColorScheme(
    primary = BuyGreenPrimary,
    onPrimary = Color.White,
    secondary = SellRedPrimary,
    onSecondary = Color.White,
    background = Color(0xFFF8FAFC),
    onBackground = Color(0xFF0F172A),
    surface = Color(0xFFFFFFFF),
    onSurface = Color(0xFF0F172A),
    surfaceVariant = Color(0xFFF1F5F9),
    onSurfaceVariant = Color(0xFF475569),
    outline = Color(0xFFCBD5E1),
    error = SellRedPrimary,
    onError = Color.White
)

private val DarkColors = darkColorScheme(
    primary = BuyGreenDarkPrimary,
    onPrimary = Color(0xFF052E16),
    secondary = SellRedDarkPrimary,
    onSecondary = Color(0xFF450A0A),
    background = Color(0xFF0B1120),
    onBackground = Color(0xFFF8FAFC),
    surface = Color(0xFF111827),
    onSurface = Color(0xFFF8FAFC),
    surfaceVariant = Color(0xFF1E293B),
    onSurfaceVariant = Color(0xFF94A3B8),
    outline = Color(0xFF334155),
    error = SellRedDarkPrimary,
    onError = Color(0xFF450A0A)
)

@Composable
fun QuwatAlDukhulTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColors else LightColors
    MaterialTheme(
        colorScheme = colorScheme,
        content = content
    )
}
