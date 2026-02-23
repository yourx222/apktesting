package com.yourapp.pricetracker.data.local.database.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "watchlist")
data class WatchlistEntity(
    @PrimaryKey val symbol: String,
    val name: String,
    val orderIndex: Int = 0,
    val addedAt: Long = System.currentTimeMillis()
)
