package com.mediacenter.tv.ui.player

import android.content.Context
import android.net.Uri
import android.os.SystemClock
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.media3.common.C
import androidx.media3.common.MediaItem as Media3Item
import androidx.media3.common.Player
import androidx.media3.common.util.UnstableApi
import androidx.media3.datasource.DefaultHttpDataSource
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.exoplayer.source.DefaultMediaSourceFactory
import com.mediacenter.tv.data.db.dao.WatchHistoryDao
import com.mediacenter.tv.data.media.WatchHistoryEntry
import com.mediacenter.tv.util.AppLogger
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

data class PlayerUiState(
    val isPlaying: Boolean = false,
    val isBuffering: Boolean = true,
    val durationMs: Long = 0L,
    val positionMs: Long = 0L,
    val title: String = "",
    val showControls: Boolean = true,
    val playbackSpeed: Float = 1f,
    val error: String? = null
)

@androidx.annotation.OptIn(UnstableApi::class)
@HiltViewModel
class PlayerViewModel @Inject constructor(
    @ApplicationContext context: Context,
    private val watchHistoryDao: WatchHistoryDao
) : ViewModel() {

    private val httpDataSourceFactory = DefaultHttpDataSource.Factory()
        .setUserAgent("Mozilla/5.0 (Linux; Android 12; SHIELD TV) AppleWebKit/537.36 Chrome/108.0.0.0 Safari/537.36")
        .setConnectTimeoutMs(15_000)
        .setReadTimeoutMs(20_000)
        .setAllowCrossProtocolRedirects(true)

    val player: ExoPlayer = ExoPlayer.Builder(context)
        .setMediaSourceFactory(DefaultMediaSourceFactory(httpDataSourceFactory))
        .build()

    private val _state = MutableStateFlow(PlayerUiState())
    val state: StateFlow<PlayerUiState> = _state.asStateFlow()

    private var positionJob: Job? = null
    private var controlsJob: Job? = null
    private var currentMediaId: String = ""
    private var currentStreamUrl: String = ""
    private var currentThumbnailUrl: String = ""
    private var currentAddonId: String = ""
    private var manualSeekUntilMs: Long = 0L

    init {
        player.addListener(object : Player.Listener {
            override fun onIsPlayingChanged(isPlaying: Boolean) {
                AppLogger.d("Player", "isPlaying=$isPlaying title='${_state.value.title}'")
                _state.update { it.copy(isPlaying = isPlaying) }
                startPositionTracking()
            }

            override fun onPlaybackStateChanged(state: Int) {
                AppLogger.d("Player", "state=$state title='${_state.value.title}' position=${player.currentPosition}")
                _state.update {
                    it.copy(
                        isBuffering = state == Player.STATE_BUFFERING,
                        durationMs = player.duration.coerceAtLeast(0L)
                    )
                }
                startPositionTracking()
            }

            override fun onPlayerError(error: androidx.media3.common.PlaybackException) {
                AppLogger.e("Player", "Playback-Fehler bei '${_state.value.title}': ${error.message}", error)
                _state.update { it.copy(error = error.message) }
            }
        })
    }

    @androidx.annotation.OptIn(UnstableApi::class)
    fun load(url: String, title: String, mediaId: String = url, thumbnailUrl: String = "", addonId: String = "") {
        AppLogger.i("Player", "Stream laden: title='$title' addon='$addonId' mediaId='$mediaId' url='${url.take(180)}'")
        stopCurrentPlayback(saveProgress = true)
        currentMediaId = mediaId
        currentStreamUrl = url
        currentThumbnailUrl = thumbnailUrl
        currentAddonId = addonId
        manualSeekUntilMs = 0L
        _state.update {
            it.copy(
                title = title,
                error = null,
                positionMs = 0L,
                durationMs = 0L,
                showControls = true,
                isBuffering = true
            )
        }

        // Referer aus der Stream-Domain ableiten damit Hoster nicht blocken
        val referer = extractReferer(url)
        httpDataSourceFactory.setDefaultRequestProperties(
            buildMap {
                put("Referer", referer)
                put("Origin", referer.trimEnd('/'))
            }
        )

        val item = Media3Item.fromUri(url)
        player.setMediaItem(item)
        player.prepare()
        player.playWhenReady = true
        AppLogger.d("Player", "Wiedergabe vorbereitet: title='$title' referer='$referer'")
        startPositionTracking()
        showControlsTemporarily()
    }

    private fun extractReferer(url: String): String {
        return try {
            val uri = Uri.parse(url)
            "${uri.scheme}://${uri.host}/"
        } catch (_: Exception) {
            url
        }
    }

    fun stopCurrentPlayback(saveProgress: Boolean = false) {
        AppLogger.d("Player", "Wiedergabe stoppen: saveProgress=$saveProgress title='${_state.value.title}' url='${currentStreamUrl.take(180)}'")
        if (saveProgress) {
            saveProgress()
        }
        manualSeekUntilMs = 0L
        player.playWhenReady = false
        player.pause()
        player.stop()
        player.clearMediaItems()
        _state.update {
            it.copy(
                isPlaying = false,
                isBuffering = false,
                positionMs = 0L,
                durationMs = 0L
            )
        }
    }

    fun togglePlayPause() {
        if (player.isPlaying) player.pause() else player.play()
        showControlsTemporarily()
    }

    fun seekForward(ms: Long = 10_000L) {
        seekTo((player.currentPosition + ms).coerceAtMost(player.duration.coerceAtLeast(0L)))
    }

    fun seekBackward(ms: Long = 10_000L) {
        seekTo((player.currentPosition - ms).coerceAtLeast(0L))
    }

    fun seekTo(positionMs: Long) {
        val safePosition = positionMs.coerceAtLeast(0L)
        manualSeekUntilMs = SystemClock.elapsedRealtime() + 450L
        player.seekTo(safePosition)
        _state.update { it.copy(positionMs = safePosition, durationMs = player.duration.coerceAtLeast(0L)) }
        showControlsTemporarily()
    }

    fun setSpeed(speed: Float) {
        player.setPlaybackSpeed(speed)
        _state.update { it.copy(playbackSpeed = speed) }
        showControlsTemporarily()
    }

    fun showControlsTemporarily() {
        _state.update { it.copy(showControls = true) }
        controlsJob?.cancel()
        controlsJob = viewModelScope.launch {
            delay(4000)
            _state.update { it.copy(showControls = false) }
        }
    }

    fun toggleControls() {
        if (_state.value.showControls) {
            _state.update { it.copy(showControls = false) }
            controlsJob?.cancel()
        } else {
            showControlsTemporarily()
        }
    }

    private fun startPositionTracking() {
        if (positionJob?.isActive == true) return
        positionJob?.cancel()
        positionJob = viewModelScope.launch {
            while (isActive) {
                val now = SystemClock.elapsedRealtime()
                val duration = player.duration.coerceAtLeast(0L)
                if (now >= manualSeekUntilMs) {
                    _state.update {
                        it.copy(
                            positionMs = player.currentPosition,
                            durationMs = duration
                        )
                    }
                } else {
                    _state.update { it.copy(durationMs = duration) }
                }
                delay(500)
            }
        }
    }

    fun saveProgress() {
        val pos = player.currentPosition
        val dur = player.duration.coerceAtLeast(0L)
        if (currentMediaId.isNotEmpty() && pos > 5000) {
            viewModelScope.launch {
                watchHistoryDao.upsert(
                    WatchHistoryEntry(
                        mediaId = currentMediaId,
                        title = _state.value.title,
                        thumbnailUrl = currentThumbnailUrl,
                        streamUrl = currentStreamUrl,
                        addonId = currentAddonId,
                        positionMs = pos,
                        durationMs = dur
                    )
                )
            }
        }
    }

    override fun onCleared() {
        stopCurrentPlayback(saveProgress = true)
        positionJob?.cancel()
        controlsJob?.cancel()
        player.release()
        super.onCleared()
    }
}
