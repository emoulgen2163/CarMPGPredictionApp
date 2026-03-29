package com.emoulgen.carmpgpredictionapp.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.emoulgen.carmpgpredictionapp.data.PredictionRecord
import com.emoulgen.carmpgpredictionapp.ui.theme.Typography
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun PredictionHistoryList(records: List<PredictionRecord>) {
    if (records.isEmpty()) return

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 20.dp, start = 8.dp, end = 8.dp, top = 8.dp),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(Modifier.padding(16.dp)) {
            Text("Prediction History", style = Typography.titleMedium)
            Spacer(Modifier.height(8.dp))
            records.forEachIndexed { index, record ->
                PredictionHistoryItem(record)
                if (index < records.lastIndex) {
                    HorizontalDivider()
                }
            }
        }
    }
}

@Composable
private fun PredictionHistoryItem(record: PredictionRecord) {
    val formattedDate = remember(record.timestamp) {
        SimpleDateFormat("MMM dd, HH:mm", Locale.getDefault()).format(Date(record.timestamp))
    }
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column {
            Text(formattedDate, style = Typography.bodySmall)
            Text(
                "${record.origin}  ·  ${record.modelYear.toInt()}  ·  ${record.cylinders.toInt()} cyl",
                style = Typography.bodySmall
            )
        }
        Column(horizontalAlignment = Alignment.End) {
            Text("${"%.1f".format(record.predictedMpg)} MPG", style = Typography.bodyMedium)
            Text(record.efficiencyRating, style = Typography.bodySmall)
        }
    }
}
