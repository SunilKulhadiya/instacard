package com.example.instacard.Screens.CardsActivities

import android.app.Activity
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.draw.clip
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.KeyboardArrowLeft
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.ui.platform.LocalContext
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EnterAmtScreen() {

    var amount by remember { mutableStateOf("") }
    val activity = LocalContext.current as? Activity
    var showBottomSheet by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF121212))
            .padding(horizontal = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Spacer(Modifier.height(40.dp))

        // Back button
        // 🔙 Back Button (Left)
        Box(
            modifier = Modifier
                .fillMaxWidth()
                //.padding(top = 0.dp, start = 20.dp, end = 20.dp)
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
//            Text(
//                text = "Instacard",
//                color = Color.White,
//                fontSize = 30.sp,
//                fontWeight = FontWeight.Normal,
//                modifier = Modifier.align(Alignment.Center)
//            )
        }

        Spacer(Modifier.height(20.dp))

        // Avatar
        Box(
            modifier = Modifier
                .size(70.dp)
                .clip(CircleShape)
                .background(Color(0xFFFF8C00)),
            contentAlignment = Alignment.Center
        ) {
            Text("NM", fontSize = 22.sp, fontWeight = FontWeight.Bold)
        }

        Spacer(Modifier.height(12.dp))

        // Name + verified
        Row(verticalAlignment = Alignment.CenterVertically) {

            Text(
                "Nirdesh Malik",
                color = Color.White,
                fontSize = 20.sp,
                fontWeight = FontWeight.SemiBold
            )

            Spacer(Modifier.width(6.dp))

            Icon(
                Icons.Default.CheckCircle,
                contentDescription = null,
                tint = Color(0xFF34C759),
                modifier = Modifier.size(18.dp)
            )
        }

        Spacer(Modifier.height(4.dp))

        Text("9876543210", color = Color.Gray)
        Text("nirdeshmalik@okaxis", color = Color.Gray)

        Spacer(Modifier.height(30.dp))

        // Amount
        Text(
            if (amount.isEmpty()) "₹0" else "₹$amount",
            fontSize = 42.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White
        )

        Text("Zero", color = Color.Gray)

        Spacer(Modifier.height(16.dp))

        // Add message button
        OutlinedButton(
            onClick = { },
            shape = RoundedCornerShape(14.dp),
            border = BorderStroke(1.dp, Color.Gray)
        ) {
            Text("+ Add Message", color = Color.White)
        }

        Spacer(Modifier.height(24.dp))

        // Proceed Button
        Button(
            onClick = {
                showBottomSheet = true
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(55.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF4A148C)
            ),
            shape = RoundedCornerShape(16.dp)
        ) {
            Text("Proceed", color = Color.White)
        }

        Spacer(Modifier.height(30.dp))

        NumericKeypad1(
            onNumberClick = { number ->
                amount += number
            },
            onDelete = {
                if (amount.isNotEmpty())
                    amount = amount.dropLast(1)
            }
        )
        if (showBottomSheet) {

            ModalBottomSheet(
                onDismissRequest = {
                    showBottomSheet = false
                },
                //containerColor = Color.White.copy(alpha = 0.95f),   // 🔥 glass base
                containerColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.95f),
                //scrimColor = Color.Black.copy(alpha = 0.45f),       // background dim
                scrimColor = Color.Transparent,
                shape = RoundedCornerShape(
                    topStart = 28.dp,
                    topEnd = 28.dp
                ),
                tonalElevation = 0.dp
            ) {

                // 🔹 Glass Container (this is the sheet surface)
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp)
                ) {
                    SelectBankScreen()
                }
            }
        }

    }
}

@Composable
fun NumericKeypad1(
    onNumberClick: (String) -> Unit,
    onDelete: () -> Unit
) {

    val numbers = listOf(
        "1","2","3",
        "4","5","6",
        "7","8","9",
        "","0","⌫"
    )

    Column(
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {

        numbers.chunked(3).forEach { row ->

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {

                row.forEach { key ->

                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(55.dp)
                            .clickable {
                                when (key) {
                                    "⌫" -> onDelete()
                                    "" -> {}
                                    else -> onNumberClick(key)
                                }
                            },
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = key,
                            color = Color.White,
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
            }
        }
    }
}