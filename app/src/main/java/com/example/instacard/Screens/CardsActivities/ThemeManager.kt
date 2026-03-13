package com.example.instacard.Screens.CardsActivities

import android.content.Context
import androidx.appcompat.app.AppCompatDelegate

object ThemeManager {

    const val LIGHT = 0
    const val DARK = 1

    fun applyTheme(mode: Int) {

        when (mode) {
            LIGHT -> AppCompatDelegate.setDefaultNightMode(
                AppCompatDelegate.MODE_NIGHT_NO
            )

            DARK -> AppCompatDelegate.setDefaultNightMode(
                AppCompatDelegate.MODE_NIGHT_YES
            )
        }
    }

    fun setThemeMode(context: Context, mode: Int) {
        val prefs = context.getSharedPreferences("theme", Context.MODE_PRIVATE)
        prefs.edit().putInt("mode", mode).apply()

        applyTheme(mode)
    }

    fun getThemeMode(context: Context): Int {
        val prefs = context.getSharedPreferences("theme", Context.MODE_PRIVATE)
        return prefs.getInt("mode", LIGHT)
    }
}