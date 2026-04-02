function getCategories(args) {
    return {
        categories: [
            { id: "featured", title: "Empfohlen", url: "featured" },
            { id: "live", title: "Live Streams", url: "live" },
            { id: "docs", title: "Kurzclips", url: "docs" }
        ],
        items: []
    };
}

function getItems(args) {
    var target = (args && (args.url || args.id)) || "featured";

    if (target === "live") {
        return {
            categories: [],
            items: [
                {
                    id: "live_1",
                    title: "Tears of Steel (HLS)",
                    description: "Schneller HLS-Teststream fuer die Player-Pipeline.",
                    thumbnailUrl: "https://picsum.photos/seed/live1/320/180",
                    backdropUrl: "https://picsum.photos/seed/live1b/1280/720",
                    streamUrl: "https://test-streams.mux.dev/x36xhzz/x36xhzz.m3u8",
                    type: "live",
                    isPlayable: true
                }
            ]
        };
    }

    if (target === "docs") {
        return {
            categories: [],
            items: [
                {
                    id: "doc_1",
                    title: "Big Buck Bunny",
                    description: "MP4-Testvideo fuer direkte Wiedergabe.",
                    thumbnailUrl: "https://picsum.photos/seed/doc1/320/180",
                    backdropUrl: "https://picsum.photos/seed/doc1b/1280/720",
                    streamUrl: "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/BigBuckBunny.mp4",
                    type: "movie",
                    duration: 596000,
                    year: 2024,
                    rating: 8.2,
                    isPlayable: true
                },
                {
                    id: "doc_2",
                    title: "Elephant's Dream",
                    description: "Zweites MP4-Testvideo fuer schnelle UI-Tests.",
                    thumbnailUrl: "https://picsum.photos/seed/doc2/320/180",
                    backdropUrl: "https://picsum.photos/seed/doc2b/1280/720",
                    streamUrl: "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/ElephantsDream.mp4",
                    type: "movie",
                    duration: 653000,
                    year: 2023,
                    rating: 7.5,
                    isPlayable: true
                }
            ]
        };
    }

    return {
        categories: [],
        items: [
            {
                id: "featured_1",
                title: "Sintel Trailer",
                description: "Direkter MP4-Stream fuer den schnellen Start.",
                thumbnailUrl: "https://picsum.photos/seed/feature1/320/180",
                backdropUrl: "https://picsum.photos/seed/feature1b/1280/720",
                streamUrl: "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/Sintel.mp4",
                type: "movie",
                duration: 888000,
                year: 2024,
                rating: 8.1,
                isPlayable: true
            },
            {
                id: "folder_live",
                title: "Weitere Streams",
                description: "Ordnerbeispiel fuer nested Browse-Ansichten.",
                thumbnailUrl: "https://picsum.photos/seed/folder/320/180",
                type: "series",
                isPlayable: false,
                extras: {
                    id: "live",
                    url: "live"
                }
            }
        ]
    };
}

function getStreamLinks(args) {
    var url = (args && (args.streamUrl || args.url)) || "";
    if (!url) {
        return { items: [] };
    }
    return {
        items: [
            {
                id: (args && args.id) || "stream",
                title: (args && args.title) || "Stream",
                streamUrl: url,
                type: "video",
                isPlayable: true
            }
        ]
    };
}

function search(args) {
    var query = ((args && args.query) || "").toLowerCase();
    var allItems = getItems({ url: "featured" }).items
        .concat(getItems({ url: "docs" }).items)
        .concat(getItems({ url: "live" }).items);

    if (!query) {
        return { items: allItems.slice(0, 3) };
    }

    var filtered = allItems.filter(function(item) {
        return (item.title || "").toLowerCase().indexOf(query) >= 0 ||
            (item.description || "").toLowerCase().indexOf(query) >= 0;
    });

    return { items: filtered };
}
