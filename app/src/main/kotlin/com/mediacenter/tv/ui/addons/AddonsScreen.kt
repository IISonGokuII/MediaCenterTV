package com.mediacenter.tv.ui.addons

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.tv.material3.*
import coil.compose.AsyncImage
import com.mediacenter.tv.data.addon.model.Addon
import com.mediacenter.tv.data.addon.model.AddonManifest
import com.mediacenter.tv.data.addon.model.AddonRuntime
import com.mediacenter.tv.data.addon.model.AddonStatus
import com.mediacenter.tv.data.addon.model.AddonSupportLevel
import com.mediacenter.tv.ui.theme.*

@OptIn(ExperimentalTvMaterial3Api::class)
@Composable
fun AddonsScreen(
    onBack: () -> Unit,
    onBrowseAddon: (addonId: String, title: String) -> Unit,
    viewModel: AddonsViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()
    var selectedTab by remember { mutableIntStateOf(0) }

    Box(modifier = Modifier.fillMaxSize().background(SurfaceDark)) {
        Column(modifier = Modifier.fillMaxSize()) {

            // ── Header ────────────────────────────────────────────────────────
            Row(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 48.dp, vertical = 20.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    onClick = onBack,
                    colors = ClickableSurfaceDefaults.colors(
                        containerColor = Color.Transparent,
                        focusedContainerColor = SurfaceCard
                    )
                ) {
                    Icon(
                        Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Zurück",
                        tint = TextPrimary,
                        modifier = Modifier.size(36.dp).padding(6.dp)
                    )
                }
                Spacer(Modifier.width(16.dp))
                Text("Addon-Verwaltung", color = TextPrimary, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.weight(1f))
                if (state.isInstallingAddon) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        CircularProgressIndicator(color = PrimaryBlue, modifier = Modifier.size(18.dp), strokeWidth = 2.dp)
                        Spacer(Modifier.width(8.dp))
                        Text("Installiere...", color = TextSecondary, fontSize = 12.sp)
                    }
                }
            }

            // ── Tabs ──────────────────────────────────────────────────────────
            Row(
                modifier = Modifier.padding(horizontal = 48.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                TabBtn("Installiert (${state.installedAddons.size})", selectedTab == 0) { selectedTab = 0 }
                TabBtn("Repos & Addons", selectedTab == 1) { selectedTab = 1 }
                TabBtn("ZIP von URL", selectedTab == 2) { selectedTab = 2 }
            }

            Spacer(Modifier.height(20.dp))

            when (selectedTab) {
                0 -> InstalledTab(
                    addons = state.installedAddons,
                    onBrowse = onBrowseAddon,
                    onToggle = { id, en -> viewModel.toggleAddon(id, en) },
                    onUninstall = { viewModel.uninstall(it) }
                )
                1 -> RepoTab(
                    state = state,
                    onAddRepo = { viewModel.openAddRepoDialog() },
                    onRemoveRepo = { viewModel.removeRepo(it) },
                    onSelectRepo = { viewModel.loadRepo(it) },
                    onInstall = { viewModel.requestInstall(it) }
                )
                2 -> ZipTab(
                    onOpenDialog = { viewModel.openZipDialog() }
                )
            }
        }

        // ── Overlay-Dialoge ────────────────────────────────────────────────────
        if (state.showAddRepoDialog) {
            InputDialog(
                title = "Repository-URLs",
                hint = "https://…/addons.xml  oder  …/addon_repo.json",
                value = state.addRepoInput,
                onValueChange = { viewModel.onAddRepoInputChange(it) },
                onConfirm = { viewModel.confirmAddRepo() },
                onDismiss = { viewModel.closeAddRepoDialog() },
                singleLine = false,
                minLines = 2,
                maxLines = 8
            )
        }

        if (state.showZipDialog) {
            InputDialog(
                title = "Addon-ZIP installieren",
                hint = "https://example.com/myaddon.zip",
                value = state.zipUrlInput,
                onValueChange = { viewModel.onZipUrlChange(it) },
                onConfirm = { viewModel.confirmInstallZip() },
                onDismiss = { viewModel.closeZipDialog() }
            )
        }

        if (state.showInstallDialog) {
            state.pendingInstall?.let { manifest ->
                InstallConfirmDialog(
                    manifest = manifest,
                    onConfirm = { viewModel.confirmInstall() },
                    onDismiss = { viewModel.cancelInstall() }
                )
            }
        }

        // ── Benachrichtigungen ─────────────────────────────────────────────────
        state.error?.let { Toast(it, isError = true) { viewModel.dismissMessage() } }
        state.successMessage?.let { Toast(it, isError = false) { viewModel.dismissMessage() } }
    }
}

// ══════════════════════════════════════════════════════════════════════════════
// Tab: Installiert
// ══════════════════════════════════════════════════════════════════════════════

@Composable
private fun InstalledTab(
    addons: List<Addon>,
    onBrowse: (String, String) -> Unit,
    onToggle: (String, Boolean) -> Unit,
    onUninstall: (String) -> Unit
) {
    if (addons.isEmpty()) {
        EmptyHint(
            icon = Icons.Default.Extension,
            title = "Keine Addons installiert",
            subtitle = "Wechsle zu \"Repos & Addons\" um Addons zu suchen\noder nutze \"ZIP von URL\" für direkte Installation"
        )
        return
    }
    LazyColumn(
        contentPadding = PaddingValues(horizontal = 48.dp, vertical = 4.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(addons, key = { it.id }) { addon ->
            InstalledAddonRow(addon, onBrowse, onToggle, onUninstall)
        }
    }
}

@OptIn(ExperimentalTvMaterial3Api::class)
@Composable
private fun InstalledAddonRow(
    addon: Addon,
    onBrowse: (String, String) -> Unit,
    onToggle: (String, Boolean) -> Unit,
    onUninstall: (String) -> Unit
) {
    val enabled = addon.status == AddonStatus.INSTALLED
    Surface(
        onClick = {
            if (enabled) {
                onBrowse(addon.id, addon.name)
            }
        },
        colors = ClickableSurfaceDefaults.colors(
            containerColor = SurfaceCard,
            focusedContainerColor = SurfaceCardHover
        ),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            AsyncImage(
                model = addon.iconUrl.ifEmpty { null },
                contentDescription = addon.name,
                modifier = Modifier.size(44.dp)
            )
            Spacer(Modifier.width(14.dp))
            Column(modifier = Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(addon.name, color = TextPrimary, fontSize = 15.sp, fontWeight = FontWeight.SemiBold)
                    Spacer(Modifier.width(8.dp))
                    Text("v${addon.version}", color = TextSecondary, fontSize = 11.sp)
                    if (addon.isAdult) AdultBadge()
                }
                if (addon.description.isNotEmpty()) {
                    Text(
                        addon.description, color = TextSecondary, fontSize = 12.sp,
                        maxLines = 1, overflow = TextOverflow.Ellipsis
                    )
                }
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                if (enabled) {
                    SmallBtn(
                        label = "Oeffnen",
                        containerColor = PrimaryBlue.copy(.15f),
                        focusedColor = PrimaryBlue,
                        textColor = PrimaryBlue
                    ) { onBrowse(addon.id, addon.name) }
                }
                SmallBtn(
                    label = if (enabled) "Aktiv" else "Deaktiviert",
                    containerColor = if (enabled) PrimaryBlue.copy(.25f) else SurfaceCard,
                    focusedColor = PrimaryBlue,
                    textColor = if (enabled) PrimaryBlue else TextSecondary
                ) { onToggle(addon.id, !enabled) }
                IconBtn(icon = Icons.Default.Delete, tint = Color.Red) { onUninstall(addon.id) }
            }
        }
    }
}

// ══════════════════════════════════════════════════════════════════════════════
// Tab: Repos & Addons
// ══════════════════════════════════════════════════════════════════════════════

@OptIn(ExperimentalTvMaterial3Api::class)
@Composable
private fun RepoTab(
    state: AddonsUiState,
    onAddRepo: () -> Unit,
    onRemoveRepo: (String) -> Unit,
    onSelectRepo: (String) -> Unit,
    onInstall: (AddonManifest) -> Unit
) {
    Row(modifier = Modifier.fillMaxSize()) {

        // ── Linke Spalte: Repo-Liste ──────────────────────────────────────────
        Column(
            modifier = Modifier
                .width(340.dp)
                .fillMaxHeight()
                .background(SurfaceCard.copy(.5f))
                .padding(16.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Repositories", color = TextPrimary, fontSize = 14.sp, fontWeight = FontWeight.Bold)
                Surface(
                    onClick = onAddRepo,
                    colors = ClickableSurfaceDefaults.colors(
                        containerColor = PrimaryBlue.copy(.3f),
                        focusedContainerColor = PrimaryBlue
                    )
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Default.Add, contentDescription = "Hinzufügen", tint = Color.White, modifier = Modifier.size(14.dp))
                        Spacer(Modifier.width(4.dp))
                        Text("Repo +", color = Color.White, fontSize = 12.sp)
                    }
                }
            }

            Spacer(Modifier.height(8.dp))
            Text(
                "Beliebige Kodi-addons.xml- oder JSON-Manifest-URLs. " +
                    "Installierbar sind nur JavaScript-Addons (native); klassische Kodi-Python-Plugins werden angezeigt, laufen hier aber nicht.",
                color = TextSecondary,
                fontSize = 10.sp,
                lineHeight = 13.sp
            )
            Spacer(Modifier.height(12.dp))

            if (state.savedRepos.isEmpty()) {
                Text("Noch keine Repos.\nTippe auf \"Repo +\"", color = TextSecondary, fontSize = 12.sp)
            }

            LazyColumn(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                items(state.savedRepos) { url ->
                    val isActive = url == state.activeRepoUrl
                    Surface(
                        onClick = { onSelectRepo(url) },
                        colors = ClickableSurfaceDefaults.colors(
                            containerColor = if (isActive) PrimaryBlue.copy(.2f) else SurfaceDark,
                            focusedContainerColor = PrimaryBlue.copy(.35f)
                        ),
                        border = if (isActive) ClickableSurfaceDefaults.border(
                            border = Border(BorderStroke(1.dp, PrimaryBlue))
                        ) else ClickableSurfaceDefaults.border(),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(10.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                if (isActive) Icons.Default.FolderOpen else Icons.Default.Folder,
                                contentDescription = null,
                                tint = if (isActive) PrimaryBlue else TextSecondary,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(Modifier.width(8.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    url.substringAfterLast("/").take(28),
                                    color = if (isActive) PrimaryBlue else TextPrimary,
                                    fontSize = 12.sp,
                                    fontWeight = if (isActive) FontWeight.Bold else FontWeight.Normal
                                )
                                Text(
                                    url.take(36) + if (url.length > 36) "…" else "",
                                    color = TextSecondary,
                                    fontSize = 10.sp,
                                    maxLines = 1
                                )
                            }
                            IconBtn(
                                icon = Icons.Default.DeleteOutline,
                                tint = TextSecondary,
                                size = 14.dp
                            ) { onRemoveRepo(url) }
                        }
                    }
                }
            }
        }

        // ── Rechte Spalte: Addon-Grid ─────────────────────────────────────────
        Column(modifier = Modifier.weight(1f).fillMaxHeight().padding(horizontal = 16.dp)) {
            if (state.activeRepoUrl.isEmpty()) {
                EmptyHint(
                    icon = Icons.AutoMirrored.Filled.ArrowBack,
                    title = "Repo auswählen",
                    subtitle = "Wähle links ein Repo aus oder füge\neins mit dem \"+\" Button hinzu"
                )
            } else if (state.isLoadingRepo) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        CircularProgressIndicator(color = PrimaryBlue)
                        Spacer(Modifier.height(12.dp))
                        Text("Lade ${state.activeRepoUrl.substringAfterLast("/")}", color = TextSecondary, fontSize = 13.sp)
                    }
                }
            } else if (state.repoAddons.isEmpty()) {
                EmptyHint(
                    icon = Icons.Default.SearchOff,
                    title = "Keine Addons gefunden",
                    subtitle = "Das Repo enthält keine Addons oder\nist nicht erreichbar."
                )
            } else {
                if (state.activeRepoName.isNotEmpty()) {
                    Text(
                        "${state.activeRepoName}  ·  ${state.repoAddons.size} Addons",
                        color = TextSecondary, fontSize = 13.sp,
                        modifier = Modifier.padding(bottom = 12.dp)
                    )
                }
                val installedIds = state.installedAddons.map { it.id }.toSet()
                LazyVerticalGrid(
                    columns = GridCells.Fixed(3),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    contentPadding = PaddingValues(bottom = 32.dp)
                ) {
                    items(state.repoAddons, key = { it.id }) { manifest ->
                        RepoAddonCard(
                            manifest = manifest,
                            isInstalled = manifest.id in installedIds,
                            onInstall = { onInstall(manifest) }
                        )
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalTvMaterial3Api::class)
@Composable
private fun RepoAddonCard(
    manifest: AddonManifest,
    isInstalled: Boolean,
    onInstall: () -> Unit
) {
    val canActOnCard = !isInstalled
    Surface(
        onClick = {
            if (canActOnCard) {
                onInstall()
            }
        },
        colors = ClickableSurfaceDefaults.colors(
            containerColor = SurfaceCard,
            focusedContainerColor = SurfaceCardHover
        )
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                AsyncImage(
                    model = manifest.iconUrl.ifEmpty { null },
                    contentDescription = manifest.name,
                    modifier = Modifier.size(36.dp)
                )
                Spacer(Modifier.width(8.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        manifest.name, color = TextPrimary, fontSize = 13.sp,
                        fontWeight = FontWeight.SemiBold, maxLines = 1, overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        "v${manifest.version}  ${manifest.author}",
                        color = TextSecondary, fontSize = 10.sp, maxLines = 1
                    )
                }
                RuntimeBadge(manifest)
                if (manifest.isAdult) AdultBadge()
            }
            if (manifest.description.isNotEmpty()) {
                Text(
                    manifest.description, color = TextSecondary, fontSize = 11.sp,
                    maxLines = 2, overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }
            if (manifest.supportMessage.isNotBlank()) {
                Spacer(Modifier.height(8.dp))
                Text(
                    manifest.supportMessage,
                    color = when (manifest.supportLevel) {
                        AddonSupportLevel.NATIVE -> PrimaryBlue
                        AddonSupportLevel.ADAPTER_CANDIDATE -> AccentOrange
                        AddonSupportLevel.UNSUPPORTED -> Color(0xFFE57373)
                    },
                    fontSize = 10.sp,
                    maxLines = 3,
                    overflow = TextOverflow.Ellipsis
                )
            }
            Spacer(Modifier.height(10.dp))
            if (isInstalled) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.CheckCircle, contentDescription = null, tint = PrimaryBlue, modifier = Modifier.size(14.dp))
                    Spacer(Modifier.width(4.dp))
                    Text("Installiert", color = PrimaryBlue, fontSize = 11.sp)
                }
            } else if (manifest.supportLevel != AddonSupportLevel.NATIVE) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        Icons.Default.Info,
                        contentDescription = null,
                        tint = if (manifest.supportLevel == AddonSupportLevel.ADAPTER_CANDIDATE) AccentOrange else Color(0xFFE57373),
                        modifier = Modifier.size(14.dp)
                    )
                    Spacer(Modifier.width(6.dp))
                    Text(
                        if (manifest.supportLevel == AddonSupportLevel.ADAPTER_CANDIDATE) "Adapter-Kandidat" else "Nicht direkt unterstuetzt",
                        color = if (manifest.supportLevel == AddonSupportLevel.ADAPTER_CANDIDATE) AccentOrange else Color(0xFFE57373),
                        fontSize = 11.sp
                    )
                }
            } else {
                Surface(
                    onClick = onInstall,
                    colors = ClickableSurfaceDefaults.colors(
                        containerColor = PrimaryBlue.copy(.2f),
                        focusedContainerColor = PrimaryBlue
                    ),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(vertical = 6.dp, horizontal = 10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Icon(Icons.Default.Download, contentDescription = null, tint = PrimaryBlue, modifier = Modifier.size(14.dp))
                        Spacer(Modifier.width(4.dp))
                        Text("Installieren", color = PrimaryBlue, fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
                    }
                }
            }
        }
    }
}

// ══════════════════════════════════════════════════════════════════════════════
// Tab: ZIP von URL
// ══════════════════════════════════════════════════════════════════════════════

@Composable
private fun RuntimeBadge(manifest: AddonManifest) {
    val (label, color) = when (manifest.supportLevel) {
        AddonSupportLevel.NATIVE -> "JS" to PrimaryBlue
        AddonSupportLevel.ADAPTER_CANDIDATE -> "Kodi Adapter" to AccentOrange
        AddonSupportLevel.UNSUPPORTED -> {
            if (manifest.runtime == AddonRuntime.KODI_PYTHON) {
                "Kodi Python" to Color(0xFFE57373)
            } else {
                "Extern" to TextSecondary
            }
        }
    }

    Spacer(Modifier.width(8.dp))
    Text(
        label,
        color = color,
        fontSize = 9.sp,
        fontWeight = FontWeight.Bold,
        modifier = Modifier
            .background(color.copy(.15f))
            .padding(horizontal = 6.dp, vertical = 3.dp)
    )
}

@OptIn(ExperimentalTvMaterial3Api::class)
@Composable
private fun ZipTab(onOpenDialog: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().padding(48.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(Icons.Default.Link, contentDescription = null, tint = PrimaryBlue, modifier = Modifier.size(56.dp))
        Spacer(Modifier.height(16.dp))
        Text("Addon direkt von ZIP-URL installieren", color = TextPrimary, fontSize = 18.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(8.dp))
        Text(
            "Wenn du die direkte Download-URL einer Addon-ZIP-Datei kennst,\nkannst du sie hier ohne Repo installieren.",
            color = TextSecondary, fontSize = 14.sp
        )
        Spacer(Modifier.height(24.dp))
        Surface(
            onClick = onOpenDialog,
            colors = ClickableSurfaceDefaults.colors(
                containerColor = PrimaryBlue,
                focusedContainerColor = Focused
            )
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 28.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(Icons.Default.Download, contentDescription = null, tint = Color.White, modifier = Modifier.size(20.dp))
                Spacer(Modifier.width(10.dp))
                Text("ZIP-URL eingeben", color = Color.White, fontSize = 15.sp, fontWeight = FontWeight.SemiBold)
            }
        }
    }
}

// ══════════════════════════════════════════════════════════════════════════════
// Gemeinsame Dialoge
// ══════════════════════════════════════════════════════════════════════════════

@OptIn(ExperimentalTvMaterial3Api::class)
@Composable
fun InputDialog(
    title: String,
    hint: String,
    value: String,
    onValueChange: (String) -> Unit,
    onConfirm: () -> Unit,
    onDismiss: () -> Unit,
    singleLine: Boolean = true,
    minLines: Int = 1,
    maxLines: Int = 1
) {
    val focusRequester = remember { FocusRequester() }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black.copy(.7f)),
        contentAlignment = Alignment.Center
    ) {
        Surface(
            onClick = {},
            colors = ClickableSurfaceDefaults.colors(containerColor = SurfaceCard),
            modifier = Modifier.width(600.dp)
        ) {
            Column(modifier = Modifier.padding(32.dp)) {
                Text(title, color = TextPrimary, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(20.dp))

                // ── Textfeld ──────────────────────────────────────────────────
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .then(if (!singleLine) Modifier.heightIn(min = 100.dp) else Modifier)
                        .background(SurfaceDark)
                        .border(1.dp, if (value.isNotEmpty()) PrimaryBlue else TextSecondary.copy(.4f))
                        .padding(horizontal = 16.dp, vertical = 12.dp)
                ) {
                    if (value.isEmpty()) {
                        Text(hint, color = TextSecondary.copy(.6f), fontSize = 14.sp)
                    }
                    BasicTextField(
                        value = value,
                        onValueChange = onValueChange,
                        textStyle = TextStyle(color = TextPrimary, fontSize = 14.sp),
                        cursorBrush = SolidColor(PrimaryBlue),
                        singleLine = singleLine,
                        minLines = if (singleLine) 1 else minLines.coerceAtLeast(1),
                        maxLines = if (singleLine) 1 else maxLines.coerceAtLeast(1),
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Uri,
                            imeAction = if (singleLine) ImeAction.Done else ImeAction.Default
                        ),
                        keyboardActions = KeyboardActions(onDone = { if (singleLine) onConfirm() }),
                        modifier = Modifier
                            .fillMaxWidth()
                            .focusRequester(focusRequester)
                    )
                }

                Spacer(Modifier.height(8.dp))
                Text(
                    if (singleLine) {
                        "Tipp: Drücke OK auf der Fernbedienung um die Tastatur zu öffnen"
                    } else {
                        "Mehrere URLs: eine Zeile pro URL. Nur JavaScript-Addons sind installierbar."
                    },
                    color = TextSecondary, fontSize = 11.sp
                )

                Spacer(Modifier.height(24.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    Surface(
                        onClick = onConfirm,
                        colors = ClickableSurfaceDefaults.colors(
                            containerColor = PrimaryBlue,
                            focusedContainerColor = Focused
                        )
                    ) {
                        Text("Bestätigen", color = Color.White, modifier = Modifier.padding(horizontal = 20.dp, vertical = 10.dp))
                    }
                    Surface(
                        onClick = onDismiss,
                        colors = ClickableSurfaceDefaults.colors(
                            containerColor = SurfaceCardHover,
                            focusedContainerColor = SurfaceCard
                        )
                    ) {
                        Text("Abbrechen", color = TextPrimary, modifier = Modifier.padding(horizontal = 20.dp, vertical = 10.dp))
                    }
                }
            }
        }
    }

    LaunchedEffect(Unit) {
        runCatching { focusRequester.requestFocus() }
    }
}

@OptIn(ExperimentalTvMaterial3Api::class)
@Composable
private fun InstallConfirmDialog(
    manifest: AddonManifest,
    onConfirm: () -> Unit,
    onDismiss: () -> Unit
) {
    Box(
        modifier = Modifier.fillMaxSize().background(Color.Black.copy(.65f)),
        contentAlignment = Alignment.Center
    ) {
        Surface(
            onClick = {},
            colors = ClickableSurfaceDefaults.colors(containerColor = SurfaceCard),
            modifier = Modifier.width(500.dp)
        ) {
            Column(modifier = Modifier.padding(32.dp)) {
                Text("Addon installieren?", color = TextPrimary, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(12.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    AsyncImage(model = manifest.iconUrl.ifEmpty { null }, contentDescription = null, modifier = Modifier.size(40.dp))
                    Spacer(Modifier.width(12.dp))
                    Column {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(manifest.name, color = TextPrimary, fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
                            if (manifest.isAdult) { Spacer(Modifier.width(8.dp)); AdultBadge() }
                        }
                        Text("von ${manifest.author}  ·  v${manifest.version}", color = TextSecondary, fontSize = 12.sp)
                    }
                }
                if (manifest.isAdult) {
                    Spacer(Modifier.height(12.dp))
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(AccentOrange.copy(.1f))
                            .padding(10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Default.Warning, contentDescription = null, tint = AccentOrange, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(8.dp))
                        Text("Dieses Addon enthält Inhalte für Erwachsene (18+).", color = AccentOrange, fontSize = 12.sp)
                    }
                }
                Spacer(Modifier.height(24.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    Surface(
                        onClick = onConfirm,
                        colors = ClickableSurfaceDefaults.colors(containerColor = PrimaryBlue, focusedContainerColor = Focused)
                    ) {
                        Text("Installieren", color = Color.White, modifier = Modifier.padding(horizontal = 20.dp, vertical = 10.dp))
                    }
                    Surface(
                        onClick = onDismiss,
                        colors = ClickableSurfaceDefaults.colors(containerColor = SurfaceCardHover, focusedContainerColor = SurfaceCard)
                    ) {
                        Text("Abbrechen", color = TextPrimary, modifier = Modifier.padding(horizontal = 20.dp, vertical = 10.dp))
                    }
                }
            }
        }
    }
}

// ══════════════════════════════════════════════════════════════════════════════
// Kleine Hilfselemente
// ══════════════════════════════════════════════════════════════════════════════

@OptIn(ExperimentalTvMaterial3Api::class)
@Composable
private fun TabBtn(label: String, selected: Boolean, onClick: () -> Unit) {
    Surface(
        onClick = onClick,
        colors = ClickableSurfaceDefaults.colors(
            containerColor = if (selected) PrimaryBlue else SurfaceCard,
            focusedContainerColor = if (selected) Focused else SurfaceCardHover
        )
    ) {
        Text(
            label, color = TextPrimary, fontSize = 13.sp,
            modifier = Modifier.padding(horizontal = 20.dp, vertical = 9.dp)
        )
    }
}

@OptIn(ExperimentalTvMaterial3Api::class)
@Composable
private fun SmallBtn(
    label: String,
    containerColor: Color,
    focusedColor: Color,
    textColor: Color,
    onClick: () -> Unit
) {
    Surface(
        onClick = onClick,
        colors = ClickableSurfaceDefaults.colors(containerColor = containerColor, focusedContainerColor = focusedColor)
    ) {
        Text(label, color = textColor, fontSize = 12.sp, modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp))
    }
}

@OptIn(ExperimentalTvMaterial3Api::class)
@Composable
private fun IconBtn(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    tint: Color,
    size: androidx.compose.ui.unit.Dp = 16.dp,
    onClick: () -> Unit
) {
    Surface(
        onClick = onClick,
        colors = ClickableSurfaceDefaults.colors(
            containerColor = Color.Transparent,
            focusedContainerColor = tint.copy(.2f)
        )
    ) {
        Icon(icon, contentDescription = null, tint = tint, modifier = Modifier.padding(4.dp).size(size))
    }
}

@Composable
private fun AdultBadge() {
    Text(
        "18+",
        color = AccentOrange,
        fontSize = 9.sp,
        fontWeight = FontWeight.Bold,
        modifier = Modifier
            .background(AccentOrange.copy(.15f))
            .padding(horizontal = 4.dp, vertical = 2.dp)
    )
}

@Composable
private fun EmptyHint(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    subtitle: String
) {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(icon, contentDescription = null, tint = TextSecondary.copy(.5f), modifier = Modifier.size(52.dp))
            Spacer(Modifier.height(12.dp))
            Text(title, color = TextSecondary, fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
            Spacer(Modifier.height(6.dp))
            Text(subtitle, color = TextSecondary.copy(.7f), fontSize = 13.sp)
        }
    }
}

@OptIn(ExperimentalTvMaterial3Api::class)
@Composable
private fun Toast(message: String, isError: Boolean, onDismiss: () -> Unit) {
    Box(modifier = Modifier.fillMaxSize().padding(24.dp), contentAlignment = Alignment.BottomCenter) {
        Surface(
            onClick = onDismiss,
            colors = ClickableSurfaceDefaults.colors(
                containerColor = if (isError) Color(0xFFB71C1C) else Color(0xFF2E7D32)
            )
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 20.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    if (isError) Icons.Default.ErrorOutline else Icons.Default.CheckCircle,
                    contentDescription = null, tint = Color.White, modifier = Modifier.size(18.dp)
                )
                Spacer(Modifier.width(10.dp))
                Text(message, color = Color.White, fontSize = 14.sp)
            }
        }
    }
}
