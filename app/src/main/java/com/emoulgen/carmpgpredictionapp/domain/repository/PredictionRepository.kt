package com.emoulgen.carmpgpredictionapp.domain.repository

import com.emoulgen.carmpgpredictionapp.data.local.PredictionRecord
import kotlinx.coroutines.flow.Flow

interface PredictionRepository {
    suspend fun save(record: PredictionRecord)
    fun getHistory(): Flow<List<PredictionRecord>>
}
