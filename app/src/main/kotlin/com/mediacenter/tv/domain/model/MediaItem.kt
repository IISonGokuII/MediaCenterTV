package com.mediacenter.tv.domain.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

enum class MediaType { MOVIE, EPISODE, SERIES, MUSIC, LIVE, UNKNOWN }

@Parcelize
data class MediaItem(
    val id: String,
    val title: String,
    val description: String = "",
    val thumbnailUrl: String = "",
    val backdropUrl: String = "",
    val streamUrl: String = "",
    val type: MediaType = MediaType.UNKNOWN,
    val duration: Long = 0L,       // ms
    val year: Int = 0,
    val rating: Float = 0f,
    val addonId: String = "",
    val addonLabel: String = "",
    val isAdult: Boolean = false,
    val extras: Map<String, String> = emptyMap()
) : Parcelable

@Parcelize
data class Category(
    val id: String,
    val title: String,
    val items: List<MediaItem> = emptyList(),
    val addonId: String = ""
) : Parcelable

data class StreamLink(
    val url: String,
    val label: String = "Default",
    val quality: String = "",
    val mimeType: String = ""
)
