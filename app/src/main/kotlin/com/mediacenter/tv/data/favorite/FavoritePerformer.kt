package com.mediacenter.tv.data.favorite

import androidx.room.Entity

@Entity(
    tableName = "favorite_performers",
    primaryKeys = ["addonId", "provider", "performerKey"]
)
data class FavoritePerformer(
    val addonId: String,
    val provider: String,
    val performerKey: String,
    val performerName: String,
    val performerUrl: String = "",
    val searchUrl: String = "",
    val thumbnailUrl: String = "",
    val createdAt: Long = System.currentTimeMillis()
)
