package com.example.instacard.Screens.CardsActivities

import android.app.Activity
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
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.ui.platform.LocalContext

@Composable
fun SelectBankScreen() {

    var selectedBank by remember { mutableStateOf("Axis Bank Debit") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF1E1E1E))
            .padding(16.dp)
    ) {

        Text(
            text = "Select bank",
            color = Color.White,
            fontSize = 20.sp
        )

        Spacer(Modifier.height(20.dp))

        DebitCardSection(selectedBank) {
            selectedBank = it
        }

        Spacer(Modifier.height(12.dp))
        CollapsedCard("Credit Cards")
        Spacer(Modifier.height(12.dp))
        CollapsedCard("Prepaid Cards")
        Spacer(Modifier.height(12.dp))
        CollapsedCard("Gift Cards")

        Spacer(Modifier.weight(1f))

        Button(
            onClick = {},
            modifier = Modifier
                .fillMaxWidth()
                .height(55.dp),
            shape = RoundedCornerShape(30.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF6A1B9A)
            )
        ) {
            Text("Pay Now", fontSize = 18.sp)
        }
    }
}
//---------
@Composable
fun DebitCardSection(
    selectedBank: String,
    onSelect: (String) -> Unit
) {

    Card(
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF2A2A2A)
        ),
        shape = RoundedCornerShape(20.dp)
    ) {

        Column(Modifier.padding(16.dp)) {

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {

                Text(
                    text = "💳",
                    fontSize = 20.sp
                )

                Spacer(Modifier.width(8.dp))

                Text(
                    text = "Debit Cards",
                    color = Color.White,
                    fontSize = 18.sp
                )
            }

            Spacer(Modifier.height(16.dp))

            BankRow(
                "Axis Bank Debit",
                selectedBank,
                onSelect
            )

            Divider(color = Color.Gray, thickness = 0.5.dp)

            BankRow(
                "HDFC Bank Debit",
                selectedBank,
                onSelect
            )
        }
    }
}
//------------
@Composable
fun BankRow(
    bankName: String,
    selectedBank: String,
    onSelect: (String) -> Unit
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onSelect(bankName) }
            .padding(vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Box(
            modifier = Modifier
                .size(40.dp)
                .background(Color.DarkGray, RoundedCornerShape(12.dp)),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = bankName.first().toString(),
                color = Color.White
            )
        }

        Spacer(Modifier.width(12.dp))

        Column(
            modifier = Modifier.weight(1f)
        ) {

            Text(
                text = bankName,
                color = Color.White,
                fontSize = 16.sp
            )

            Text(
                text = "Check Balance",
                color = Color(0xFFBB86FC),
                fontSize = 13.sp
            )
        }

        RadioButton(
            selected = bankName == selectedBank,
            onClick = { onSelect(bankName) },
            colors = RadioButtonDefaults.colors(
                selectedColor = Color(0xFFFF9800)
            )
        )
    }
}
//------------
@Composable
fun CollapsedCard(title: String) {

    Card(
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF2A2A2A)
        ),
        shape = RoundedCornerShape(20.dp)
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(18.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Text(
                text = "💳",
                fontSize = 18.sp
            )

            Spacer(Modifier.width(10.dp))

            Text(
                text = title,
                color = Color.White,
                fontSize = 17.sp,
                modifier = Modifier.weight(1f)
            )

            Text(
                text = "⌄",
                color = Color.White
            )
        }
    }
}
