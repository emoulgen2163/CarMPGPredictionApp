package com.emoulgen.carmpgpredictionapp.domain.repository

import com.emoulgen.carmpgpredictionapp.domain.model.CarDetail
import com.emoulgen.carmpgpredictionapp.domain.model.CarRecommendation

interface CarRepository {
    fun getCarByName(name: String): CarDetail?
    fun getRecommendation(mpg: Float, origin1: Float, origin2: Float, origin3: Float): CarRecommendation
}
