package com.emoulgen.carmpgpredictionapp.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface PredictionDao {
    @Insert
    suspend fun insert(record: PredictionRecord)

    @Query("SELECT * FROM prediction_history ORDER BY timestamp DESC")
    fun getAllRecords(): Flow<List<PredictionRecord>>
}
