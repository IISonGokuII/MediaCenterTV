package com.mediacenter.tv.data.addon.model

import androidx.room.Entity
import androidx.room.PrimaryKey

enum class AddonStatus { INSTALLED, DISABLED, BROKEN }
enum class AddonType { VIDEO, AUDIO, IMAGE, UNIVERSAL }
enum class AddonRuntime { JAVASCRIPT, KODI_PYTHON, UNKNOWN }
enum class AddonSupportLevel { NATIVE, ADAPTER_CANDIDATE, UNSUPPORTED }

@Entity(tableName = "addons")
data class Addon(
    @PrimaryKey val id: String,
    val name: String,
    val version: String,
    val description: String = "",
    val author: String = "",
    val iconUrl: String = "",
    val type: AddonType = AddonType.VIDEO,
    val status: AddonStatus = AddonStatus.INSTALLED,
    val sourceUrl: String = "",         // URL des Addon-Repos
    val scriptPath: String = "",        // lokaler Pfad zum JS-Script
    val manifestJson: String = "",      // gecachter Manifest-JSON
    val installedAt: Long = System.currentTimeMillis(),
    val isAdult: Boolean = false
)

/** Addon-Repository-Manifest (addon_repo.json) */
data class AddonRepoManifest(
    val name: String,
    val description: String = "",
    val addons: List<AddonManifest> = emptyList()
)

/** Einzelnes Addon-Manifest */
data class AddonManifest(
    val id: String,
    val name: String,
    val version: String,
    val description: String = "",
    val author: String = "",
    val iconUrl: String = "",
    val type: String = "video",
    val downloadUrl: String,         // ZIP-Download-URL
    val entryScript: String = "main.js",
    val isAdult: Boolean = false,
    val requires: List<String> = emptyList(),
    val provides: List<String> = emptyList(),
    val runtime: AddonRuntime = AddonRuntime.JAVASCRIPT,
    val supportLevel: AddonSupportLevel = AddonSupportLevel.NATIVE,
    val supportMessage: String = "Direkt in MediaCenter TV nutzbar."
) {
    val isDirectlySupported: Boolean
        get() = supportLevel == AddonSupportLevel.NATIVE
}

/** Wird von JS-Addon zurückgegeben */
data class AddonResult(
    val categories: List<AddonCategory> = emptyList(),
    val items: List<AddonMediaItem> = emptyList(),
    val nextPageUrl: String? = null
)

data class AddonCategory(
    val id: String,
    val title: String,
    val url: String = "",
    val thumbnailUrl: String = ""
)

data class AddonMediaItem(
    val id: String,
    val title: String,
    val description: String = "",
    val thumbnailUrl: String = "",
    val backdropUrl: String = "",
    val streamUrl: String = "",
    val type: String = "video",
    val duration: Long = 0,
    val year: Int = 0,
    val rating: Float = 0f,
    val isPlayable: Boolean = true,
    val extras: Map<String, String> = emptyMap()
)
