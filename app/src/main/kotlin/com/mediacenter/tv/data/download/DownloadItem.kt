package com.mediacenter.tv.data.download

import androidx.room.Entity
import androidx.room.PrimaryKey

enum class DownloadStatus {
    QUEUED, DOWNLOADING, PAUSED, COMPLETED, FAILED
}

@Entity(tableName = "downloads")
data class DownloadItem(
    @PrimaryKey val id: String,
    val title: String,
    val thumbnailUrl: String = "",
    val sourceUrl: String,
    val localPath: String = "",
    val totalBytes: Long = 0L,
    val downloadedBytes: Long = 0L,
    val status: DownloadStatus = DownloadStatus.QUEUED,
    val workerId: String = "",
    val addonId: String = "",
    val createdAt: Long = System.currentTimeMillis(),
    val completedAt: Long = 0L,
    val errorMessage: String = ""
) {
    val progress: Float
        get() = if (totalBytes > 0) downloadedBytes.toFloat() / totalBytes else 0f
}
