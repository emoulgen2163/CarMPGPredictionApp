package com.emoulgen.carmpgpredictionapp.domain.model

data class Features(
    val cylinders: Float = 6f,
    val displacement: Float = 155f,
    val horsepower: Float = 93f,
    val weight: Float = 2500f,
    val acceleration: Float = 15f,
    val modelYear: Float = 70f,
    var origin1: Float = 1f, // american
    var origin2: Float = 0f, // european
    var origin3: Float = 0f  // japanese
)

data class ValidateResults(
    val isValid: Boolean,
    val errorMessage: List<String> = emptyList()
)
