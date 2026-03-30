package com.emoulgen.carmpgpredictionapp.ui.screens

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.emoulgen.carmpgpredictionapp.data.AppDatabase
import com.emoulgen.carmpgpredictionapp.data.PredictionRecord
import com.emoulgen.carmpgpredictionapp.domain.model.Features
import com.emoulgen.carmpgpredictionapp.predictions.CarMileagePredictor
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class CarMileagePredictorViewModel(application: Application) : AndroidViewModel(application) {

    private val predictor = CarMileagePredictor(application)
    private val dao = AppDatabase.getInstance(application).predictionDao()

    var features by mutableStateOf(Features())
        private set

    var validationErrors by mutableStateOf(emptyList<String>())
        private set

    var predictionResult by mutableStateOf<Float?>(null)
        private set

    var isLoading by mutableStateOf(false)
        private set

    var hasAttemptedPrediction by mutableStateOf(false)
        private set

    val predictionHistory: StateFlow<List<PredictionRecord>> = dao.getAllRecords()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = emptyList()
        )

    var milesPerYear by mutableStateOf("12000")
        private set

    var fuelPricePerGallon by mutableStateOf("3.50")
        private set

    fun updateFeatures(newFeatures: Features) {
        features = newFeatures
        if (hasAttemptedPrediction) {
            validationErrors = predictor.validateFeatures(newFeatures).errorMessage
        }
    }

    fun updateMilesPerYear(value: String) {
        milesPerYear = value
    }

    fun updateFuelPrice(value: String) {
        fuelPricePerGallon = value
    }

    fun predict() {
        hasAttemptedPrediction = true
        val validation = predictor.validateFeatures(features)
        validationErrors = validation.errorMessage

        if (!validation.isValid) return

        viewModelScope.launch {
            isLoading = true
            val result = withContext(Dispatchers.Default) {
                predictor.predictMileage(features)
            }
            predictionResult = result
            isLoading = false

            val rating = when {
                result > 25 -> "Excellent"
                result > 20 -> "Good"
                result > 15 -> "Average"
                else -> "Poor"
            }
            val origin = when {
                features.origin2 == 1f -> "European"
                features.origin3 == 1f -> "Japanese"
                else -> "American"
            }
            dao.insert(
                PredictionRecord(
                    timestamp = System.currentTimeMillis(),
                    cylinders = features.cylinders,
                    displacement = features.displacement,
                    horsepower = features.horsepower,
                    weight = features.weight,
                    acceleration = features.acceleration,
                    modelYear = features.modelYear,
                    origin = origin,
                    predictedMpg = result,
                    efficiencyRating = rating
                )
            )
        }
    }
}
