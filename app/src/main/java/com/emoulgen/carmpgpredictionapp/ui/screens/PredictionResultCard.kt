package com.emoulgen.carmpgpredictionapp.ui.screens

import android.content.Intent
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.emoulgen.carmpgpredictionapp.ui.theme.Typography

@Composable
fun PredictionResultCard(mpg: Float) {
    val context = LocalContext.current
    val efficiency = when {
        mpg > 25 -> "Excellent"
        mpg > 20 -> "Good"
        mpg > 15 -> "Average"
        else -> "Poor"
    }

    Card(
        modifier = Modifier.fillMaxWidth().padding(bottom = 20.dp, start = 8.dp, end = 8.dp, top = 8.dp),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Predicted Mileage",
                    style = Typography.titleMedium,
                    modifier = Modifier.weight(1f)
                )
                IconButton(onClick = {
                    val shareIntent = Intent(Intent.ACTION_SEND).apply {
                        type = "text/plain"
                        putExtra(
                            Intent.EXTRA_TEXT,
                            "My car specs predict ${"%.1f".format(mpg)} MPG — $efficiency fuel efficiency!"
                        )
                    }
                    context.startActivity(Intent.createChooser(shareIntent, "Share prediction"))
                }) {
                    Icon(Icons.Default.Share, contentDescription = "Share")
                }
            }

            Spacer(Modifier.height(8.dp))

            Text(
                text = "${"%.1f".format(mpg)} MPG",
                style = Typography.headlineLarge
            )

            Spacer(Modifier.height(8.dp))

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