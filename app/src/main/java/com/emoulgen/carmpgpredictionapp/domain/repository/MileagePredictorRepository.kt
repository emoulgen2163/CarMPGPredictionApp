package com.emoulgen.carmpgpredictionapp.domain.repository

import com.emoulgen.carmpgpredictionapp.domain.model.Features
import com.emoulgen.carmpgpredictionapp.domain.model.ValidateResults

interface MileagePredictorRepository {
    fun validate(features: Features): ValidateResults
    suspend fun predict(features: Features): Float
}
