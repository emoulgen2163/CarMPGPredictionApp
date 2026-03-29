package com.emoulgen.carmpgpredictionapp.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.emoulgen.carmpgpredictionapp.ui.theme.Typography

@Composable
fun FuelInsightsCard(
    mpg: Float,
    milesPerYear: String,
    fuelPricePerGallon: String,
    onMilesChanged: (String) -> Unit,
    onPriceChanged: (String) -> Unit
) {
    val miles = milesPerYear.toFloatOrNull()
    val price = fuelPricePerGallon.toFloatOrNull()

    val annualCost = remember(mpg, miles, price) {
        if (miles != null && price != null && mpg > 0f)
            (miles / mpg) * price
        else null
    }

    val co2PerMile = remember(mpg) {
        if (mpg > 0f) 8887f / mpg else null
    }

    val annualCo2Kg = remember(co2PerMile, miles) {
        if (co2PerMile != null && miles != null)
            (co2PerMile * miles) / 1000f
        else null
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 20.dp, start = 8.dp, end = 8.dp, top = 8.dp),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(Modifier.padding(16.dp)) {
            Text("Fuel & Emissions Estimate", style = Typography.titleMedium)

            Spacer(Modifier.height(12.dp))

            // Input row
            Row(Modifier.fillMaxWidth()) {
                OutlinedTextField(
                    value = milesPerYear,
                    onValueChange = onMilesChanged,
                    label = { Text("Miles / year") },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier.weight(1f)
                )
                Spacer(Modifier.width(8.dp))
                OutlinedTextField(
                    value = fuelPricePerGallon,
                    onValueChange = onPriceChanged,
                    label = { Text("$ / gallon") },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(Modifier.height(16.dp))

            // Fuel cost result
            InsightRow(
                label = "Estimated annual fuel cost",
                value = if (annualCost != null) "${"$%,.0f".format(annualCost)}" else "—"
            )

            HorizontalDivider(Modifier.padding(vertical = 8.dp))

            // CO₂ results
            InsightRow(
                label = "CO₂ per mile",
                value = if (co2PerMile != null) "${"%.0f".format(co2PerMile)} g/mile" else "—"
            )

            Spacer(Modifier.height(4.dp))

            InsightRow(
                label = "Annual CO₂ (at ${milesPerYear} mi)",
                value = if (annualCo2Kg != null) "${"%.0f".format(annualCo2Kg)} kg" else "—"
            )
        }
    }
}

@Composable
private fun InsightRow(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
    ) {
        Text(
            text = label,
            style = Typography.bodyMedium,
            modifier = Modifier.weight(1f)
        )
        Text(
            text = value,
            style = Typography.bodyMedium,
            fontWeight = FontWeight.SemiBold
        )
    }
}
