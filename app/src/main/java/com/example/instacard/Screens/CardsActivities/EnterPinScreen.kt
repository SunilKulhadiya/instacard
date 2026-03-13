package com.example.instacard.Screens.CardsActivities

import android.app.Activity
import android.content.Intent
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import android.util.Log
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.KeyboardArrowLeft
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.material3.ButtonDefaults
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.draw.scale
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat
import kotlinx.coroutines.delay

@Composable
fun EnterPinScreen(cardId: String?) {

    val activity = LocalContext.current as? Activity
    var pin by remember { mutableStateOf("") }
    val context = LocalContext.current
    val cardImage = cardId?.let { loadImageFromAssets(it) }
    val view = LocalView.current


//    val cardImage = remember(cardId) {
//        loadImageFromAssets(context, cardId)
//    }

    Log.d("Tag", "134, cardImage : "+cardImage)

    SideEffect {
        val window = (view.context as Activity).window
        window.statusBarColor = android.graphics.Color.parseColor("#5A1186")

        WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = false
    }


    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF5A1186)) // Purple background
    ) {

        Column(
            modifier = Modifier.fillMaxSize()
        ) {

            // 🔹 Top Bar
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 30.dp, start = 20.dp, end = 20.dp)
            ) {

                // 🔙 Back Button (Left)
                IconButton(
                    onClick = { activity?.finish() },
                    modifier = Modifier
                        .size(40.dp)
                        .align(Alignment.CenterStart)
                ) {
                    Icon(
                        imageVector = Icons.Default.KeyboardArrowLeft,
                        contentDescription = "Back",
                        tint = Color.White,
                        modifier = Modifier.size(28.dp)
                    )
                }

                // 🏷 Center Title
                Text(
                    text = "Instacard",
                    color = Color.White,
                    fontSize = 30.sp,
                    fontWeight = FontWeight.Normal,
                    modifier = Modifier.align(Alignment.Center)
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            // 🔹 White Container
            Card(
                modifier = Modifier
                    .fillMaxSize(),
                shape = RoundedCornerShape(topStart = 25.dp, topEnd = 25.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFF2F2F2))
            ) {

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 15.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    Spacer(modifier = Modifier.height(15.dp))

                    Text(
                        text = "Enter PIN for Selected Instacard",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Medium
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    // 🔹 Card Preview Image
                    cardImage?.let {
                        Image(
                            bitmap = it,
                            contentDescription = "Card Image",
                            //contentScale = ContentScale.Crop,
                            contentScale = ContentScale.Fit,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(140.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = "Enter Your PIN",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Medium
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    // 🔹 PIN Boxes
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        repeat(4) { index ->
                            Box(
                                modifier = Modifier
                                    .size(60.dp)
                                    .border(
                                        2.dp,
                                        Color.Black,
                                        RoundedCornerShape(16.dp)
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                if (index < pin.length) {
                                    Box(
                                        modifier = Modifier
                                            .size(12.dp)
                                            .background(
                                                Color.Black,
                                                CircleShape
                                            )
                                    )
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(15.dp))

                    // 🔹 Continue Button
                    Button(
                        onClick = {
                            val intent = Intent(context, OnlinePaymentActivity::class.java)
                            intent.putExtra("cardId", cardId) // pass image name
                            context.startActivity(intent)
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(60.dp),
                        shape = RoundedCornerShape(50.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFF6A1B9A)
                        )
                    ) {
                        Text(
                            text = "Continue",
                            fontSize = 18.sp
                        )
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    Text(
                        text = "Forgot PIN ?",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold
                    )

                    Spacer(modifier = Modifier.height(15.dp))

                    // 🔹 Number Pad
                    NumericKeypad(
                        onNumberClick = {
                            if (pin.length < 4) {
                                pin += it
                            }
                        },
                        onDeleteClick = {
                            if (pin.isNotEmpty()) {
                                pin = pin.dropLast(1)
                            }
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun NumericKeypad(
    onNumberClick: (String) -> Unit,
    onDeleteClick: () -> Unit
) {

    val numbers = listOf(
        "1","2","3",
        "4","5","6",
        "7","8","9"
    )

    Column(
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        numbers.chunked(3).forEach { row ->
            Row(
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                modifier = Modifier.fillMaxWidth(),
            ) {
                row.forEach { number ->
                    KeyButton(number) { onNumberClick(number) }
                }
            }
        }

        // Last Row
        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier.fillMaxWidth(),
        ) {

            Spacer(modifier = Modifier.weight(1f))

            KeyButton("0") { onNumberClick("0") }

            IconButton(
                onClick = onDeleteClick,
                modifier = Modifier
                    .weight(1f)
                    .height(52.dp)
                    .border(1.dp, Color.Black, RoundedCornerShape(16.dp))
            ) {
                Icon(Icons.Default.Close, contentDescription = null)
            }
        }
    }
}

@Composable
fun RowScope.KeyButton(
    text: String,
    onClick: () -> Unit
) {
    var pressed by remember { mutableStateOf(false) }

    val scale by animateFloatAsState(
        targetValue = if (pressed) 0.92f else 1f,
        label = ""
    )

    Card(
        modifier = Modifier
            .weight(1f)
            .height(60.dp)
            .scale(scale),
        shape = RoundedCornerShape(20.dp),
        elevation = CardDefaults.cardElevation(6.dp),
        onClick = {
            pressed = true
            onClick()
        }
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.fillMaxSize()
        ) {
            Text(
                text = text,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }

    LaunchedEffect(pressed) {
        if (pressed) {
            delay(100)
            pressed = false
        }
    }
}

//fun loadImageFromAssets(
//    context: Context,
//    fileName: String?
//): ImageBitmap? {
//
//    if (fileName.isNullOrEmpty()) return null
//
//    return try {
//        context.assets.open(fileName).use { inputStream ->
//            BitmapFactory.decodeStream(inputStream)?.asImageBitmap()
//        }
//    } catch (e: Exception) {
//        Log.e("AssetError", "Error loading image: $fileName")
//        null
//    }
//}