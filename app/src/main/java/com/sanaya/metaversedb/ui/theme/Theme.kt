package com.sanaya.metaversedb.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val MetaVerseColorScheme = darkColorScheme(
    primary = HeroBlue,
    secondary = Gold,
    tertiary = Gold,
    background = BackgroundDark,
    surface = SurfaceDark,
    onPrimary = TextWhite,
    onSecondary = Navy,
    onBackground = TextWhite,
    onSurface = TextWhite
)

@Composable
fun MetaVerseDBTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = MetaVerseColorScheme,
        typography = Typography,
        content = content
    )
}