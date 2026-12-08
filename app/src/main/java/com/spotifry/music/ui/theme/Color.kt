package com.spotifry.music.ui.theme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

/** Ember orange, the flame under the pan: the one accent. Buttons, the selected tab, progress, the saved mark and the glow at the top of each screen. */
val Ember = Color(0xFF8DBF6A)
val EmberDeep = Color(0xFF3D6436)
/** The background of the Spotifried story, on either theme. */
val StoryBlack = Color(0xFF0B0B0C)

/** Muted tones for covers that have no image yet. Not part of the interface palette. */
val placeholderTones = listOf(Color(0xFF6D8FB0), Color(0xFF4F6D63), Color(0xFF8A4A5A), Color(0xFF5D5785), Color(0xFF7A5B37))

val darkColors = darkColorScheme(
    background = Color(0xFF0C0D10),
    surface = Color(0xFF17191E),
    surfaceContainer = Color(0xFF17191E),
    surfaceContainerHigh = Color(0xFF1F2228),
    outlineVariant = Color(0xFF1F2228),
    outline = Color(0xFF2A2E35),
    onBackground = Color(0xFFF2F3F5),
    onSurface = Color(0xFFF2F3F5),
    onSurfaceVariant = Color(0xFFA6ADB6),
    primary = Ember,
    onPrimary = Color(0xFF2A1205),
    secondaryContainer = Color(0xFF1F2228),
    onSecondaryContainer = Color(0xFFF2F3F5),
    error = Color(0xFFF2877A),
)

val lightColors = lightColorScheme(
    // Pucupucu: paper, cards with ink outlines, leaf green
    background = Color(0xFFE9EBE4),
    surface = Color(0xFFFBFBF6),
    surfaceContainer = Color(0xFFFBFBF6),
    surfaceContainerHigh = Color(0xFFDDDED6),
    outlineVariant = Color(0xFFC9C8C1),
    outline = Color(0xFF1E2023),
    onBackground = Color(0xFF1E2023),
    onSurface = Color(0xFF1E2023),
    onSurfaceVariant = Color(0xFF4A4D52),
    primary = EmberDeep,
    onPrimary = Color.White,
    secondaryContainer = Color(0xFFA9C98F),
    onSecondaryContainer = Color(0xFF1E2023),
    error = Color(0xFF9B2D22),
)

/** The colour schemes with [a] as the accent; [black] swaps the dark greys for true black, cards a step above it. */
fun darkColors(a: Accent, black: Boolean = false) = darkColors.copy(primary = a.dark, onPrimary = onAccent(a.dark)).let {
    if (!black) it else it.copy(
        background = Color.Black, surface = Color(0xFF0E0F12), surfaceContainer = Color(0xFF0E0F12),
        surfaceContainerHigh = Color(0xFF191B20), outlineVariant = Color(0xFF191B20), secondaryContainer = Color(0xFF191B20),
    )
}
fun lightColors(a: Accent) = lightColors.copy(primary = a.light, onPrimary = onAccent(a.light))

/** The "saved on this phone" mark takes the accent. */
@Composable
fun savedMarkColor(): Color = LocalAccent.current.forTheme(isDark())
