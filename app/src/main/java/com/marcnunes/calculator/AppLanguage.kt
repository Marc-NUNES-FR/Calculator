package com.marcnunes.calculator

import android.app.Activity
import android.content.Context
import android.content.res.Configuration
import java.util.Locale

object AppLanguage {
    private const val PREFS = "calculator_prefs"
    private const val KEY = "app_language"

    val LANGUAGES = linkedMapOf(
        "ca-ES" to "Català",
        "de-DE" to "Deutsch",
        "en-US" to "English",
        "es-ES" to "Español",
        "fr-FR" to "Français",
        "it-IT" to "Italiano",
        "ja-JP" to "日本語",
        "ko-KR" to "한국어",
        "nl-NL" to "Nederlands",
        "no-NO" to "Norsk",
        "pl-PL" to "Polski",
        "pt-PT" to "Português",
        "ro-RO" to "Română",
        "ru-RU" to "Русский",
        "sv-SE" to "Svenska",
        "tr-TR" to "Türkçe",
        "uk-UA" to "Українська",
        "vi-VN" to "Tiếng Việt",
        "zh-CN" to "中文（简体）",
        "zh-TW" to "中文（繁體）"
    )

    fun current(context: Context): String? =
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).getString(KEY, null)

    fun wrap(context: Context): Context {
        val tag = current(context) ?: return context
        val locale = Locale.forLanguageTag(tag)
        Locale.setDefault(locale)
        val config = Configuration(context.resources.configuration)
        config.setLocale(locale)
        return context.createConfigurationContext(config)
    }

    fun apply(context: Context, tag: String?) {
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .edit().putString(KEY, tag).apply()
        (context as? Activity)?.recreate()
    }
}
