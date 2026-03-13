package com.example.instacard.Models

data class CardModel(
    val id: Int,
    val cardName: String,
    val cardHolder: String,
    val cardNumber: String,
    val expiry: String,
    val balance: Double,
    val cardProperty: String,
    val type: String,
    val type2: String,
    val backgroundColor: String,
    val cardLogo: String,
    val colorHex: Long,
    val cardImage: String,
    val isPreviousUsed: String,
    val previousUsedCount: Int,
    val baseUrl: String
)
