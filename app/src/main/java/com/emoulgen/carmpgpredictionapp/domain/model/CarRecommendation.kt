package com.emoulgen.carmpgpredictionapp.domain.model

data class CarRecommendation(
    val category: String,
    val description: String,
    val cars: List<CarDetail>
)
