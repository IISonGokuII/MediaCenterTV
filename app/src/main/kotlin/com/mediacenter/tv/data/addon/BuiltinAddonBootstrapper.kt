package com.mediacenter.tv.data.addon

import com.mediacenter.tv.data.addon.model.AddonManifest
import com.mediacenter.tv.data.db.dao.AddonDao
import com.mediacenter.tv.util.AppLogger
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class BuiltinAddonBootstrapper @Inject constructor(
    private val addonManager: AddonManager,
    private val addonDao: AddonDao
) {

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

    fun ensureDefaultAddonsInstalled() {
        scope.launch {
            addonManager.fetchRepoManifest(BUILTIN_REPO_URL)
                .map { repo ->
                    DEFAULT_ADDON_IDS.mapNotNull { addonId ->
                        repo.addons.firstOrNull { it.id == addonId }
                    }
                }
                .fold(
                    onSuccess = { manifests ->
                        manifests.forEach { manifest ->
                            ensureInstalled(manifest)
                        }
                    },
                    onFailure = { error ->
                        AppLogger.w(TAG, "Builtin-Repo konnte nicht geladen werden", error)
                    }
                )
        }
    }

    private suspend fun ensureInstalled(manifest: AddonManifest) {
        val existing = addonDao.findById(manifest.id)
        if (existing != null && existing.version == manifest.version) {
            AppLogger.i(TAG, "Builtin-Addon bereits aktuell: ${manifest.id} ${manifest.version}")
            return
        }

        if (existing != null) {
            AppLogger.i(TAG, "Builtin-Addon wird aktualisiert: ${manifest.id} ${existing.version} -> ${manifest.version}")
        }

        addonManager.installAddon(manifest).fold(
            onSuccess = {
                AppLogger.i(TAG, "Builtin-Addon installiert: ${manifest.id}")
            },
            onFailure = { error ->
                AppLogger.w(TAG, "Builtin-Addon konnte nicht installiert werden: ${manifest.id}", error)
            }
        )
    }

    companion object {
        private const val TAG = "BuiltinBootstrapper"
        private const val BUILTIN_REPO_URL = "asset://repos/builtin_repo.json"
        private val DEFAULT_ADDON_IDS = listOf(
            "plugin.video.cumination"
        )
    }
}
