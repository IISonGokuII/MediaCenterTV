package com.mediacenter.tv.data.db.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import com.mediacenter.tv.data.search.SearchHistoryEntry

@Dao
interface SearchHistoryDao {

    @Query(
        """
        SELECT * FROM search_history
        WHERE addonId = :addonId AND provider = :provider
        ORDER BY updatedAt DESC
        LIMIT :limit
        """
    )
    suspend fun recentByAddonAndProvider(
        addonId: String,
        provider: String,
        limit: Int = 12
    ): List<SearchHistoryEntry>

    @Query(
        """
        SELECT * FROM search_history
        WHERE addonId = :addonId
        ORDER BY updatedAt DESC
        LIMIT :limit
        """
    )
    suspend fun recentByAddon(
        addonId: String,
        limit: Int = 50
    ): List<SearchHistoryEntry>

    @Upsert
    suspend fun upsert(entry: SearchHistoryEntry)
}
