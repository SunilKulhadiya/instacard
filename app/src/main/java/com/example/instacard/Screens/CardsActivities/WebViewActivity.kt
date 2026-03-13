package com.example.instacard.Screens.CardsActivities

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.interpolator.view.animation.FastOutSlowInInterpolator

class WebViewActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val url = intent.getStringExtra("url")
            ?: "https://instacard-pwa.vercel.app/"

        setContent {
//            WebViews(
//                url = url,
//                onBack = { finish() }
//            )

            pwaWebView(
                url = url,
                onBack = { finish() }
            )
        }

    }

}