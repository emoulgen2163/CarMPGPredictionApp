package com.emoulgen.carmpgpredictionapp.ui.screens

import android.content.Context
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.emoulgen.carmpgpredictionapp.data.Features
import com.emoulgen.carmpgpredictionapp.predictions.CarMileagePredictor
import com.emoulgen.carmpgpredictionapp.ui.theme.Typography

@Composable
fun CarMileagePredictorScreen(context: Context? = null) {

    // variables (state management)
    var validationErrors by remember { mutableStateOf(emptyList<String>()) }

    // default car features
    var features by remember { mutableStateOf(Features()) }

    val appContext = context ?: LocalContext.current.applicationContext
    
    val predictor = remember { CarMileagePredictor(appContext) }
    
    var predictionResults by remember { mutableStateOf<Float?>(null) }
    var isLoading by remember { mutableStateOf(false) }

    Surface(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.linearGradient(
                    colors = listOf(
                        Color(0xff0bdc54),
                        Color(0xFF1177C9),
                        Color(0xff009688)
                    ),
                    start = Offset(0f, 0f),
                    end = Offset(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY)
                )
            ),
        color = Color.Transparent
    ) {
        Column(
            modifier = Modifier
                .padding(top = 40.dp, start = 16.dp, end = 16.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Card(
                modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFF1177C9),
                    contentColor = Color.White
                ),
                elevation = CardDefaults.cardElevation(4.dp)
            ) {
                Text(
                    modifier = Modifier.fillMaxWidth().padding(16.dp),
                    text = "Car Mileage Predictor App",
                    style = Typography.titleLarge,
                    textAlign = TextAlign.Center,
                )
            }

            // input form
            CarFeaturesForm(
                features = features,
                validationErrors = validationErrors
            ) {
                features = it
            }

            Spacer(Modifier.height(8.dp))

            // predict button
            Button(
                modifier = Modifier.fillMaxWidth(),
                onClick = {
                    val validation = predictor.validateFeatures(features)
                    validationErrors = validation.errorMessage
                    
                    if (validation.isValid){
                        isLoading = true
                        predictionResults = predictor.predictMileage(features)
                        isLoading = false
                    }
                },
                enabled = !isLoading
            ) {
                if (isLoading){
                    CircularProgressIndicator(
                        modifier = Modifier.size(16.dp),
                        color = MaterialTheme.colorScheme.onPrimary
                    )

                    Spacer(Modifier.width(8.dp))

                    Text("Predicting...")
                } else {
                    Text("Predict the mileage")
                }
            }

            predictionResults?.let { result ->
                PredictionResultCard(result)
            }

        }
    }
}

@Preview
@Composable
fun CarMileagePredictorScreenPreview() {
    CarMileagePredictorScreen()
}