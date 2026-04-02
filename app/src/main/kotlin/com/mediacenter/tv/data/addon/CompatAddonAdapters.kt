package com.mediacenter.tv.data.addon

import com.mediacenter.tv.data.addon.model.AddonManifest
import com.mediacenter.tv.data.addon.model.AddonRuntime
import com.mediacenter.tv.data.addon.model.AddonSupportLevel

object CompatAddonAdapters {

    fun apply(manifest: AddonManifest): AddonManifest {
        val adapter = ADAPTERS[manifest.id] ?: return manifest
        return manifest.copy(
            downloadUrl = adapter.assetDownloadUrl,
            entryScript = adapter.entryScript,
            runtime = AddonRuntime.JAVASCRIPT,
            supportLevel = AddonSupportLevel.NATIVE,
            supportMessage = adapter.supportMessage
        )
    }

    private data class AdapterConfig(
        val assetDownloadUrl: String,
        val entryScript: String,
        val supportMessage: String
    )

    private val ADAPTERS = mapOf(
        "plugin.video.cumination" to AdapterConfig(
            assetDownloadUrl = "asset://addons/cumination_adapter",
            entryScript = "main.js",
            supportMessage = "Cumination Light Adapter: laeuft nativ in MediaCenter TV und deckt aktuell xVideos, XNXX und BornToBeFuck innerhalb von Cumination ab."
        )
    )
}
