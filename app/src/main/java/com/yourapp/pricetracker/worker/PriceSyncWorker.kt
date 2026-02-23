package com.yourapp.pricetracker.worker

import android.content.Context
import androidx.hilt.work.HiltWorker
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.yourapp.pricetracker.core.util.NotificationHelper
import com.yourapp.pricetracker.data.local.database.dao.AlertDao
import com.yourapp.pricetracker.data.local.database.entity.AlertType
import com.yourapp.pricetracker.domain.repository.IPriceRepository
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject
import kotlinx.coroutines.flow.first

@HiltWorker
class PriceSyncWorker @AssistedInject constructor(
    @Assisted private val context: Context,
    @Assisted params: WorkerParameters,
    private val priceRepository: IPriceRepository,
    private val alertDao: AlertDao
) : CoroutineWorker(context, params) {

    override suspend fun doWork(): Result {
        return try {
            val alerts = alertDao.getActiveAlerts().first()
            if (alerts.isEmpty()) return Result.success()

            alerts.groupBy { it.symbol }.forEach { (symbol, symbolAlerts) ->
                val currentPrice = try {
                    priceRepository.fetchLatestPrice(symbol).current
                } catch (e: Exception) { 0.0 }

                if (currentPrice > 0.0) {
                    symbolAlerts.forEach { alert ->
                        val triggered = when (alert.alertType) {
                            AlertType.PRICE_ABOVE -> currentPrice >= alert.targetValue
                            AlertType.PRICE_BELOW -> currentPrice <= alert.targetValue
                        }
                        if (triggered) {
                            NotificationHelper.showNotification(
                                context = context,
                                title = "Price Alert: $symbol",
                                message = "$symbol reached $currentPrice (Target: ${alert.targetValue})",
                                notificationId = alert.id
                            )
                            alertDao.deactivateAlert(alert.id.toString())
                        }
                    }
                }
            }
            Result.success()
        } catch (e: Exception) {
            Result.retry()
        }
    }
}
