package com.example.instacard.Screens.CardsActivities

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent

class OnlinePaymentActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val cardId = intent.getStringExtra("cardId")
        Log.d("Tag", "13, cardId : "+cardId)

        setContent {
            MakeOnlinePayment(cardId)
        }
    }
}