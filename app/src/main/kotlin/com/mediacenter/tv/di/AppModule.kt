package com.mediacenter.tv.di

import android.content.Context
import androidx.room.Room
import com.google.gson.Gson
import com.google.gson.GsonBuilder
import com.mediacenter.tv.data.db.AppDatabase
import com.mediacenter.tv.data.db.dao.AddonDao
import com.mediacenter.tv.data.db.dao.DownloadDao
import com.mediacenter.tv.data.db.dao.FavoritePerformerDao
import com.mediacenter.tv.data.db.dao.SearchHistoryDao
import com.mediacenter.tv.data.db.dao.WatchHistoryDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import okhttp3.ConnectionPool
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import java.util.concurrent.TimeUnit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideGson(): Gson = GsonBuilder()
        .setLenient()
        .create()

    @Provides
    @Singleton
    fun provideOkHttpClient(): OkHttpClient = OkHttpClient.Builder()
        .connectTimeout(15, TimeUnit.SECONDS)
        .readTimeout(30, TimeUnit.SECONDS)
        .writeTimeout(15, TimeUnit.SECONDS)
        // Mehr parallele Verbindungen fuer Addon-Prefetch/Hoster, aber begrenzt (TV-Geraete)
        .connectionPool(ConnectionPool(8, 45, TimeUnit.SECONDS))
        .retryOnConnectionFailure(true)
        .addInterceptor(HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.NONE
        })
        // User-Agent damit Quellen nicht blocken
        .addInterceptor { chain ->
            chain.proceed(
                chain.request().newBuilder()
                    .header("User-Agent", "Mozilla/5.0 (Linux; Android 12; SHIELD TV) AppleWebKit/537.36 Chrome/108.0.0.0 Safari/537.36")
                    .build()
            )
        }
        .build()

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): AppDatabase =
        Room.databaseBuilder(context, AppDatabase::class.java, "mediacenter.db")
            .fallbackToDestructiveMigration()
            .build()

    @Provides
    fun provideAddonDao(db: AppDatabase): AddonDao = db.addonDao()

    @Provides
    fun provideDownloadDao(db: AppDatabase): DownloadDao = db.downloadDao()

    @Provides
    fun provideWatchHistoryDao(db: AppDatabase): WatchHistoryDao = db.watchHistoryDao()

    @Provides
    fun provideFavoritePerformerDao(db: AppDatabase): FavoritePerformerDao = db.favoritePerformerDao()

    @Provides
    fun provideSearchHistoryDao(db: AppDatabase): SearchHistoryDao = db.searchHistoryDao()
}
