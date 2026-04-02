package com.mediacenter.tv.data.search

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "search_history")
data class SearchHistoryEntry(
    @PrimaryKey val key: String,
    val addonId: String,
    val provider: String,
    val query: String,
    val updatedAt: Long = System.currentTimeMillis()
)
