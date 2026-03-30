package com.emoulgen.carmpgpredictionapp.ui.screens

import androidx.compose.foundation.gestures.Orientation
import androidx.compose.foundation.gestures.scrollable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme.colorScheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.emoulgen.carmpgpredictionapp.domain.model.Features
import com.emoulgen.carmpgpredictionapp.ui.theme.Typography

@Composable
fun CarFeaturesForm(features: Features, validationErrors: List<String>, onFeaturesChanged: (Features) -> Unit) {

    // var selected by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {

        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                modifier = Modifier.padding(bottom = 16.dp),
                text = "Car Specifications",
                style = Typography.headlineSmall
            )

            // text fields
            FeatureTextField(
                label = "Cylinders",
                value = features.cylinders.toString(),
                placeholder = "4, 6, 8",
                hint = "Range: 3 – 8"
            ) {
                onFeaturesChanged(features.copy(cylinders = it.toFloatOrNull() ?: 6f))
            }

            FeatureTextField(
                label = "Displacement",
                value = features.displacement.toString(),
                placeholder = "100, 150, 200",
                hint = "Range: 68 – 455 cu in"
            ) {
                onFeaturesChanged(features.copy(displacement = it.toFloatOrNull() ?: 155f))
            }

            FeatureTextField(
                label = "Horsepower",
                value = features.horsepower.toString(),
                placeholder = "100, 150, 200",
                hint = "Range: 46 – 230 hp"
            ) {
                onFeaturesChanged(features.copy(horsepower = it.toFloatOrNull() ?: 93f))
            }

            FeatureTextField(
                label = "Acceleration (0 – 60 mph)",
                value = features.acceleration.toString(),
                placeholder = "5, 10, 15",
                hint = "Range: 8 – 25 sec"
            ) {
                onFeaturesChanged(features.copy(acceleration = it.toFloatOrNull() ?: 15f))
            }

            FeatureTextField(
                label = "Model Year",
                value = features.modelYear.toString(),
                placeholder = "76",
                hint = "Range: 70 – 82  (1970s–80s dataset)"
            ) {
                onFeaturesChanged(features.copy(modelYear = it.toFloatOrNull() ?: 70f))
            }

            FeatureTextField(
                label = "Weight",
                value = features.weight.toString(),
                placeholder = "2500",
                hint = "Range: 1,613 – 5,140 lbs"
            ) {
                onFeaturesChanged(features.copy(weight = it.toFloatOrNull() ?: 2500f))
            }

            Text(
                modifier = Modifier.padding(top = 8.dp, bottom = 8.dp),
                text = "Origin",
                style = Typography.titleMedium
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Absolute.SpaceEvenly
            ) {
                OriginChip(
                    text = "American",
                    selected = features.origin1 == 1f,
                ) {
                    onFeaturesChanged(
                        features.copy(
                            origin1 = 1f,
                            origin2 = 0f,
                            origin3 = 0f
                        )
                    )
                }

                OriginChip(
                    text = "European",
                    selected = features.origin2 == 1f,
                ) {
                    onFeaturesChanged(
                        features.copy(
                            origin1 = 0f,
                            origin2 = 1f,
                            origin3 = 0f
                        )
                    )
                }

                OriginChip(
                    text = "Japanese",
                    selected = features.origin3 == 1f,
                ) {
                    onFeaturesChanged(
                        features.copy(
                            origin1 = 0f,
                            origin2 = 0f,
                            origin3 = 1f
                        )
                    )
                }
            }
        }

        Spacer(Modifier.height(8.dp))

        if (validationErrors.isNotEmpty()){
            ValidationErrors(validationErrors)
        }

    }

}

@Composable
fun FeatureTextField(
    label: String,
    value: String,
    placeholder: String,
    hint: String = "",
    onValueChange: (String) -> Unit
) {
    Column(Modifier.fillMaxWidth()) {

        Text(
            modifier = Modifier.padding(top = 8.dp),
            text = label,
            style = Typography.bodyMedium,
            color = colorScheme.onSurface
        )

        TextField(
            modifier = Modifier.fillMaxWidth(),
            value = value,
            onValueChange = onValueChange,
            singleLine = true,
            placeholder = { Text(placeholder) },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            colors = TextFieldDefaults.colors(),
            supportingText = if (hint.isNotEmpty()) {
                { Text(hint, style = Typography.labelSmall, color = colorScheme.onSurfaceVariant) }
            } else null
        )
    }
}

@Composable
fun OriginChip(text: String, selected: Boolean, onClick: () -> Unit) {
    FilterChip(
        selected = selected,
        onClick = onClick,
        label = { Text(text) }
    )
}
