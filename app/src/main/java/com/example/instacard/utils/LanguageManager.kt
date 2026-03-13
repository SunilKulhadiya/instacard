package com.example.instacard.utils

import android.content.Context
import android.content.SharedPreferences
import android.content.res.Configuration
import java.util.Locale

object LanguageManager {

    private const val PREF_NAME = "app_language_pref"
    private const val KEY_LANGUAGE = "language"

    fun setLanguage(context: Context, lang: String) {
        val prefs: SharedPreferences =
            context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)

        prefs.edit().putString(KEY_LANGUAGE, lang).apply()
    }

    fun getLanguage(context: Context): String {
        val prefs: SharedPreferences =
            context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)

        return prefs.getString(KEY_LANGUAGE, "en") ?: "en"
    }

    fun setLocale(context: Context): Context {

        val lang = getLanguage(context)

        val locale = Locale(lang)
        Locale.setDefault(locale)

        val config = Configuration(context.resources.configuration)
        config.setLocale(locale)

        return context.createConfigurationContext(config)
    }
}