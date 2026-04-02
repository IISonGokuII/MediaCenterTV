package com.mediacenter.tv.ui.settings

import android.content.Context
import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

data class SettingsUiState(
    val hdQuality: Boolean = true,
    val autoplay: Boolean = true,
    val adultContentEnabled: Boolean = false,
    val cacheSizeIndex: Int = 1      // 0=512MB, 1=1GB, 2=2GB
)

@HiltViewModel
class SettingsViewModel @Inject constructor(
    @ApplicationContext context: Context
) : ViewModel() {

    private val prefs = context.getSharedPreferences("mediacenter_settings", Context.MODE_PRIVATE)

    private val _state = MutableStateFlow(
        SettingsUiState(
            hdQuality = prefs.getBoolean("hd_quality", true),
            autoplay = prefs.getBoolean("autoplay", true),
            adultContentEnabled = prefs.getBoolean("adult_content", false),
            cacheSizeIndex = prefs.getInt("cache_size_index", 1)
        )
    )
    val state: StateFlow<SettingsUiState> = _state.asStateFlow()

    fun setHdQuality(value: Boolean) {
        prefs.edit().putBoolean("hd_quality", value).apply()
        _state.update { it.copy(hdQuality = value) }
    }

    fun setAutoplay(value: Boolean) {
        prefs.edit().putBoolean("autoplay", value).apply()
        _state.update { it.copy(autoplay = value) }
    }

    fun setAdultContent(value: Boolean) {
        prefs.edit().putBoolean("adult_content", value).apply()
        _state.update { it.copy(adultContentEnabled = value) }
    }

    fun setCacheSizeIndex(index: Int) {
        prefs.edit().putInt("cache_size_index", index).apply()
        _state.update { it.copy(cacheSizeIndex = index) }
    }
}
