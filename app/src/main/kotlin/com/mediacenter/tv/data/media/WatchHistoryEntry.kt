package com.mediacenter.tv.data.media

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "watch_history")
data class WatchHistoryEntry(
    @PrimaryKey val mediaId: String,
    val title: String,
    val thumbnailUrl: String = "",
    val streamUrl: String = "",
    val addonId: String = "",
    val positionMs: Long = 0L,
    val durationMs: Long = 0L,
    val watchedAt: Long = System.currentTimeMillis()
) {
    val progress: Float get() = if (durationMs > 0) positionMs.toFloat() / durationMs else 0f
    val isFinished: Boolean get() = progress > 0.9f
}
