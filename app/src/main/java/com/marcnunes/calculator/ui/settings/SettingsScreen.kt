package com.marcnunes.calculator.ui.settings


import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import android.content.Context
import com.marcnunes.calculator.AppLanguage
import com.marcnunes.calculator.R
import com.marcnunes.calculator.ui.converter.Categories
import com.marcnunes.calculator.ui.theme.PaletteEngine
import com.marcnunes.calculator.ui.theme.ThemeMode

private val PRESET_HUES = listOf(0f, 30f, 55f, 120f, 165f, 210f, 260f, 300f, 330f)

private fun hueDistance(a: Float, b: Float): Float {
    val d = PaletteEngine.normalizeHue(a - b)
    return if (d > 180f) 360f - d else d
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun SettingsScreen(
    context: Context,
    themeMode: MutableState<ThemeMode>,
    hue: MutableState<Float>,
    cornerPct: MutableState<Int>,
    hiddenTools: MutableState<Set<String>>,
    onReset: () -> Unit,
    onThemeModeChange: (ThemeMode) -> Unit,
    onHueChange: (Float) -> Unit,
    onCornerChange: (Int) -> Unit,
    onHiddenToolsChange: (Set<String>) -> Unit
) {
    var draftMode by remember { mutableStateOf(themeMode.value) }
    var draftHue by remember { mutableStateOf(hue.value) }
    var showLanguage by remember { mutableStateOf(false) }
    val dirty = draftMode != themeMode.value || hueDistance(draftHue, hue.value) > 0.01f
    val currentLangTag = AppLanguage.current(context)
    val currentLangName = currentLangTag?.let { AppLanguage.LANGUAGES[it] } ?: stringResource(R.string.system_default)

    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp)) {
        Text(stringResource(R.string.tab_settings), fontSize = 22.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(16.dp))

        Text(stringResource(R.string.theme_mode), fontWeight = FontWeight.SemiBold)
        Spacer(Modifier.height(8.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            ThemeMode.entries.forEach { mode ->
                FilterChip(
                    selected = draftMode == mode,
                    onClick = { draftMode = mode },
                    label = { Text(stringResource(when (mode) { ThemeMode.LIGHT -> R.string.theme_light; ThemeMode.DARK -> R.string.theme_dark; ThemeMode.AUTO -> R.string.theme_auto })) }
                )
            }
        }


        Spacer(Modifier.height(20.dp))
        Text(stringResource(R.string.theme_color), fontWeight = FontWeight.SemiBold)
        Spacer(Modifier.height(12.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
            PRESET_HUES.forEach { presetHue ->
                val selected = hueDistance(draftHue, presetHue) <= 10f
                val seed = Color(PaletteEngine.seedColorFromHue(presetHue))
                Box(
                    Modifier
                        .size(32.dp)
                        .background(seed, CircleShape)
                        .clickable { draftHue = presetHue },
                    contentAlignment = Alignment.Center
                ) {
                    if (selected) Text("✓", color = if (seed.luminance() > 0.5f) Color.Black else Color.White)
                }
            }
        }
        Spacer(Modifier.height(12.dp))
        HueSlider(
            hue = draftHue,
            onHueChange = { draftHue = it }
        )
        Spacer(Modifier.height(8.dp))
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Box(Modifier.size(36.dp).background(Color(PaletteEngine.seedColorFromHue(draftHue)), CircleShape))
            Text(stringResource(R.string.theme_color_hint), fontSize = 13.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }

        Spacer(Modifier.height(12.dp))
        Button(
            onClick = {
                onThemeModeChange(draftMode)
                onHueChange(draftHue)
            },
            enabled = dirty,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(stringResource(R.string.apply_changes))
        }

        Spacer(Modifier.height(20.dp))
        Text(stringResource(R.string.key_rounding), fontWeight = FontWeight.SemiBold)
        Slider(value = cornerPct.value.toFloat(), onValueChange = { onCornerChange(it.toInt()) }, valueRange = 0f..100f)
        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            Box(
                Modifier.weight(1f).height(48.dp).background(
                    MaterialTheme.colorScheme.surfaceContainerHigh,
                    keyShapePreview(cornerPct.value)
                ),
                contentAlignment = Alignment.Center
            ) { Text("7", fontSize = 18.sp, color = MaterialTheme.colorScheme.onSurface) }
            Box(
                Modifier.weight(1f).height(48.dp).background(
                    MaterialTheme.colorScheme.secondaryContainer,
                    keyShapePreview(cornerPct.value)
                ),
                contentAlignment = Alignment.Center
            ) { Text("+", fontSize = 18.sp, color = MaterialTheme.colorScheme.onSecondaryContainer) }
            Box(
                Modifier.weight(1f).height(48.dp).background(
                    MaterialTheme.colorScheme.primary,
                    keyShapePreview(cornerPct.value)
                ),
                contentAlignment = Alignment.Center
            ) { Text("=", fontSize = 18.sp, color = MaterialTheme.colorScheme.onPrimary) }
        }

        Spacer(Modifier.height(24.dp))
        Text(stringResource(R.string.app_language), fontWeight = FontWeight.SemiBold)
        Spacer(Modifier.height(8.dp))
        OutlinedButton(onClick = { showLanguage = true }, modifier = Modifier.fillMaxWidth()) {
            Text(currentLangName, maxLines = 1)
        }

        Spacer(Modifier.height(24.dp))
        Text(stringResource(R.string.visible_conversions), fontWeight = FontWeight.SemiBold)
        Spacer(Modifier.height(4.dp))
        Text(stringResource(R.string.visible_conversions_hint), fontSize = 13.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Spacer(Modifier.height(8.dp))
        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Categories.tools.forEach { t ->
                val visible = t.key !in hiddenTools.value
                FilterChip(
                    selected = visible,
                    onClick = {
                        val updated = hiddenTools.value.toMutableSet()
                        if (visible) updated.add(t.key) else updated.remove(t.key)
                        onHiddenToolsChange(updated)
                    },
                    label = { Text(stringResource(t.nameRes)) }
                )
            }
        }

        Spacer(Modifier.height(24.dp))
        Button(onClick = onReset, modifier = Modifier.fillMaxWidth()) {
            Text(stringResource(R.string.reset_all))
        }
        Spacer(Modifier.height(24.dp))
    }

    if (showLanguage) {
        val currentLang = AppLanguage.current(context)
        AlertDialog(
            onDismissRequest = { showLanguage = false },
            title = { Text(stringResource(R.string.app_language)) },
            confirmButton = {
                TextButton(onClick = { showLanguage = false }) { Text(stringResource(R.string.ok)) }
            },
            text = {
                Column(Modifier.verticalScroll(rememberScrollState())) {
                    LanguageOption(
                        selected = currentLang == null,
                        label = stringResource(R.string.system_default)
                    ) { AppLanguage.apply(context, null) }
                    AppLanguage.LANGUAGES.forEach { (tag, name) ->
                        LanguageOption(selected = currentLang == tag, label = name) { AppLanguage.apply(context, tag) }
                    }
                }
            }
        )
    }
}

@Composable
private fun LanguageOption(selected: Boolean, label: String, onClick: () -> Unit) {
    Row(
        Modifier.fillMaxWidth().clickable { onClick() }.padding(vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        RadioButton(selected = selected, onClick = null)
        Spacer(Modifier.width(4.dp))
        Text(label)
    }
}

private fun keyShapePreview(cornerPct: Int): RoundedCornerShape =
    RoundedCornerShape(percent = (cornerPct / 2).coerceAtLeast(4))
