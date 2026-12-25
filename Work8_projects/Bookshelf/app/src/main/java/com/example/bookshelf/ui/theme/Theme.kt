package com.example.bookshelf.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColors = lightColorScheme(
    primary = Color(0xFF7A4924),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFFFDBC5),
    onPrimaryContainer = Color(0xFF2D1600),
    secondary = Color(0xFF5D534A),
    background = Color(0xFFFFF8F4),
    surface = Color(0xFFFFF8F4)
)

private val DarkColors = darkColorScheme(
    primary = Color(0xFFF3B88E),
    onPrimary = Color(0xFF472508),
    primaryContainer = Color(0xFF603716),
    onPrimaryContainer = Color(0xFFFFDBC5),
    secondary = Color(0xFFD6C3B5),
    background = Color(0xFF17120F),
    surface = Color(0xFF17120F)
)

@Composable
fun BookshelfTheme(darkTheme: Boolean = isSystemInDarkTheme(), content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        content = content
    )
}
