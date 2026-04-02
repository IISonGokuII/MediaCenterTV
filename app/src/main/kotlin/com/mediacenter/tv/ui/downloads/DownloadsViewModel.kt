package com.mediacenter.tv.ui.downloads

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mediacenter.tv.data.download.DownloadItem
import com.mediacenter.tv.data.download.DownloadRepository
import com.mediacenter.tv.data.download.DownloadStatus
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class DownloadsUiState(
    val downloads: List<DownloadItem> = emptyList(),
    val isLoading: Boolean = false,
    val message: String? = null
)

@HiltViewModel
class DownloadsViewModel @Inject constructor(
    private val downloadRepository: DownloadRepository
) : ViewModel() {

    private val _state = MutableStateFlow(DownloadsUiState())
    val state: StateFlow<DownloadsUiState> = _state.asStateFlow()

    init {
        viewModelScope.launch {
            downloadRepository.downloads.collect { list ->
                _state.update { it.copy(downloads = list) }
            }
        }
    }

    fun cancel(downloadId: String) {
        viewModelScope.launch {
            downloadRepository.cancelDownload(downloadId)
            _state.update { it.copy(message = "Download abgebrochen") }
        }
    }

    fun delete(downloadId: String) {
        viewModelScope.launch {
            downloadRepository.deleteDownload(downloadId)
            _state.update { it.copy(message = "Gelöscht") }
        }
    }

    fun dismissMessage() {
        _state.update { it.copy(message = null) }
    }
}
