package com.yourapp.pricetracker.domain.repository

import com.yourapp.pricetracker.data.local.database.entity.WatchlistEntity

interface IWatchlistRepository {
    suspend fun getWatchlist(): List<WatchlistEntity>
}
