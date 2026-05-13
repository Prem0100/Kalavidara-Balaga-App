package com.kalavidara.balaga.ui.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val AppColorScheme: ColorScheme = lightColorScheme(
    primary = Color(0xFFB33A21),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFFFD7C7),
    onPrimaryContainer = Color(0xFF3B0900),
    secondary = Color(0xFF176B87),
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFC7EAF4),
    tertiary = Color(0xFF5E6F2D),
    background = Color(0xFFFFF8F2),
    surface = Color(0xFFFFFBFF),
    surfaceVariant = Color(0xFFF0E0D6),
    onSurfaceVariant = Color(0xFF625B55)
)

@Composable
fun KalavidaraBalagaTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = AppColorScheme,
        typography = MaterialTheme.typography,
        content = content
    )
}
