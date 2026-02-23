package com.yourapp.pricetracker.domain.repository

import com.yourapp.pricetracker.data.local.database.entity.AlertEntity
import kotlinx.coroutines.flow.Flow

interface IAlertRepository {
    fun getActiveAlerts(): Flow<List<AlertEntity>>
    suspend fun deactivateAlert(alertId: String)
}
