package com.example.techday.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

@Composable
fun TechDayTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = lightColorScheme(
        primary = Color(0xFF7B1FA2),
        surfaceVariant = Color(0xFFF0DFF5),
        background = Color(0xFFFFFBFF)
    ), content = content)
}
