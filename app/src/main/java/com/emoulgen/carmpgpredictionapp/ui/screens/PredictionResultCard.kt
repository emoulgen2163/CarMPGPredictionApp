package com.emoulgen.carmpgpredictionapp.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.emoulgen.carmpgpredictionapp.ui.theme.Typography

@Composable
fun PredictionResultCard(mpg: Float) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(bottom = 20.dp, start = 8.dp, end = 8.dp, top = 8.dp),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(Modifier.padding(16.dp)) {
            Text(
                text = "Predicted Mileage",
                style = Typography.titleMedium
            )

            Spacer(Modifier.height(8.dp))

            Text(
                text = "$mpg MPG",
                style = Typography.headlineLarge
            )

            Spacer(Modifier.height(8.dp))

            // fuel efficiency rating
            val efficiency = when{
                mpg > 15 -> "Average"
                mpg > 20 -> "Good"
                mpg > 25 -> "Excellent"
                else -> "Poor"
            }
            Text(
                text = "Fuel Efficiency Rating: $efficiency",
                style = Typography.titleMedium
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PredictionResultCardPreview() {
    PredictionResultCard(0f)
}