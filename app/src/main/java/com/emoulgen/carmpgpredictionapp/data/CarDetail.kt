package com.emoulgen.carmpgpredictionapp.data

data class CarDetail(
    val name: String,
    val brand: String,
    val modelYearRange: String,
    val origin: String,
    val cylinders: Int,
    val displacement: String,
    val typicalMpg: String,
    val imageUrl: String,
    val description: String
)
