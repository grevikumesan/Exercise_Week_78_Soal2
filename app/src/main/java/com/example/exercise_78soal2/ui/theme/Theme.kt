package com.example.exercise_78soal2.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val GruvboxColorScheme = darkColorScheme(
    primary = GruvboxOrange,
    onPrimary = GruvboxFg,
    primaryContainer = GruvboxBg0,
    onPrimaryContainer = GruvboxFg,
    secondary = GruvboxAqua,
    onSecondary = GruvboxFg,
    tertiary = GruvboxPurple,
    background = GruvboxBg,
    onBackground = GruvboxFg,
    surface = GruvboxBg0,
    onSurface = GruvboxFg,
    surfaceVariant = GruvboxGray,
    onSurfaceVariant = GruvboxFg,
    error = GruvboxRed
)

@Composable
fun Exercise_78Soal2Theme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = GruvboxColorScheme,
        typography = Typography,
        content = content
    )
}