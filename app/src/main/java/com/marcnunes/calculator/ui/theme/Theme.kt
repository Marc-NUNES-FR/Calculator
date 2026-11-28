package com.marcnunes.calculator.ui.theme


import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember

@Composable
fun CalculatorTheme(
    hue: Float,
    darkTheme: Boolean,
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = remember(hue, darkTheme) { PaletteEngine.colorScheme(hue, darkTheme) },
        content = content
    )
}

fun keyShape(cornerPct: Int): RoundedCornerShape {
    val p = cornerPct.coerceIn(0, 100) / 100f
    return RoundedCornerShape(percent = (p * 50).toInt().coerceAtLeast(4))
}
