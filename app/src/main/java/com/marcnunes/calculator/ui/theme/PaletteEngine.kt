package com.marcnunes.calculator.ui.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color
import me.tatarka.google.material.dynamiccolor.DynamicColor
import me.tatarka.google.material.dynamiccolor.MaterialDynamicColors
import me.tatarka.google.material.hct.Hct
import me.tatarka.google.material.scheme.SchemeTonalSpot

object PaletteEngine {

    const val DEFAULT_HUE: Float = 187f
    const val SEED_CHROMA: Double = 48.0
    const val SEED_TONE: Double = 50.0
    const val CONTRAST_LEVEL: Double = 0.0

    fun normalizeHue(hue: Float): Float = ((hue % 360f) + 360f) % 360f

    fun seedColorFromHue(hue: Float): Int =
        Hct.from(normalizeHue(hue).toDouble(), SEED_CHROMA, SEED_TONE).toInt()

    fun hueFromSeedColor(seedColor: Int): Float =
        Hct.fromInt(seedColor).getHue().toFloat()

    fun colorScheme(hue: Float, isDark: Boolean): ColorScheme {
        val seedColor = seedColorFromHue(hue)
        val hct = Hct.fromInt(seedColor)
        val scheme = SchemeTonalSpot(hct, isDark, CONTRAST_LEVEL)
        val roles = MaterialDynamicColors()

        fun color(role: DynamicColor): Color = Color(role.getArgb(scheme))

        return if (isDark) darkColorScheme(
            primary = color(roles.primary()),
            onPrimary = color(roles.onPrimary()),
            primaryContainer = color(roles.primaryContainer()),
            onPrimaryContainer = color(roles.onPrimaryContainer()),
            inversePrimary = color(roles.inversePrimary()),
            secondary = color(roles.secondary()),
            onSecondary = color(roles.onSecondary()),
            secondaryContainer = color(roles.secondaryContainer()),
            onSecondaryContainer = color(roles.onSecondaryContainer()),
            tertiary = color(roles.tertiary()),
            onTertiary = color(roles.onTertiary()),
            tertiaryContainer = color(roles.tertiaryContainer()),
            onTertiaryContainer = color(roles.onTertiaryContainer()),
            background = color(roles.background()),
            onBackground = color(roles.onBackground()),
            surface = color(roles.surface()),
            onSurface = color(roles.onSurface()),
            surfaceVariant = color(roles.surfaceVariant()),
            onSurfaceVariant = color(roles.onSurfaceVariant()),
            surfaceTint = color(roles.surfaceTint()),
            inverseSurface = color(roles.inverseSurface()),
            inverseOnSurface = color(roles.inverseOnSurface()),
            error = color(roles.error()),
            onError = color(roles.onError()),
            errorContainer = color(roles.errorContainer()),
            onErrorContainer = color(roles.onErrorContainer()),
            outline = color(roles.outline()),
            outlineVariant = color(roles.outlineVariant()),
            scrim = color(roles.scrim()),
            surfaceDim = color(roles.surfaceDim()),
            surfaceBright = color(roles.surfaceBright()),
            surfaceContainerLowest = color(roles.surfaceContainerLowest()),
            surfaceContainerLow = color(roles.surfaceContainerLow()),
            surfaceContainer = color(roles.surfaceContainer()),
            surfaceContainerHigh = color(roles.surfaceContainerHigh()),
            surfaceContainerHighest = color(roles.surfaceContainerHighest())
        ) else lightColorScheme(
            primary = color(roles.primary()),
            onPrimary = color(roles.onPrimary()),
            primaryContainer = color(roles.primaryContainer()),
            onPrimaryContainer = color(roles.onPrimaryContainer()),
            inversePrimary = color(roles.inversePrimary()),
            secondary = color(roles.secondary()),
            onSecondary = color(roles.onSecondary()),
            secondaryContainer = color(roles.secondaryContainer()),
            onSecondaryContainer = color(roles.onSecondaryContainer()),
            tertiary = color(roles.tertiary()),
            onTertiary = color(roles.onTertiary()),
            tertiaryContainer = color(roles.tertiaryContainer()),
            onTertiaryContainer = color(roles.onTertiaryContainer()),
            background = color(roles.background()),
            onBackground = color(roles.onBackground()),
            surface = color(roles.surface()),
            onSurface = color(roles.onSurface()),
            surfaceVariant = color(roles.surfaceVariant()),
            onSurfaceVariant = color(roles.onSurfaceVariant()),
            surfaceTint = color(roles.surfaceTint()),
            inverseSurface = color(roles.inverseSurface()),
            inverseOnSurface = color(roles.inverseOnSurface()),
            error = color(roles.error()),
            onError = color(roles.onError()),
            errorContainer = color(roles.errorContainer()),
            onErrorContainer = color(roles.onErrorContainer()),
            outline = color(roles.outline()),
            outlineVariant = color(roles.outlineVariant()),
            scrim = color(roles.scrim()),
            surfaceDim = color(roles.surfaceDim()),
            surfaceBright = color(roles.surfaceBright()),
            surfaceContainerLowest = color(roles.surfaceContainerLowest()),
            surfaceContainerLow = color(roles.surfaceContainerLow()),
            surfaceContainer = color(roles.surfaceContainer()),
            surfaceContainerHigh = color(roles.surfaceContainerHigh()),
            surfaceContainerHighest = color(roles.surfaceContainerHighest())
        )
    }
}
