package com.mediacenter.tv.data.db.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.mediacenter.tv.data.favorite.FavoritePerformer
import kotlinx.coroutines.flow.Flow

@Dao
interface FavoritePerformerDao {

    @Query("SELECT * FROM favorite_performers WHERE addonId = :addonId ORDER BY performerName COLLATE NOCASE ASC")
    fun observeByAddon(addonId: String): Flow<List<FavoritePerformer>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(favoritePerformer: FavoritePerformer)

    @Query(
        """
        DELETE FROM favorite_performers
        WHERE addonId = :addonId AND provider = :provider AND performerKey = :performerKey
        """
    )
    suspend fun delete(addonId: String, provider: String, performerKey: String)
}
