package com.example.instacard

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import androidx.core.view.WindowCompat
import com.example.instacard.Screens.CardsActivities.ThemeManager
import com.example.instacard.Screens.CardsActivities.pwaWebView

class MainActivity : ComponentActivity() {

    private val requestCameraPermission =
        registerForActivityResult(ActivityResultContracts.RequestPermission()) { isGranted ->
            if (isGranted) {
                openCamera()
            } else {
                Toast.makeText(this, "Camera permission denied", Toast.LENGTH_SHORT).show()
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        ThemeManager.applyTheme(
            ThemeManager.getThemeMode(this)
        )
        super.onCreate(savedInstanceState)

        WindowCompat.setDecorFitsSystemWindows(window, true)
        //window.statusBarColor = android.graphics.Color.TRANSPARENT
        window.statusBarColor = android.graphics.Color.parseColor("#5A1186")

        checkCameraPermission()

        setContent {
            //MainScreen()
            pwaWebView(
                //url = "https://instacard-pwa.vercel.app",
                url = "https://instacard-pwa.vercel.app/instacard",
                onBack = { finish() }
            )
        }

    }

    private fun checkCameraPermission() {
        when {
            ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.CAMERA
            ) == PackageManager.PERMISSION_GRANTED -> {
                // Permission is already granted
                openCamera()
            }
            else -> {
                // Request permission
                requestCameraPermission.launch(Manifest.permission.CAMERA)
            }
        }
    }

    private fun openCamera() {
        //Toast.makeText(this, "Camera ready to use", Toast.LENGTH_SHORT).show()
        // You can now launch your camera intent here
    }

}
