package com.emoulgen.carmpgpredictionapp.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.emoulgen.carmpgpredictionapp.ui.theme.Typography

@Composable
fun ValidationErrors(errors: List<String>) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(8.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.errorContainer
        )
    ) {
        Column(Modifier.padding(16.dp)) {
            Text(
                text = "Please fix the following:",
                style = Typography.titleSmall,
                color = MaterialTheme.colorScheme.onErrorContainer
            )

            Spacer(Modifier.height(8.dp))

            errors.forEach { error ->
                Text(
                    modifier = Modifier.padding(vertical = 2.dp),
                    text = ". $error",
                    style = Typography.bodySmall,
                    color = MaterialTheme.colorScheme.onErrorContainer
                )
            }
        }


    }
}