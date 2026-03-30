package com.emoulgen.carmpgpredictionapp.data.repository

import com.emoulgen.carmpgpredictionapp.data.local.PredictionDao
import com.emoulgen.carmpgpredictionapp.data.local.PredictionRecord
import com.emoulgen.carmpgpredictionapp.domain.repository.PredictionRepository
import kotlinx.coroutines.flow.Flow

class PredictionRepositoryImpl(
    private val dao: PredictionDao
) : PredictionRepository {

    override suspend fun save(record: PredictionRecord) = dao.insert(record)

    override fun getHistory(): Flow<List<PredictionRecord>> = dao.getAllRecords()
}
