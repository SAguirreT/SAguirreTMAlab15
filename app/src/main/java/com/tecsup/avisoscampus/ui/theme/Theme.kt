package com.tecsup.avisoscampus.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColorScheme = lightColorScheme(
    primary = PurplePrimary,
    onPrimary = ButtonTextWhite,
    primaryContainer = LavenderSoft,
    onPrimaryContainer = TextTitles,
    secondary = VioletSecondary,
    onSecondary = ButtonTextWhite,
    background = BackgroundColor,
    onBackground = TextTitles,
    surface = SurfaceColor,
    onSurface = TextTitles,
    surfaceVariant = LavenderSoft,
    onSurfaceVariant = TextSecondary,
    error = ErrorCoral,
    onError = ButtonTextWhite,
    outline = BorderColor
)

@Composable
fun AvisosCampusTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = LightColorScheme,
        typography = Typography,
        content = content
    )
}
