package com.marcnunes.calculator.ui

import android.content.ComponentName
import android.content.Context
import android.content.SharedPreferences
import android.content.pm.PackageManager
import com.marcnunes.calculator.ui.theme.PaletteEngine

object LauncherIconManager {
    private const val PACKAGE = "com.marcnunes.calculator"
    private const val ALIAS_PREFIX = "$PACKAGE.MainActivity"
    private const val DEFAULT_ALIAS = "Default"
    private const val KEY_ICON_ALIAS = "icon_alias"

    private val PRESET_ALIASES = linkedMapOf(
        0f to "Red",
        30f to "Orange",
        55f to "Yellow",
        120f to "Green",
        165f to "Teal",
        210f to "Blue",
        260f to "Purple",
        300f to "Magenta",
        330f to "Pink"
    )

    fun applyHue(context: Context, prefs: SharedPreferences, hue: Float) {
        val alias = PRESET_ALIASES.entries.firstOrNull { (presetHue, _) ->
            hueDistance(hue, presetHue) < 0.01f
        }?.value ?: return
        enableAlias(context, prefs, alias)
    }

    fun reset(context: Context, prefs: SharedPreferences) {
        enableAlias(context, prefs, DEFAULT_ALIAS)
    }

    fun sync(context: Context, prefs: SharedPreferences) {
        val alias = prefs.getString(KEY_ICON_ALIAS, DEFAULT_ALIAS) ?: DEFAULT_ALIAS
        val cn = ComponentName(PACKAGE, "$ALIAS_PREFIX.$alias")
        if (context.packageManager.getComponentEnabledSetting(cn) != PackageManager.COMPONENT_ENABLED_STATE_ENABLED) {
            enableAlias(context, prefs, alias)
        }
    }

    private fun enableAlias(context: Context, prefs: SharedPreferences, alias: String) {
        val pm = context.packageManager
        (listOf(DEFAULT_ALIAS) + PRESET_ALIASES.values).forEach { name ->
            val cn = ComponentName(PACKAGE, "$ALIAS_PREFIX.$name")
            val state = if (name == alias) {
                PackageManager.COMPONENT_ENABLED_STATE_ENABLED
            } else {
                PackageManager.COMPONENT_ENABLED_STATE_DISABLED
            }
            pm.setComponentEnabledSetting(cn, state, PackageManager.DONT_KILL_APP)
        }
        prefs.edit().putString(KEY_ICON_ALIAS, alias).apply()
    }

    private fun hueDistance(a: Float, b: Float): Float {
        val d = PaletteEngine.normalizeHue(a - b)
        return if (d > 180f) 360f - d else d
    }
}
