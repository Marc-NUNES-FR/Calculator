package com.marcnunes.calculator.ui

import android.content.Context
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import com.marcnunes.calculator.R
import com.marcnunes.calculator.ui.calculator.CalculatorScreen
import com.marcnunes.calculator.ui.converter.ConverterScreen
import com.marcnunes.calculator.ui.settings.SettingsScreen
import com.marcnunes.calculator.ui.theme.CalculatorTheme
import com.marcnunes.calculator.ui.theme.PaletteEngine
import com.marcnunes.calculator.ui.theme.ThemeMode

private enum class Tab(val labelRes: Int) {
    CALCULATOR(R.string.tab_calculator),
    CONVERTER(R.string.tab_converter),
    SETTINGS(R.string.tab_settings)
}


@Composable
fun CalculatorApp(context: Context) {
    val prefs = remember { context.getSharedPreferences("calculator_prefs", Context.MODE_PRIVATE) }
    val tab = remember { mutableStateOf(Tab.CALCULATOR) }
    val themeMode = remember {
        mutableStateOf(
            runCatching { ThemeMode.valueOf(prefs.getString("theme_mode", ThemeMode.AUTO.name) ?: ThemeMode.AUTO.name) }
                .getOrDefault(ThemeMode.AUTO)
        )
    }
    val hue = remember {
        mutableStateOf(
            when {
                prefs.contains("theme_hue") -> prefs.getFloat("theme_hue", PaletteEngine.DEFAULT_HUE)
                prefs.contains("accent_color") -> PaletteEngine.hueFromSeedColor(prefs.getInt("accent_color", 0xFF00BCD4.toInt()))
                else -> PaletteEngine.DEFAULT_HUE
            }
        )
    }
    val cornerPct = remember { mutableStateOf(prefs.getInt("corner_pct", 50)) }
    val hiddenTools = remember {
        mutableStateOf(prefs.getStringSet("hidden_tools", emptySet())?.toSet() ?: emptySet<String>())
    }
    LaunchedEffect(Unit) { LauncherIconManager.sync(context, prefs) }
    val systemDark = isSystemInDarkTheme()
    val darkTheme = when (themeMode.value) {
        ThemeMode.LIGHT -> false
        ThemeMode.DARK -> true
        ThemeMode.AUTO -> systemDark
    }

    fun applyThemeMode(mode: ThemeMode) {
        themeMode.value = mode
        prefs.edit().putString("theme_mode", mode.name).apply()
    }

    fun applyHue(value: Float) {
        hue.value = value
        prefs.edit().putFloat("theme_hue", value).apply()
        LauncherIconManager.applyHue(context, prefs, value)
    }

    fun applyHiddenTools(value: Set<String>) {
        hiddenTools.value = value
        prefs.edit().putStringSet("hidden_tools", value).apply()
    }


    CalculatorTheme(hue = hue.value, darkTheme = darkTheme) {
        Surface(modifier = Modifier.fillMaxSize()) {
            Column(modifier = Modifier.fillMaxSize().statusBarsPadding().navigationBarsPadding()) {
                Box(Modifier.weight(1f)) {
                    when (tab.value) {
                        Tab.CALCULATOR -> CalculatorScreen(context = context, cornerPct = cornerPct.value)
                        Tab.CONVERTER -> ConverterScreen(context = context, hiddenTools = hiddenTools.value)
                        Tab.SETTINGS -> SettingsScreen(
                            context = context,
                            themeMode = themeMode,
                            hue = hue,
                            cornerPct = cornerPct,
                            hiddenTools = hiddenTools,
                            onReset = {
                                applyThemeMode(ThemeMode.AUTO)
                                applyHue(PaletteEngine.DEFAULT_HUE)
                                LauncherIconManager.reset(context, prefs)
                                cornerPct.value = 50
                                prefs.edit().putInt("corner_pct", 50).apply()
                                applyHiddenTools(emptySet())
                            },
                            onThemeModeChange = { applyThemeMode(it) },
                            onHueChange = { applyHue(it) },
                            onCornerChange = { p -> cornerPct.value = p; prefs.edit().putInt("corner_pct", p).apply() },
                            onHiddenToolsChange = { applyHiddenTools(it) }
                        )
                    }
                }
                TabRow(selectedTabIndex = tab.value.ordinal) {
                    Tab.entries.forEach { t ->
                        Tab(
                            selected = tab.value == t,
                            onClick = { tab.value = t },
                            icon = {
                                Icon(
                                    painterResource(
                                        when (t) {
                                            Tab.CALCULATOR -> R.drawable.ic_tab_calculator
                                            Tab.CONVERTER -> R.drawable.ic_tab_converter
                                            Tab.SETTINGS -> R.drawable.ic_tab_settings
                                        }
                                    ),
                                    contentDescription = stringResource(t.labelRes)
                                )
                            }
                        )
                    }
                }
            }
        }
    }
}
