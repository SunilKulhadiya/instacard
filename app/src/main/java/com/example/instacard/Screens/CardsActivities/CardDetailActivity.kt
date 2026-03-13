package com.example.instacard.Screens.CardsActivities

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.core.view.WindowCompat
import androidx.interpolator.view.animation.FastOutSlowInInterpolator

class CardDetailActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.decorView.translationY = window.decorView.height.toFloat()

        window.decorView.animate()
            .translationY(0f)
            .setDuration(350)
            .setInterpolator(FastOutSlowInInterpolator())
            .start()
    }

}