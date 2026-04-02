package com.mediacenter.tv.data.db

import androidx.room.Database
import androidx.room.RoomDatabase
import com.mediacenter.tv.data.addon.model.Addon
import com.mediacenter.tv.data.db.dao.AddonDao
import com.mediacenter.tv.data.db.dao.DownloadDao
import com.mediacenter.tv.data.db.dao.FavoritePerformerDao
import com.mediacenter.tv.data.db.dao.SearchHistoryDao
import com.mediacenter.tv.data.db.dao.WatchHistoryDao
import com.mediacenter.tv.data.download.DownloadItem
import com.mediacenter.tv.data.favorite.FavoritePerformer
import com.mediacenter.tv.data.media.WatchHistoryEntry
import com.mediacenter.tv.data.search.SearchHistoryEntry

@Database(
    entities = [Addon::class, DownloadItem::class, WatchHistoryEntry::class, FavoritePerformer::class, SearchHistoryEntry::class],
    version = 4,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun addonDao(): AddonDao
    abstract fun downloadDao(): DownloadDao
    abstract fun watchHistoryDao(): WatchHistoryDao
    abstract fun favoritePerformerDao(): FavoritePerformerDao
    abstract fun searchHistoryDao(): SearchHistoryDao
}
