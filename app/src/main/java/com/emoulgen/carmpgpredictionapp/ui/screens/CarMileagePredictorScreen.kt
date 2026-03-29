package com.emoulgen.carmpgpredictionapp.ui.screens

import androidx.compose.foundation.background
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.runtime.getValue
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.emoulgen.carmpgpredictionapp.data.getCarRecommendation
import com.emoulgen.carmpgpredictionapp.ui.navigation.Screen
import com.emoulgen.carmpgpredictionapp.ui.theme.Typography

@Composable
fun CarMileagePredictorScreen(
    navController: NavController,
    viewModel: CarMileagePredictorViewModel = viewModel()
) {
    val history by viewModel.predictionHistory.collectAsStateWithLifecycle()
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

            CarFeaturesForm(
                features = viewModel.features,
                validationErrors = viewModel.validationErrors,
                onFeaturesChanged = viewModel::updateFeatures
            )

            Spacer(Modifier.height(8.dp))

            Button(
                modifier = Modifier.fillMaxWidth(),
                onClick = { viewModel.predict() },
                enabled = !viewModel.isLoading
            ) {
                if (viewModel.isLoading) {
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

            viewModel.predictionResult?.let { result ->
                PredictionResultCard(result)

                FuelInsightsCard(
                    mpg = result,
                    milesPerYear = viewModel.milesPerYear,
                    fuelPricePerGallon = viewModel.fuelPricePerGallon,
                    onMilesChanged = viewModel::updateMilesPerYear,
                    onPriceChanged = viewModel::updateFuelPrice
                )

                val recommendation = getCarRecommendation(
                    result,
                    viewModel.features.origin1,
                    viewModel.features.origin2,
                    viewModel.features.origin3
                )
                CarRecommendationCard(
                    recommendation = recommendation,
                    onCarSelected = { car ->
                        navController.navigate(Screen.CarDetail.createRoute(car.name))
                    }
                )
            }

            PredictionHistoryList(records = history)
        }
    }
}
