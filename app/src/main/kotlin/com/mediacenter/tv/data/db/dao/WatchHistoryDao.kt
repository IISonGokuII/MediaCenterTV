package com.mediacenter.tv.data.db.dao

import androidx.room.*
import com.mediacenter.tv.data.media.WatchHistoryEntry
import kotlinx.coroutines.flow.Flow

@Dao
interface WatchHistoryDao {
    @Query("SELECT * FROM watch_history ORDER BY watchedAt DESC LIMIT 50")
    fun observeRecent(): Flow<List<WatchHistoryEntry>>

    @Query("SELECT * FROM watch_history WHERE mediaId = :id LIMIT 1")
    suspend fun findById(id: String): WatchHistoryEntry?

    @Upsert
    suspend fun upsert(entry: WatchHistoryEntry)

    @Query("DELETE FROM watch_history WHERE mediaId = :id")
    suspend fun deleteById(id: String)

    @Query("DELETE FROM watch_history")
    suspend fun clearAll()
}
