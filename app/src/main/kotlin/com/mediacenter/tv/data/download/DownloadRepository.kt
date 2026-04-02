package com.mediacenter.tv.data.download

import android.content.Context
import androidx.work.*
import com.mediacenter.tv.data.db.dao.DownloadDao
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import java.util.UUID
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class DownloadRepository @Inject constructor(
    @ApplicationContext private val context: Context,
    private val downloadDao: DownloadDao
) {

    val downloads: Flow<List<DownloadItem>> = downloadDao.observeAll()

    suspend fun enqueue(
        title: String,
        sourceUrl: String,
        thumbnailUrl: String = "",
        addonId: String = ""
    ): String {
        val id = UUID.randomUUID().toString()
        val item = DownloadItem(
            id = id,
            title = title,
            thumbnailUrl = thumbnailUrl,
            sourceUrl = sourceUrl,
            addonId = addonId
        )
        downloadDao.upsert(item)

        val work = OneTimeWorkRequestBuilder<DownloadWorker>()
            .setInputData(workDataOf(DownloadWorker.KEY_DOWNLOAD_ID to id))
            .setConstraints(
                Constraints.Builder()
                    .setRequiredNetworkType(NetworkType.CONNECTED)
                    .build()
            )
            .addTag("download_$id")
            .build()

        WorkManager.getInstance(context).enqueue(work)
        downloadDao.upsert(item.copy(workerId = work.id.toString()))
        return id
    }

    suspend fun cancelDownload(downloadId: String) {
        val item = downloadDao.findById(downloadId) ?: return
        WorkManager.getInstance(context).cancelAllWorkByTag("download_$downloadId")
        downloadDao.upsert(item.copy(status = DownloadStatus.FAILED, errorMessage = "Abgebrochen"))
    }

    suspend fun deleteDownload(downloadId: String) {
        downloadDao.deleteById(downloadId)
    }
}
