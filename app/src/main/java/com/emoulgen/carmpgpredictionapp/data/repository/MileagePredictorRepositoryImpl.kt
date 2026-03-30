package com.emoulgen.carmpgpredictionapp.data.repository

import com.emoulgen.carmpgpredictionapp.data.source.CarMileagePredictor
import com.emoulgen.carmpgpredictionapp.domain.model.Features
import com.emoulgen.carmpgpredictionapp.domain.model.ValidateResults
import com.emoulgen.carmpgpredictionapp.domain.repository.MileagePredictorRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class MileagePredictorRepositoryImpl(
    private val predictor: CarMileagePredictor
) : MileagePredictorRepository {

    override fun validate(features: Features): ValidateResults =
        predictor.validateFeatures(features)

    override suspend fun predict(features: Features): Float =
        withContext(Dispatchers.Default) {
            predictor.predictMileage(features)
        }
}
