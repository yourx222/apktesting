package com.yourapp.pricetracker.data.local.database.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

enum class AlertType {
    PRICE_ABOVE, PRICE_BELOW
}

@Entity(tableName = "alerts")
data class AlertEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val symbol: String,
    val alertType: AlertType,
    val targetValue: Double,
    val isActive: Boolean = true,
    val createdAt: Long = System.currentTimeMillis()
)
