package com.mediacenter.tv.data.download

import android.content.Context
import androidx.hilt.work.HiltWorker
import androidx.work.*
import com.mediacenter.tv.data.db.dao.DownloadDao
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject
import okhttp3.OkHttpClient
import okhttp3.Request
import java.io.File
import java.io.FileOutputStream

@HiltWorker
class DownloadWorker @AssistedInject constructor(
    @Assisted context: Context,
    @Assisted workerParams: WorkerParameters,
    private val downloadDao: DownloadDao,
    private val httpClient: OkHttpClient
) : CoroutineWorker(context, workerParams) {

    override suspend fun doWork(): Result {
        val downloadId = inputData.getString(KEY_DOWNLOAD_ID) ?: return Result.failure()
        val item = downloadDao.findById(downloadId) ?: return Result.failure()

        return try {
            downloadDao.updateProgress(downloadId, 0, DownloadStatus.DOWNLOADING)

            val response = httpClient.newCall(
                Request.Builder().url(item.sourceUrl).build()
            ).execute()

            if (!response.isSuccessful) {
                downloadDao.upsert(item.copy(status = DownloadStatus.FAILED, errorMessage = "HTTP ${response.code}"))
                return Result.failure()
            }

            val totalBytes = response.body?.contentLength() ?: 0L
            val outFile = File(applicationContext.getExternalFilesDir("downloads"), "${item.id}.mp4")
            outFile.parentFile?.mkdirs()

            var downloadedBytes = 0L
            var lastProgressUpdateBytes = 0L
            response.body!!.byteStream().use { input ->
                FileOutputStream(outFile).use { output ->
                    val buffer = ByteArray(16 * 1024)
                    var read: Int
                    while (input.read(buffer).also { read = it } != -1) {
                        output.write(buffer, 0, read)
                        downloadedBytes += read

                        // Progress alle 512 KB aktualisieren (zuverlässiger Schwellenwert)
                        if (downloadedBytes - lastProgressUpdateBytes >= 512 * 1024) {
                            lastProgressUpdateBytes = downloadedBytes
                            downloadDao.updateProgress(downloadId, downloadedBytes, DownloadStatus.DOWNLOADING)
                            setProgress(workDataOf(KEY_PROGRESS to downloadedBytes))
                        }

                        if (isStopped) {
                            downloadDao.upsert(item.copy(status = DownloadStatus.PAUSED, downloadedBytes = downloadedBytes))
                            return Result.failure()
                        }
                    }
                }
            }

            // totalBytes: Server-Wert bevorzugen, sonst tatsächlich heruntergeladene Bytes
            val finalTotalBytes = if (totalBytes > 0) totalBytes else downloadedBytes
            downloadDao.upsert(
                item.copy(
                    status = DownloadStatus.COMPLETED,
                    localPath = outFile.absolutePath,
                    totalBytes = finalTotalBytes,
                    downloadedBytes = downloadedBytes,
                    completedAt = System.currentTimeMillis()
                )
            )
            Result.success()
        } catch (e: Exception) {
            downloadDao.upsert(item.copy(status = DownloadStatus.FAILED, errorMessage = e.message ?: "Unknown error"))
            Result.failure()
        }
    }

    companion object {
        const val KEY_DOWNLOAD_ID = "download_id"
        const val KEY_PROGRESS = "progress_bytes"
    }
}
