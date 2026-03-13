package com.example.instacard.Screens.CardsActivities

import android.app.Activity
import android.graphics.Bitmap
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import android.view.ViewGroup
import android.webkit.WebChromeClient
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.DisposableEffect
import androidx.compose.ui.viewinterop.AndroidView
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat

@Composable
fun pwaWebView(
    url: String,
    onBack: () -> Unit
) {

    val context = LocalContext.current
    val view = LocalView.current
    val bottomBarHeight = getBottomBarHeightDp()

    SideEffect {
        val window = (view.context as Activity).window
        window.statusBarColor = android.graphics.Color.parseColor("#5A1186")

        val controller = WindowCompat.getInsetsController(window, view)
        controller.isAppearanceLightStatusBars = false
    }

//    DisposableEffect(Unit) {
//        val window = (view.context as Activity).window
//        window.statusBarColor = android.graphics.Color.parseColor("#5A1186")
//
//        val controller = WindowCompat.getInsetsController(window, view)
//        controller.isAppearanceLightStatusBars = false
//
//        onDispose { }
//    }

    var isLoading by remember { mutableStateOf(true) }

    // Enable debugging (remove in release)
    WebView.setWebContentsDebuggingEnabled(true)

    // Create WebView safely
    val webView = remember {
        WebView(context).apply {

            layoutParams = ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.MATCH_PARENT
            )

            setBackgroundColor(android.graphics.Color.WHITE)

            settings.apply {
                javaScriptEnabled = true
                domStorageEnabled = true
                allowFileAccess = true
                allowContentAccess = true
                mediaPlaybackRequiresUserGesture = false
                javaScriptCanOpenWindowsAutomatically = true
                mixedContentMode = WebSettings.MIXED_CONTENT_ALWAYS_ALLOW
                cacheMode = WebSettings.LOAD_DEFAULT

                // IMPORTANT: Real mobile browser user agent
                userAgentString =
                    "Mozilla/5.0 (Linux; Android 10; Mobile) AppleWebKit/537.36 Chrome/120.0.0.0 Mobile Safari/537.36"
            }

            webChromeClient = WebChromeClient()

            webViewClient = object : WebViewClient() {

                override fun onPageStarted(
                    view: WebView?,
                    url: String?,
                    favicon: Bitmap?
                ) {
                    isLoading = true
                }

                override fun onPageFinished(
                    view: WebView?,
                    url: String?
                ) {
                    isLoading = false
                }
            }

            loadUrl(url)
        }
    }

    // Destroy WebView when leaving screen (memory safe)
    DisposableEffect(Unit) {
        onDispose {
            webView.stopLoading()
            webView.destroy()
        }
    }

    // UI
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(bottom = bottomBarHeight)
            //.systemBarsPadding()
    ) {

        AndroidView(
            factory = { webView },
            modifier = Modifier.fillMaxSize()
        )

        if (isLoading) {
            CircularProgressIndicator(
                modifier = Modifier.align(Alignment.Center),
                color = Color(0xFF5A1186)
            )
        }
    }

}

@Composable
fun getBottomBarHeightDp() = WindowInsets.navigationBars
    .asPaddingValues()
    .calculateBottomPadding()