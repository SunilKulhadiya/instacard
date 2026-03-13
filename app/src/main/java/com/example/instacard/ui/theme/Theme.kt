package com.example.instacard.ui.theme

import androidx.compose.material3.*
import androidx.compose.runtime.Composable

private val LightColors = lightColorScheme(

//  Top App Bar
    primary = PurplePrimary,
    onPrimary = instaWhite,

//  Header
    secondary = PurplePrimary2,
    onSecondary = instaBlack,

//  Toggle
    background = instaWhite,
    onBackground = instaBlack,

//  button
    surface = PurplePrimary,
    onSurface = instaWhite,

//  body surface
    surfaceVariant = instaWhite,
    onSurfaceVariant = instaBlack,

    outline = instaLight2Grey
)

private val DarkColors = darkColorScheme(

//  Top App Bar
    primary = PurplePrimary,
    onPrimary = instaWhite,

//  Header
    secondary = instaDark2Grey,
    onSecondary = instaOffWhite,

//  Toggle
    background = instaBlack,
    onBackground = instaDark1Grey,

//  button
    surface = PurplePrimary3,
    onSurface = instaOffWhite,

//  body surface
    surfaceVariant = instaDark3Grey,
    onSurfaceVariant = instaLight2Grey,

    outline = instaGrey
)

@Composable
fun InstacardTheme(
    darkTheme: Boolean,
    content: @Composable () -> Unit
) {

    val colors = if (darkTheme) DarkColors else LightColors

    MaterialTheme(
        colorScheme = colors,
        typography = Typography(),
        content = content
    )
}