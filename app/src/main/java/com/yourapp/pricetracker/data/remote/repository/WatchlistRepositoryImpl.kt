package com.yourapp.pricetracker.data.remote.repository

import com.yourapp.pricetracker.data.local.database.dao.WatchlistDao
import com.yourapp.pricetracker.data.local.database.entity.WatchlistEntity
import com.yourapp.pricetracker.domain.model.AssetCategory
import com.yourapp.pricetracker.domain.repository.IWatchlistRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import javax.inject.Inject

class WatchlistRepositoryImpl @Inject constructor(
    private val watchlistDao: WatchlistDao
) : IWatchlistRepository {
    override suspend fun getWatchlist(): List<WatchlistEntity> {
        return watchlistDao.getAllWatchlist().first()
    }
}
