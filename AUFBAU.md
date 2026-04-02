# MediaCenter TV — Aufbau & Anleitung

## Projektstruktur

```
MediaCenterTV/
├── app/src/main/kotlin/com/mediacenter/tv/
│   ├── MediaCenterApp.kt          # Application (Hilt + WorkManager)
│   ├── MainActivity.kt            # Entry Point
│   ├── di/AppModule.kt            # Hilt DI (DB, HTTP, Gson)
│   ├── data/
│   │   ├── addon/
│   │   │   ├── AddonManager.kt    # ZIP-Download, JS-Ausführung (Rhino)
│   │   │   └── model/Addon.kt     # Addon-Datenmodelle
│   │   ├── download/
│   │   │   ├── DownloadItem.kt    # DB-Entity
│   │   │   ├── DownloadRepository.kt
│   │   │   └── DownloadWorker.kt  # WorkManager-Worker
│   │   ├── db/
│   │   │   ├── AppDatabase.kt     # Room DB
│   │   │   └── dao/               # DAO-Interfaces
│   │   └── media/WatchHistoryEntry.kt
│   ├── domain/model/
│   │   └── MediaItem.kt           # Core-Datenmodell
│   └── ui/
│       ├── theme/Theme.kt         # Dunkles TV-Theme
│       ├── navigation/NavGraph.kt # Compose Navigation
│       ├── home/                  # Kachel-Design Hauptseite
│       ├── player/                # Media3 Player
│       ├── addons/                # Addon-Manager
│       ├── downloads/             # Download-Manager
│       └── settings/              # Einstellungen
└── example_addon/
    ├── addon.json                 # Addon-Manifest
    ├── main.js                    # Addon-Script (API-Vorlage)
    └── addon_repo.json            # Repo-Manifest-Vorlage
```

## Build & Installation

### Voraussetzungen
- Android Studio Ladybug (2024.2) oder neuer
- JDK 17
- Android SDK 35
- Android TV Gerät oder Emulator (API 21+)

### Projekt öffnen
1. Android Studio öffnen
2. `File → Open` → Ordner `MediaCenterTV` wählen
3. Gradle-Sync abwarten
4. `Run → Run 'app'` auf Android TV Gerät/Emulator

### APK erstellen
```bash
./gradlew assembleRelease
```

## Addon-System

### Eigenes Addon erstellen
1. `main.js` mit den Pflicht-Funktionen erstellen (siehe `example_addon/main.js`)
2. `addon.json` Manifest erstellen
3. Beides in eine ZIP-Datei packen
4. ZIP-URL in MediaCenter TV eingeben (`Addons → Von URL`)

### Addon-API (JavaScript)
```javascript
// Pflicht-Funktionen:
function getCategories(args) { return { categories: [...] }; }
function getItems(args)      { return { items: [...] }; }
function getStreamLinks(args){ return { items: [{ streamUrl: "..." }] }; }
function search(args)        { return { items: [...] }; }
```

### Repo hosten
- `addon_repo.json` auf einem Webserver ablegen
- URL in `AddonsViewModel.DEFAULT_REPOS` eintragen oder in Settings eingeben

## Technologie-Stack

| Komponente | Bibliothek |
|---|---|
| UI | Jetpack Compose for TV (`androidx.tv:tv-material:1.0.0-beta01`) |
| Player | Media3 / ExoPlayer 1.4.1 |
| DI | Hilt 2.51.1 |
| Datenbank | Room 2.6.1 |
| Netzwerk | Retrofit + OkHttp |
| Downloads | WorkManager 2.9.1 |
| Bilder | Coil 2.7.0 |
| Addon-Engine | Mozilla Rhino (JavaScript) |
| Architektur | MVVM + Clean Architecture + Repository Pattern |

## Unterstützte Stream-Formate
- MP4, MKV, AVI (via ExoPlayer)
- HLS (.m3u8) — `media3-exoplayer-hls`
- DASH (.mpd) — `media3-exoplayer-dash`
- Direktlinks zu Video-Dateien
