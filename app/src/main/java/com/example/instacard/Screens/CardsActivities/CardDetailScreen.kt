package com.example.instacard.Screens.CardsActivities

import android.app.Activity
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Help
import androidx.compose.material.icons.filled.KeyboardArrowLeft
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import android.content.Context
import android.content.Intent
import android.media.Image
import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import com.example.instacard.Models.CardModel
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken


@Composable
fun CardDetailScreen(
    cards: List<CardModel>,
    CCImage: String?,
    SelCardType: String?,
    onCardSelected: (CardModel) -> Unit
) {

//    val activity = LocalContext.current as? Activity
//    val purple = Color(0xFF6A1B9A)
    val context = LocalContext.current
    var selCardTyp = SelCardType

    Column(
        modifier = Modifier
            .fillMaxSize()
            //.background(purple)
    ) {

        // ================= WHITE CONTENT =================
        Column(
            modifier = Modifier
                .fillMaxSize()
                //.clip(RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp))
                //.background(Color(0xFFF5F5F5))
                .padding(0.dp)
        ) {

            // BIG CARD
            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(20.dp),
                contentPadding = PaddingValues(bottom = 100.dp)
            ) {

                item {
                    // SMALL CARDS
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        items(cards) { card ->
                            val cardImage = loadImageFromAssets(card.cardImage)

                            Card(
                                modifier = Modifier
                                    .width(110.dp)
                                    .height(70.dp),
                                shape = RoundedCornerShape(12.dp),
                                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                                onClick = {
                                    selCardTyp = card.type2
                                    onCardSelected(card)   // 🔥 Send selected card back
                                }
                            ) {
                                Box(modifier = Modifier.fillMaxSize()
                                    ) {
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
                }

                val jsonString = """
                    [
                      { "id": 1, "cardImage": "images/png/tab1.png", "baseUrl": "https://instacard-pwa.vercel.app/manage-card/" },
                      { "id": 2, "cardImage": "images/png/tab2.png", "baseUrl": "https://instacard-pwa.vercel.app/card-detail/" },
                      { "id": 3, "cardImage": "images/png/tab3.png", "baseUrl": "https://instacard-pwa.vercel.app/make-online-payments" },
                      { "id": 4, "cardImage": "images/png/tab4.png", "baseUrl": "" },
                      { "id": 5, "cardImage": "images/png/tab5.png", "baseUrl": "https://instacard-pwa.vercel.app/link-physical-card" }
                    ]
                    """
                val type = object : TypeToken<List<CardModel>>() {}.type
                val featuresL: List<CardModel> = Gson().fromJson(jsonString, type)

                val filteredList = featuresL.filter { it.id <= 4 }

                items(filteredList.chunked(2)) { rowItems ->
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(16.dp),
                        modifier = Modifier.fillMaxWidth()
                            .clip(RoundedCornerShape(15.dp))
                    ) {
                        rowItems.forEach { feature ->
                            val cardImage = loadImageFromAssets(feature.cardImage)

                            Card(
                                onClick = {

                                    Log.d("Tag", "132, selCardTyp : "+selCardTyp)
                                    if(feature.baseUrl.isNotEmpty()) {
                                        val intent = Intent(context, WebViewActivity::class.java)
                                        if (feature.id == 1 || feature.id == 2) {
                                            intent.putExtra("url", feature.baseUrl + selCardTyp)
                                        } else {
                                            intent.putExtra("url", feature.baseUrl)
                                        }
                                        context.startActivity(intent)
                                    }
                                },
                                shape = RoundedCornerShape(15.dp),
                                modifier = Modifier
                                    .weight(1f)
                                    .height(90.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .padding(0.dp)
                                        .background(MaterialTheme.colorScheme.onSurfaceVariant)
                                        .clip(RoundedCornerShape(15.dp))
                                ) {
                                    cardImage?.let {
                                        Image(
                                            bitmap = it,
                                            contentDescription = "Card Image",
                                            contentScale = ContentScale.Crop,
                                            //contentScale = ContentScale.Fit,
                                            modifier = Modifier.fillMaxSize()
                                            .clip(RoundedCornerShape(15.dp))
                                        )
                                    }
                                }
                            }

                        }

                        if (rowItems.size == 1) {
                            Spacer(modifier = Modifier.weight(1f))
                        }
                    }
                }

                item {

                    val lastFeature = featuresL.getOrNull(4)

                    lastFeature?.let { feature ->

                        val cardImage = loadImageFromAssets(feature.cardImage)

                        Card(
                            onClick = {

                                Log.d("Tag", "132, selCardTyp : $selCardTyp")

                                if (feature.baseUrl.isNotEmpty()) {
                                    val intent = Intent(context, WebViewActivity::class.java)

                                    if (feature.id == 1 || feature.id == 2) {
                                        intent.putExtra("url", feature.baseUrl + selCardTyp)
                                    } else {
                                        intent.putExtra("url", feature.baseUrl)
                                    }

                                    context.startActivity(intent)
                                }
                            },
                            shape = RoundedCornerShape(20.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = Color.Transparent   // 🔥 IMPORTANT
                            ),
                            elevation = CardDefaults.cardElevation(
                                defaultElevation = 0.dp              // 🔥 remove shadow
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(90.dp)
                        ) {

                            Box(
                                modifier = Modifier.fillMaxSize()
                            ) {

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
            }
        }
    }
}


