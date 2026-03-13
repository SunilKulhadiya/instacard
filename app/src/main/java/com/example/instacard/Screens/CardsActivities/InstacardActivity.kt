package com.example.instacard.Screens.CardsActivities

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.core.view.WindowCompat
import com.example.instacard.ui.theme.InstacardTheme

class InstacardActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

//        WindowCompat.setDecorFitsSystemWindows(window, false)

        setContent {
            val darkMode =
                ThemeManager.getThemeMode(this) == ThemeManager.DARK
            InstacardTheme(darkTheme = darkMode){
                InstacardScreen()
            }
        }
    }
}
