package com.example.carcompare.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColorScheme = lightColorScheme(
    primary = BlueAccent,
    onPrimary = Color.White,
    primaryContainer = Color(0xFFEFF6FF),
    onPrimaryContainer = BlueAccent,
    secondary = DarkHeader,
    onSecondary = Color.White,
    background = Color(0xFFF9FAFB),
    onBackground = DarkHeader,
    surface = Color.White,
    onSurface = DarkHeader,
    surfaceVariant = InputBg,
    onSurfaceVariant = TextGray,
    outline = BorderGray
)

@Composable
fun CarCompareTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = LightColorScheme,
        typography = Typography,
        content = content
    )
}
