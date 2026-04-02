package com.mediacenter.tv

import android.app.Application
import androidx.hilt.work.HiltWorkerFactory
import androidx.work.Configuration
import coil.ImageLoader
import coil.ImageLoaderFactory
import coil.disk.DiskCache
import coil.memory.MemoryCache
import com.mediacenter.tv.data.addon.BuiltinAddonBootstrapper
import com.mediacenter.tv.util.AppLogger
import com.mediacenter.tv.util.CrashLogger
import dagger.hilt.android.HiltAndroidApp
import javax.inject.Inject

@HiltAndroidApp
class MediaCenterApp : Application(), Configuration.Provider, ImageLoaderFactory {

    @Inject
    lateinit var workerFactory: HiltWorkerFactory

    @Inject
    lateinit var builtinAddonBootstrapper: BuiltinAddonBootstrapper

    override fun onCreate() {
        super.onCreate()

        // Logger zuerst initialisieren
        AppLogger.init(this)
        CrashLogger.install(this)
        builtinAddonBootstrapper.ensureDefaultAddonsInstalled()

        AppLogger.i("OrbitTV", "App gestartet — Version ${BuildConfig.VERSION_NAME}")
        AppLogger.i("OrbitTV", "Log-Datei: ${AppLogger.getLogFilePath()}")
    }

    override val workManagerConfiguration: Configuration
        get() = Configuration.Builder()
            .setWorkerFactory(workerFactory)
            .build()

    override fun newImageLoader(): ImageLoader {
        val availableMemory = Runtime.getRuntime().maxMemory()
        // Max 12.5% vom Heap fuer Bild-Cache (statt Coil-Default 25%)
        val memoryCacheSize = (availableMemory / 8).coerceAtMost(32L * 1024 * 1024)

        return ImageLoader.Builder(this)
            .memoryCache {
                MemoryCache.Builder(this)
                    .maxSizeBytes(memoryCacheSize.toInt())
                    .build()
            }
            .diskCache {
                DiskCache.Builder()
                    .directory(cacheDir.resolve("coil_cache"))
                    .maxSizeBytes(64L * 1024 * 1024) // 64 MB Disk-Cache
                    .build()
            }
            .crossfade(false)
            .build()
    }
}
