package com.example.instacard.Screens.CardsActivities

import android.app.Activity
import android.content.Intent
import android.util.Log
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
//import androidx.compose.foundation.layout.FlowRowScopeInstance.weight
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowLeft
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.view.WindowCompat

@Composable
fun MakeOnlinePayment(cardId: String?) {

    val purple = Color(0xFF5A1186)
    val activity = LocalContext.current as? Activity
    val cardImage = cardId?.let { loadImageFromAssets(it) }
    val view = LocalView.current

    SideEffect {
        val window = (view.context as Activity).window
        window.statusBarColor = android.graphics.Color.parseColor("#5A1186")

        WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = false
    }


    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(purple) // Purple background
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                //.background(Color(0xFFF4F4F4))
        ) {

            // 🔥 Top App Bar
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

            // 🔥 Main Card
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

                    cardImage?.let {
                        Image(
                            bitmap = it,
                            contentDescription = "Card Image",
                            //contentScale = ContentScale.Crop,
                            contentScale = ContentScale.Fit,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(220.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = "Tap to make online payments",
                        modifier = Modifier.fillMaxWidth(),
                        textAlign = TextAlign.Center,
                        fontSize = 14.sp
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    // 🔥 3 Feature Cards
                    val features = listOf(
                        "images/png/MOP1.png",
                        "images/png/MOP2.png",
                        "images/png/MOP3.png",
                    )

                    // SMALL CARDS
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        items(features) { card ->
                            val cardImage = loadImageFromAssets(card)

                            Card(
                                modifier = Modifier
                                    .width(110.dp)
                                    .height(70.dp),
                                shape = RoundedCornerShape(12.dp),
                                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                                onClick = {
                                    //onCardSelected(card)   // 🔥 Send selected card back
                                }
                            ) {
                                Box(modifier = Modifier.fillMaxSize()) {
                                    // Use Image or AsyncImage to load from "images/png/Instacard8.png"
                                    // If using Coil, it would be AsyncImage(model = card.cardImage, ...)
                                    cardImage?.let {
                                        Image(
                                            bitmap = it,
                                            contentDescription = "Card Image",
                                            contentScale = ContentScale.Crop,
                                            modifier = Modifier.fillMaxSize()
                                        )
                                    }
                                }
                            }
                        }
                    }

                    val griddata = listOf(
                        "images/png/MOP4.png",
                        "images/png/MOP5.png",
                    )

                    griddata.chunked(2).forEach { rowItems ->

                        Row(
                            horizontalArrangement = Arrangement.spacedBy(16.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 8.dp)
                        ) {

                            rowItems.forEach { feature ->
                                val cardImage = loadImageFromAssets(feature)

                                Card(
                                    onClick = {
//                                        val intent = Intent(activity, EnterPinActivity::class.java)
//                                        intent.putExtra("cardId", cardId)
//                                        activity?.startActivity(intent)
                                    },
                                    shape = RoundedCornerShape(20.dp),
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(95.dp)
                                ) {
                                    cardImage?.let {
                                        Image(
                                            bitmap = it,
                                            contentDescription = null,
                                            contentScale = ContentScale.Crop,
                                            modifier = Modifier.fillMaxSize()
                                        )
                                    }
                                }
                            }

                            // If odd number of items
                            if (rowItems.size == 1) {
                                Spacer(modifier = Modifier.weight(1f))
                            }
                        }
                    }
                }
            }
        }
    }
}
//-------------------
@Composable
fun FeatureCard(title: String) {

    Card(
        modifier = Modifier
//            .weight(1f)
            .height(110.dp),
        shape = RoundedCornerShape(18.dp),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            Icon(
                imageVector = Icons.Default.Settings,
                contentDescription = null,
                tint = Color(0xFF6A1B9A)
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = title,
                textAlign = TextAlign.Center,
                fontSize = 13.sp
            )
        }
    }
}
//-----------------
@Composable
fun WideActionCard(title: String) {

    Card(
        modifier = Modifier
            .height(80.dp),
        shape = RoundedCornerShape(18.dp),
        border = BorderStroke(1.dp, Color.LightGray),
        elevation = CardDefaults.cardElevation(0.dp)
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.fillMaxSize()
        ) {
            Text(
                text = title,
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium
            )
        }
    }
}