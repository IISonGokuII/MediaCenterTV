package com.mediacenter.tv.ui.addons

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mediacenter.tv.data.addon.AddonManager
import com.mediacenter.tv.data.addon.RepoRepository
import com.mediacenter.tv.data.addon.model.Addon
import com.mediacenter.tv.data.addon.model.AddonManifest
import com.mediacenter.tv.data.addon.model.AddonRepoManifest
import com.mediacenter.tv.data.addon.model.AddonSupportLevel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class AddonsUiState(
    val installedAddons: List<Addon> = emptyList(),

    // Repo-Tab
    val savedRepos: List<String> = emptyList(),
    val activeRepoUrl: String = "",
    val activeRepoName: String = "",
    val repoAddons: List<AddonManifest> = emptyList(),
    val isLoadingRepo: Boolean = false,

    // Dialoge
    val showAddRepoDialog: Boolean = false,
    val addRepoInput: String = "",
    val showInstallDialog: Boolean = false,
    val pendingInstall: AddonManifest? = null,
    val showZipDialog: Boolean = false,
    val zipUrlInput: String = "",

    val isInstallingAddon: Boolean = false,
    val error: String? = null,
    val successMessage: String? = null,
)

@HiltViewModel
class AddonsViewModel @Inject constructor(
    private val addonManager: AddonManager,
    private val repoRepository: RepoRepository
) : ViewModel() {

    private val _state = MutableStateFlow(AddonsUiState())
    val state: StateFlow<AddonsUiState> = _state.asStateFlow()

    init {
        viewModelScope.launch {
            addonManager.installedAddons.collect { addons ->
                _state.update { it.copy(installedAddons = addons) }
            }
        }
        viewModelScope.launch {
            repoRepository.repos.collect { repos ->
                _state.update { it.copy(savedRepos = repos) }
            }
        }
    }

    // ── Repos ─────────────────────────────────────────────────────────────────

    fun openAddRepoDialog() = _state.update { it.copy(showAddRepoDialog = true, addRepoInput = "") }
    fun closeAddRepoDialog() = _state.update { it.copy(showAddRepoDialog = false) }
    fun onAddRepoInputChange(v: String) = _state.update { it.copy(addRepoInput = v) }

    fun confirmAddRepo() {
        val raw = _state.value.addRepoInput.trim()
        if (raw.isEmpty()) return
        val urls = raw.lines()
            .map { it.trim() }
            .filter { line -> line.isNotEmpty() && !line.startsWith("#") }
        if (urls.isEmpty()) return
        urls.forEach { repoRepository.addRepo(it) }
        _state.update { it.copy(showAddRepoDialog = false, addRepoInput = "") }
        loadRepo(urls.last())
    }

    fun removeRepo(url: String) {
        repoRepository.removeRepo(url)
        if (_state.value.activeRepoUrl == url) {
            _state.update { it.copy(activeRepoUrl = "", repoAddons = emptyList(), activeRepoName = "") }
        }
    }

    fun loadRepo(url: String) {
        viewModelScope.launch {
            _state.update { it.copy(isLoadingRepo = true, error = null, activeRepoUrl = url) }
            addonManager.fetchRepoManifest(url).fold(
                onSuccess = { repo ->
                    _state.update {
                        it.copy(
                            isLoadingRepo = false,
                            repoAddons = repo.addons,
                            activeRepoName = repo.name
                        )
                    }
                },
                onFailure = { err ->
                    _state.update {
                        it.copy(
                            isLoadingRepo = false,
                            error = "Repo nicht erreichbar:\n${err.message}"
                        )
                    }
                }
            )
        }
    }

    // ── Addon installieren ────────────────────────────────────────────────────

    fun requestInstall(manifest: AddonManifest) {
        if (manifest.supportLevel != AddonSupportLevel.NATIVE) {
            _state.update { it.copy(error = manifest.supportMessage) }
            return
        }
        _state.update { it.copy(showInstallDialog = true, pendingInstall = manifest) }
    }

    fun cancelInstall() =
        _state.update { it.copy(showInstallDialog = false, pendingInstall = null) }

    fun confirmInstall() {
        val manifest = _state.value.pendingInstall ?: return
        _state.update { it.copy(showInstallDialog = false, isInstallingAddon = true, pendingInstall = null) }
        viewModelScope.launch {
            addonManager.installAddon(manifest).fold(
                onSuccess = {
                    _state.update { it.copy(isInstallingAddon = false, successMessage = "✓ ${manifest.name} installiert") }
                },
                onFailure = { err ->
                    _state.update { it.copy(isInstallingAddon = false, error = "Installation fehlgeschlagen:\n${err.message}") }
                }
            )
        }
    }

    // ── ZIP von URL ───────────────────────────────────────────────────────────

    fun openZipDialog() = _state.update { it.copy(showZipDialog = true, zipUrlInput = "") }
    fun closeZipDialog() = _state.update { it.copy(showZipDialog = false) }
    fun onZipUrlChange(v: String) = _state.update { it.copy(zipUrlInput = v) }

    fun confirmInstallZip() {
        val url = _state.value.zipUrlInput.trim()
        if (url.isEmpty()) return
        val manifest = AddonManifest(
            id = "custom_${System.currentTimeMillis()}",
            name = "Addon von URL",
            version = "1.0",
            downloadUrl = url
        )
        _state.update { it.copy(showZipDialog = false) }
        requestInstall(manifest)
    }

    // ── Deinstallieren / Toggle ───────────────────────────────────────────────

    fun uninstall(addonId: String) = viewModelScope.launch {
        addonManager.uninstallAddon(addonId)
        _state.update { it.copy(successMessage = "Addon entfernt") }
    }

    fun toggleAddon(addonId: String, enabled: Boolean) = viewModelScope.launch {
        addonManager.toggleAddon(addonId, enabled)
    }

    fun dismissMessage() = _state.update { it.copy(successMessage = null, error = null) }
}
