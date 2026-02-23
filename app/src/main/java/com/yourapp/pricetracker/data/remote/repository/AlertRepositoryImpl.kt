package com.yourapp.pricetracker.data.remote.repository

import com.yourapp.pricetracker.data.local.database.dao.AlertDao
import com.yourapp.pricetracker.data.local.database.entity.AlertEntity
import com.yourapp.pricetracker.domain.repository.IAlertRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class AlertRepositoryImpl @Inject constructor(
    private val alertDao: AlertDao
) : IAlertRepository {
    override fun getActiveAlerts(): Flow<List<AlertEntity>> {
        return alertDao.getActiveAlerts()
    }

    override suspend fun deactivateAlert(alertId: String) {
        alertDao.deactivateAlert(alertId)
    }
}
