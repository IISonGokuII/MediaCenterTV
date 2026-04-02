package com.mediacenter.tv.data.db.dao

import androidx.room.*
import com.mediacenter.tv.data.addon.model.Addon
import kotlinx.coroutines.flow.Flow

@Dao
interface AddonDao {
    @Query("SELECT * FROM addons ORDER BY name ASC")
    fun observeAll(): Flow<List<Addon>>

    @Query("SELECT * FROM addons WHERE id = :id LIMIT 1")
    suspend fun findById(id: String): Addon?

    @Upsert
    suspend fun upsert(addon: Addon)

    @Query("DELETE FROM addons WHERE id = :id")
    suspend fun deleteById(id: String)
}
