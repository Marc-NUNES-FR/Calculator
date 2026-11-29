package com.marcnunes.calculator.ui.settings


import androidx.compose.foundation.Canvas
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.dp
import com.marcnunes.calculator.ui.theme.PaletteEngine

@Composable
fun HueSlider(
    hue: Float,
    onHueChange: (Float) -> Unit,
    modifier: Modifier = Modifier
) {
    val rainbow = remember {
        List(13) { i ->
            Color(android.graphics.Color.HSVToColor(floatArrayOf(i * 30f, 1f, 1f)))
        }
    }
    val activeColor = remember(hue) {
        Color(android.graphics.Color.HSVToColor(floatArrayOf(PaletteEngine.normalizeHue(hue), 1f, 1f)))
    }
    val trackHeight = 36.dp

    Canvas(
        modifier
            .fillMaxWidth()
            .height(trackHeight)
            .pointerInput(Unit) {
                detectTapGestures { offset ->
                    onHueChange(((offset.x / size.width).coerceIn(0f, 1f)) * 360f)
                }
            }
            .pointerInput(Unit) {
                detectHorizontalDragGestures(
                    onDragStart = { offset ->
                        onHueChange(((offset.x / size.width).coerceIn(0f, 1f)) * 360f)
                    },
                    onHorizontalDrag = { change, _ ->
                        change.consume()
                        onHueChange(((change.position.x / size.width).coerceIn(0f, 1f)) * 360f)
                    }
                )
            }
    ) {
        val corner = trackHeight.toPx() / 2f
        drawRoundRect(
            brush = Brush.horizontalGradient(rainbow),
            cornerRadius = CornerRadius(corner, corner),
            size = Size(size.width, trackHeight.toPx())
        )
        val cursorX = (PaletteEngine.normalizeHue(hue) / 360f) * size.width
        val cursorY = size.height / 2f
        drawCircle(
            color = Color.White,
            radius = corner * 0.72f,
            center = Offset(cursorX, cursorY)
        )
        drawCircle(
            color = activeColor,
            radius = corner * 0.52f,
            center = Offset(cursorX, cursorY)
        )
    }
}
