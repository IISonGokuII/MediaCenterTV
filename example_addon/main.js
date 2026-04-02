/**
 * MediaCenter TV — Addon-API Beispiel
 *
 * Jedes Addon muss folgende Funktionen exportieren:
 *   getCategories()          → AddonResult mit categories[]
 *   getItems(args)           → AddonResult mit items[]
 *   getStreamLinks(args)     → AddonResult mit items[0].streamUrl
 *
 * httpGet(url) / httpPost(url, body) stehen zur Verfügung.
 * Alle Funktionen geben JSON-Strings zurück (wird vom Host geparst).
 */

// ── Kategorien abrufen ────────────────────────────────────────────────────────
function getCategories(args) {
    return {
        categories: [
            { id: "cat_new",     title: "Neueste",        url: "https://api.example.com/videos?sort=new" },
            { id: "cat_top",     title: "Top Videos",     url: "https://api.example.com/videos?sort=top" },
            { id: "cat_popular", title: "Beliebt",        url: "https://api.example.com/videos?sort=popular" }
        ],
        items: []
    };
}

// ── Items einer Kategorie abrufen ─────────────────────────────────────────────
function getItems(args) {
    var url = args.url || "https://api.example.com/videos";
    var page = args.page || "1";

    // In echten Addons: var html = httpGet(url + "&page=" + page);
    // Dann HTML parsen oder JSON verarbeiten

    return {
        categories: [],
        items: [
            {
                id: "item_1",
                title: "Beispiel Video 1",
                description: "Beschreibung des ersten Videos",
                thumbnailUrl: "https://picsum.photos/seed/addon1/320/180",
                streamUrl: "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/BigBuckBunny.mp4",
                type: "movie",
                duration: 596000,
                year: 2024,
                rating: 8.5,
                isPlayable: true
            },
            {
                id: "item_2",
                title: "Beispiel Video 2",
                description: "Beschreibung des zweiten Videos",
                thumbnailUrl: "https://picsum.photos/seed/addon2/320/180",
                streamUrl: "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/ElephantsDream.mp4",
                type: "movie",
                duration: 653000,
                year: 2023,
                rating: 7.2,
                isPlayable: true
            }
        ],
        nextPageUrl: url + "&page=" + (parseInt(page) + 1)
    };
}

// ── Stream-Links für ein Item auflösen ────────────────────────────────────────
function getStreamLinks(args) {
    var itemId = args.id || "";

    // In echten Addons wird hier die Detail-Seite abgerufen und der Stream-Link extrahiert
    return {
        items: [
            {
                id: itemId,
                title: "Stream",
                streamUrl: "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/BigBuckBunny.mp4",
                type: "video",
                isPlayable: true,
                extras: {
                    quality: "1080p",
                    language: "de"
                }
            }
        ]
    };
}

// ── Suche ─────────────────────────────────────────────────────────────────────
function search(args) {
    var query = args.query || "";
    return {
        items: [
            {
                id: "search_1",
                title: "Suchergebnis für: " + query,
                thumbnailUrl: "https://picsum.photos/seed/search/320/180",
                streamUrl: "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/BigBuckBunny.mp4",
                type: "movie",
                isPlayable: true
            }
        ]
    };
}
