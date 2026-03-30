package com.emoulgen.carmpgpredictionapp.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "prediction_history")
data class PredictionRecord(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val timestamp: Long,
    val cylinders: Float,
    val displacement: Float,
    val horsepower: Float,
    val weight: Float,
    val acceleration: Float,
    val modelYear: Float,
    val origin: String,
    val predictedMpg: Float,
    val efficiencyRating: String
)
