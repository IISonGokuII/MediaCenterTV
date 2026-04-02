var USER_AGENT = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/134.0 Safari/537.36";

var XVIDEOS_BASE = "https://www.xvideos.com/";
var XNXX_BASE = "https://www.xnxx.com/";
var XVIDEOS_BEST_URL = XVIDEOS_BASE + "best";
var XVIDEOS_PORNSTARS_URL = XVIDEOS_BASE + "pornstars-index";
var XNXX_BEST_URL = XNXX_BASE + "best";
var XNXX_HITS_URL = XNXX_BASE + "hits";
var XNXX_CATEGORIES_URL = XNXX_BASE;
var BTBF_BASE = "https://de.borntobefuck.com/";
var CAMCAPS_BASE = "https://camcaps.tv/";
var XMOVIES_BASE = "https://xmoviesforyou.com/";
var SXYPRN_BASE = "https://sxyprn.com/";
var PORNHOARDER_BASE = "https://pornhoarder.tv/";
var HORNYSIMP_BASE = "https://hornysimp.com/";
var PORNTREX_BASE = "https://www.porntrex.tv/";
var PIMPBUNNY_BASE = "https://pimpbunny.com/";
var THOTHD_BASE = "https://thothd.com/de/";
var EROTHOTS_BASE = "https://erothots.co/";
var HORNYFAP_BASE = "https://hornyfap.tv/";

var BTBF_VIDEOS_URL = BTBF_BASE + "videos";
var BTBF_CATEGORIES_URL = BTBF_BASE + "kategorien";
var BTBF_MODELS_URL = BTBF_BASE + "models";
var BTBF_PAGE_SIZE = 12;

var CAMCAPS_VIDEOS_URL = CAMCAPS_BASE + "videos";
var CAMCAPS_CATEGORIES_URL = CAMCAPS_BASE + "categories";
var XMOVIES_HOME_URL = XMOVIES_BASE;
var XMOVIES_CATEGORIES_URL = XMOVIES_BASE + "categories";
var XMOVIES_TAGS_URL = XMOVIES_BASE + "tags";
var XMOVIES_PORNSTARS_URL = XMOVIES_BASE + "pornstars";
var XMOVIES_STUDIOS_URL = XMOVIES_BASE + "studios";
var SXYPRN_HOME_URL = SXYPRN_BASE;
var SXYPRN_PORNSTARS_URL = SXYPRN_BASE + "pornstars";
var SXYPRN_KEYS_URL = SXYPRN_BASE + "searches/0.html";
var SXYPRN_TOP_URL = SXYPRN_BASE + "popular/top-pop.html";
var SXYPRN_VIEWED_URL = SXYPRN_BASE + "popular/top-viewed.html";
var SXYPRN_ORGASMIC_URL = SXYPRN_BASE + "orgasm";
var PORNHOARDER_LATEST_URL = PORNHOARDER_BASE + "search/?search=&sort=0";
var PORNHOARDER_POPULAR_URL = PORNHOARDER_BASE + "search/?search=&sort=2";
var PORNHOARDER_TRENDING_URL = PORNHOARDER_BASE + "trending-videos/";
var PORNHOARDER_RANDOM_URL = PORNHOARDER_BASE + "random-videos/";
var PORNHOARDER_CATEGORIES_URL = PORNHOARDER_BASE + "categories/";
var PORNHOARDER_STARS_URL = PORNHOARDER_BASE + "porn-stars/";
var PORNHOARDER_STUDIOS_URL = PORNHOARDER_BASE + "porn-studios/";
var HORNYSIMP_LEAKED_URL = HORNYSIMP_BASE + "leaked-clips/";
var HORNYSIMP_HD_URL = HORNYSIMP_BASE + "hd-porns/";
var HORNYSIMP_JAV_URL = HORNYSIMP_BASE + "jav/";
var HORNYSIMP_MODELS_URL = HORNYSIMP_BASE + "models/";
var PORNTREX_LATEST_URL = PORNTREX_BASE + "latest-updates/";
var PORNTREX_CATEGORIES_URL = PORNTREX_BASE + "categories/";
var PORNTREX_MODELS_URL = PORNTREX_BASE + "models/";
var PORNTREX_4K_URL = PORNTREX_BASE + "categories/4k-porn/";
var PIMPBUNNY_VIDEOS_URL = PIMPBUNNY_BASE + "videos/";
var PIMPBUNNY_ALBUMS_URL = PIMPBUNNY_BASE + "albums/";
var PIMPBUNNY_MODELS_URL = PIMPBUNNY_BASE + "onlyfans-creators/";
var PIMPBUNNY_CATEGORIES_URL = PIMPBUNNY_BASE + "categories/";
var PIMPBUNNY_TAGS_URL = PIMPBUNNY_BASE + "tags/";
var PIMPBUNNY_SEARCH_URL = PIMPBUNNY_BASE + "search/";
var THOTHD_VIDEOS_URL = THOTHD_BASE + "videos/";
var THOTHD_MODELS_URL = THOTHD_BASE + "models/";
var THOTHD_CATEGORIES_URL = THOTHD_BASE + "categories/";
var HORNYFAP_VIDEOS_URL = HORNYFAP_BASE;
var HORNYFAP_MODELS_URL = HORNYFAP_BASE + "models/";
var HORNYFAP_CATEGORIES_URL = HORNYFAP_BASE + "categories/";
var EROTHOTS_VIDEOS_URL = EROTHOTS_BASE;
var EROTHOTS_NEW_URL = EROTHOTS_BASE + "videos/new";
var HTML_CACHE = {};
var HTML_CACHE_KEYS = [];
var HTML_CACHE_LIMIT = 24;
var HTML_CACHE_MAX_LENGTH = 250000;

function getCategories(args) {
    return {
        categories: [
            categoryItem("xvideos", "Cumination: xVideos", XVIDEOS_BASE, ""),
            categoryItem("xnxx", "Cumination: XNXX", XNXX_BASE + "todays-selection", ""),
            categoryItem("btbf", "Cumination: BornToBeFuck", BTBF_VIDEOS_URL, ""),
            categoryItem("camcaps", "Cumination: CamCaps", CAMCAPS_VIDEOS_URL, ""),
            categoryItem("xmovies", "Cumination: XMoviesForYou", XMOVIES_HOME_URL, ""),
            categoryItem("sxyprn", "Cumination: SxyPrn", SXYPRN_HOME_URL, ""),
            categoryItem("pornhoarder", "Cumination: PornHoarder", PORNHOARDER_STARS_URL, ""),
            categoryItem("hornysimp", "Cumination: HornySimp", HORNYSIMP_BASE, ""),
            categoryItem("porntrex", "Cumination: PornTrex", PORNTREX_LATEST_URL, ""),
            categoryItem("hornyfap", "Cumination: HornyFap", HORNYFAP_VIDEOS_URL, ""),
            categoryItem("thothd", "Cumination: ThotHD", THOTHD_VIDEOS_URL, ""),
            categoryItem("erothots", "Cumination: EroThots", EROTHOTS_VIDEOS_URL, ""),
            categoryItem("pimpbunny", "Cumination: PimpBunny", PIMPBUNNY_VIDEOS_URL, "")
        ],
        items: []
    };
}

function getItems(args) {
    var provider = detectProvider(args);
    if (provider === "xvideos") {
        return getXVideosItems(args || {});
    }
    if (provider === "xnxx") {
        return getXNXXItems(args || {});
    }
    if (provider === "btbf") {
        return getBTBFItems(args || {});
    }
    if (provider === "camcaps") {
        return getCamCapsItems(args || {});
    }
    if (provider === "xmovies") {
        return getXMoviesItems(args || {});
    }
    if (provider === "sxyprn") {
        return getSxyPrnItems(args || {});
    }
    if (provider === "pornhoarder") {
        return getPornHoarderItems(args || {});
    }
    if (provider === "hornysimp") {
        return getHornySimpItems(args || {});
    }
    if (provider === "porntrex" || provider === "porntrex4k") {
        return getPornTrexItems(args || {});
    }
    if (provider === "hornyfap") {
        return getHornyFapItems(args || {});
    }
    if (provider === "thothd") {
        return getThotHDItems(args || {});
    }
    if (provider === "erothots") {
        return getEroThotsItems(args || {});
    }
    if (provider === "pimpbunny") {
        return getPimpBunnyItems(args || {});
    }

    return {
        categories: [],
        items: [
            folderItem(
                "cumination_info",
                "Cumination Light Adapter",
                {
                    provider: "info",
                    section: "info"
                },
                "",
                "Nativ angebunden bzw. gezielt adaptiert: xVideos, XNXX, BornToBeFuck, CamCaps, XMoviesForYou, SxyPrn, PornHoarder, HornySimp, HornyFap, ThotHD, EroThots und PimpBunny."
            ),
            folderItem(
                "cumination_info_porntrex",
                "PornTrex ist verfuegbar",
                {
                    provider: "porntrex",
                    section: "home",
                    url: PORNTREX_LATEST_URL
                },
                "",
                "PornTrex mit Kategorien, Models, 4K-Pfad und nativer MP4-Aufloesung oeffnen."
            )
        ]
    };
}

function getStreamLinks(args) {
    var provider = detectProvider(args);
    if (args && args.streamUrl && !args.hosterUrl) {
        return {
            items: [
                createResolverItem(
                    provider || "direct",
                    args.streamUrl,
                    args.title || "Direkter Stream",
                    args.streamUrl,
                    [],
                    ""
                )
            ]
        };
    }
    var pageUrl = args && (args.pageUrl || args.url || args.streamUrl) || "";
    if (args && args.hosterUrl) {
        return {
            items: [
                resolveSelectedHosterItem(
                    provider || "hoster",
                    args.hosterUrl,
                    args.title || "Hoster Stream",
                    args.referer || pageUrl || args.hosterUrl
                )
            ]
        };
    }
    if (!pageUrl) {
        return { items: [] };
    }

    if (provider === "xvideos") {
        return {
            items: [extractVideoStream(pageUrl, provider, args.title || "xVideos Stream")]
        };
    }
    if (provider === "xnxx") {
        return {
            items: [extractVideoStream(pageUrl, provider, args.title || "XNXX Stream")]
        };
    }
    if (provider === "btbf") {
        return {
            items: [extractBTBFStream(pageUrl, args.title || "BornToBeFuck Stream")]
        };
    }
    if (provider === "sxyprn") {
        return {
            items: [extractSxyPrnStream(pageUrl, args.title || "SxyPrn Stream")]
        };
    }
    if (provider === "camcaps") {
        return {
            items: [extractCamCapsStream(pageUrl, args.title || "CamCaps Stream")]
        };
    }
    if (provider === "xmovies") {
        return {
            items: [extractXMoviesStream(pageUrl, args.title || "XMoviesForYou Stream")]
        };
    }
    if (provider === "pornhoarder") {
        return {
            items: [extractPornHoarderStream(pageUrl, args.title || "PornHoarder Stream")]
        };
    }
    if (provider === "hornysimp") {
        return {
            items: [extractHornySimpStream(pageUrl, args.title || "HornySimp Stream")]
        };
    }
    if (provider === "porntrex" || provider === "porntrex4k") {
        return {
            items: [extractPornTrexStream(pageUrl, args.title || "PornTrex Stream")]
        };
    }
    if (provider === "hornyfap") {
        return {
            items: [extractHornyFapStream(pageUrl, args.title || "HornyFap Stream")]
        };
    }
    if (provider === "thothd") {
        return {
            items: [extractThotHDStream(pageUrl, args.title || "ThotHD Stream")]
        };
    }
    if (provider === "erothots") {
        return {
            items: [extractEroThotsStream(pageUrl, args.title || "EroThots Stream")]
        };
    }
    if (provider === "pimpbunny") {
        return {
            items: [extractPimpBunnyStream(pageUrl, args.title || "PimpBunny Stream")]
        };
    }

    return { items: [] };
}

function getContextItems(args) {
    var provider = detectProvider(args);
    var context = resolvePerformerContext(args, provider);
    if (!context.performerName && !context.performerUrl && !context.searchUrl) {
        return { categories: [], items: [] };
    }

    return {
        categories: [],
        items: [
            folderItem(
                safeId("context_" + provider + "_" + (context.performerUrl || context.performerName)),
                context.performerName || args.title || "Profil",
                {
                    provider: provider,
                    url: context.performerUrl || context.searchUrl,
                    pageUrl: context.performerUrl || context.searchUrl,
                    section: inferPerformerSection(provider, context.performerUrl, context.searchUrl),
                    performerName: context.performerName,
                    performerUrl: context.performerUrl,
                    profileUrl: context.performerUrl,
                    modelUrl: context.performerUrl,
                    searchUrl: context.searchUrl,
                    fallbackSearchUrl: context.searchUrl,
                    performerThumbnailUrl: context.performerThumbnailUrl
                },
                context.performerThumbnailUrl,
                "Performer-Kontext"
            )
        ]
    };
}

function search(args) {
    var provider = detectProvider(args);
    var query = normalizeWhitespace(args && (args.query || args.searchQuery || args.term || args.performerName) || "");
    if (!provider || !query) {
        return { categories: [], items: [] };
    }

    var result = { categories: [], items: [] };
    if (provider === "xvideos") {
        result = parseXVideosList(buildXVideosSearchUrl(query));
    } else if (provider === "xnxx") {
        result = parseXNXXList(buildXNXXSearchUrl(query));
    } else if (provider === "btbf") {
        result = parseBTBFSearchResults(query);
    } else if (provider === "camcaps") {
        result = parseCamCapsList(buildCamCapsSearchUrl(query));
    } else if (provider === "xmovies") {
        result = parseXMoviesList(buildXMoviesSearchUrl(query), {
            performerName: query,
            searchUrl: buildXMoviesSearchUrl(query)
        });
    } else if (provider === "sxyprn") {
        result = parseSxyPrnPostList(buildSxyPrnSearchUrl(query), {
            performerName: query,
            searchUrl: buildSxyPrnSearchUrl(query)
        });
    } else if (provider === "pornhoarder") {
        result = parsePornHoarderSearch(query, 1);
    } else if (provider === "hornysimp") {
        result = parseHornySimpList(buildHornySimpSearchUrl(query), {
            performerName: query,
            searchUrl: buildHornySimpSearchUrl(query)
        });
    } else if (provider === "porntrex") {
        result = parsePornTrexScopedSearch(query, PORNTREX_LATEST_URL, "porntrex");
    } else if (provider === "porntrex4k") {
        result = parsePornTrexScopedSearch(query, PORNTREX_4K_URL, "porntrex4k");
    } else if (provider === "hornyfap") {
        result = parseKernelVideoList(buildHornyFapSearchUrl(query), HORNYFAP_BASE, "hornyfap", {
            performerName: query,
            searchUrl: buildHornyFapSearchUrl(query)
        });
    } else if (provider === "thothd") {
        result = parseKernelVideoList(buildThotHDSearchUrl(query), THOTHD_BASE, "thothd", {
            performerName: query,
            searchUrl: buildThotHDSearchUrl(query)
        });
    } else if (provider === "erothots") {
        result = parseEroThotsList(buildEroThotsSearchUrl(query), {
            performerName: query,
            searchUrl: buildEroThotsSearchUrl(query)
        });
    } else if (provider === "pimpbunny") {
        result = parsePimpBunnyList(buildPimpBunnySearchUrl(query), {
            performerName: query,
            searchUrl: buildPimpBunnySearchUrl(query)
        });
    } else {
        return { categories: [], items: [] };
    }

    return filterSearchResults(result, query);
}

function getXVideosItems(args) {
    var url = args.url || XVIDEOS_BASE;
    var section = args.section || "home";
    if (url.indexOf("provider:") === 0) {
        url = XVIDEOS_BASE;
    }
    if (section === "categories") {
        return parseXVideosCategories();
    }

    var result = parseXVideosList(url);
    if (section === "home") {
        result.items.unshift(
            folderItem(
                "xvideos_categories",
                "xVideos Kategorien",
                {
                    provider: "xvideos",
                    section: "categories",
                    url: XVIDEOS_BASE
                },
                "",
                "Kategorien aus dem xVideos-Menue oeffnen."
            )
        );
        result.items.unshift(
            folderItem(
                "xvideos_best",
                "xVideos Best Videos",
                {
                    provider: "xvideos",
                    section: "page",
                    url: XVIDEOS_BEST_URL
                },
                "",
                "Best Videos oeffnen."
            )
        );
        result.items.unshift(
            folderItem(
                "xvideos_reload",
                "xVideos neu laden",
                {
                    provider: "xvideos",
                    section: "home",
                    url: XVIDEOS_BASE
                },
                "",
                "Startseite erneut laden."
            )
        );
    }
    return result;
}

function getXNXXItems(args) {
    var url = args.url || (XNXX_BASE + "todays-selection");
    var section = args.section || "home";
    if (url.indexOf("provider:") === 0) {
        url = XNXX_BASE + "todays-selection";
    }
    if (section === "categories") {
        return parseXNXXCategories();
    }

    var result = parseXNXXList(url);
    if (section === "home") {
        result.items.unshift(
            folderItem(
                "xnxx_categories",
                "XNXX Kategorien",
                {
                    provider: "xnxx",
                    section: "categories",
                    url: XNXX_CATEGORIES_URL
                },
                "",
                "Top-Kategorien der Quelle oeffnen."
            )
        );
        result.items.unshift(
            folderItem(
                "xnxx_hits",
                "XNXX Hits",
                {
                    provider: "xnxx",
                    section: "page",
                    url: XNXX_HITS_URL
                },
                "",
                "Hits der Quelle oeffnen."
            )
        );
        result.items.unshift(
            folderItem(
                "xnxx_best",
                "XNXX Best Of",
                {
                    provider: "xnxx",
                    section: "page",
                    url: XNXX_BEST_URL
                },
                "",
                "Best-Of-Liste oeffnen."
            )
        );
        result.items.unshift(
            folderItem(
                "xnxx_reload",
                "XNXX neu laden",
                {
                    provider: "xnxx",
                    section: "home",
                    url: XNXX_BASE + "todays-selection"
                },
                "",
                "Today's selection erneut laden."
            )
        );
    }
    return result;
}

function getBTBFItems(args) {
    var url = args.url || BTBF_VIDEOS_URL;
    var section = args.section || "home";

    if (url.indexOf("provider:") === 0) {
        url = BTBF_VIDEOS_URL;
    }

    if (section === "countries") {
        return parseBTBFCountries();
    }
    if (section === "country") {
        return buildBTBFCountryMenu(
            url,
            args.countryName || inferBTBFCountryName(url),
            args.thumbnailUrl || "",
            args.modelsUrl || "",
            args.videosUrl || ""
        );
    }
    if (section === "country_models") {
        return parseBTBFCountryTopModels(url, args.countryName || inferBTBFCountryName(url));
    }
    if (section === "categories" || stripQueryAndHash(url) === stripQueryAndHash(BTBF_CATEGORIES_URL)) {
        return parseBTBFCategories(url);
    }
    if (section === "model_videos" || isBTBFModelProfileUrl(url)) {
        return parseBTBFVideoList(url);
    }
    if (section === "models" || isBTBFModelsDirectoryUrl(url)) {
        return parseBTBFModels(url);
    }

    var result = parseBTBFVideoList(url);
    if (section === "home") {
        result.items.unshift(
            folderItem(
                "btbf_reload",
                "BornToBeFuck neu laden",
                {
                    provider: "btbf",
                    section: "home",
                    url: BTBF_VIDEOS_URL
                },
                "",
                "Neueste BornToBeFuck-Videos erneut laden."
            )
        );
        result.items.unshift(
            folderItem(
                "btbf_categories",
                "BornToBeFuck Kategorien",
                {
                    provider: "btbf",
                    section: "categories",
                    url: BTBF_CATEGORIES_URL
                },
                "",
                "Alle Kategorien der Quelle oeffnen."
            )
        );
        result.items.unshift(
            folderItem(
                "btbf_models",
                "BornToBeFuck Models",
                {
                    provider: "btbf",
                    section: "models",
                    url: BTBF_MODELS_URL
                },
                "",
                "Alle Models der Quelle oeffnen."
            )
        );
        result.items.unshift(
            folderItem(
                "btbf_countries",
                "BornToBeFuck Laender",
                {
                    provider: "btbf",
                    section: "countries",
                    url: BTBF_MODELS_URL
                },
                "",
                "Nach Land mit Top Models und neuen Videos browsen."
            )
        );
    }
    return result;
}

function getCamCapsItems(args) {
    var url = args.url || CAMCAPS_VIDEOS_URL;
    var section = args.section || "home";
    if (url.indexOf("provider:") === 0) {
        url = CAMCAPS_VIDEOS_URL;
    }

    if (section === "detail" || stripQueryAndHash(url).indexOf("/video/") >= 0) {
        return parseCamCapsDetail(url, args);
    }
    if (section === "categories" || stripQueryAndHash(url).indexOf("/categories") >= 0) {
        return parseCamCapsCategories(url);
    }

    var result = parseCamCapsList(url);
    if (section === "home") {
        result.items.unshift(
            folderItem(
                "camcaps_featured",
                "CamCaps Featured",
                {
                    provider: "camcaps",
                    section: "page",
                    url: CAMCAPS_VIDEOS_URL + "?type=featured"
                },
                "",
                "Featured-Videos oeffnen."
            )
        );
        result.items.unshift(
            folderItem(
                "camcaps_viewed",
                "CamCaps Most Viewed",
                {
                    provider: "camcaps",
                    section: "page",
                    url: CAMCAPS_VIDEOS_URL + "?o=mv"
                },
                "",
                "Meistgesehene Videos oeffnen."
            )
        );
        result.items.unshift(
            folderItem(
                "camcaps_rated",
                "CamCaps Top Rated",
                {
                    provider: "camcaps",
                    section: "page",
                    url: CAMCAPS_VIDEOS_URL + "?o=tr"
                },
                "",
                "Bestbewertete Videos oeffnen."
            )
        );
        result.items.unshift(
            folderItem(
                "camcaps_categories",
                "CamCaps Kategorien",
                {
                    provider: "camcaps",
                    section: "categories",
                    url: CAMCAPS_CATEGORIES_URL
                },
                "",
                "Kategorien der Quelle oeffnen."
            )
        );
        result.items.unshift(
            folderItem(
                "camcaps_reload",
                "CamCaps neu laden",
                {
                    provider: "camcaps",
                    section: "home",
                    url: CAMCAPS_VIDEOS_URL
                },
                "",
                "Neueste CamCaps-Eintraege erneut laden."
            )
        );
    }
    return result;
}

function getXMoviesItems(args) {
    var url = args.url || XMOVIES_HOME_URL;
    var section = args.section || "home";
    if (url.indexOf("provider:") === 0) {
        url = XMOVIES_HOME_URL;
    }

    if (section === "detail" || looksLikeXMoviesDetail(url)) {
        return parseXMoviesDetail(url, args);
    }
    if (section === "categories" || stripQueryAndHash(url).indexOf("/categories") >= 0) {
        return parseXMoviesDirectory(url, "category", "XMovies-Kategorie");
    }
    if (section === "tags" || stripQueryAndHash(url).indexOf("/tags") >= 0) {
        return parseXMoviesDirectory(url, "tag", "XMovies-Tag");
    }
    if (section === "pornstars" || stripQueryAndHash(url).indexOf("/pornstars") >= 0) {
        return parseXMoviesDirectory(url, "pornstar", "XMovies-Pornstar");
    }
    if (section === "studios" || stripQueryAndHash(url).indexOf("/studios") >= 0) {
        return parseXMoviesDirectory(url, "studio", "XMovies-Studio");
    }

    var result = parseXMoviesList(url, args || {});
    if (section === "home") {
        result.items.unshift(
            folderItem(
                "xmovies_studios",
                "XMovies Studios",
                {
                    provider: "xmovies",
                    section: "studios",
                    url: XMOVIES_STUDIOS_URL
                },
                "",
                "Studios der Quelle oeffnen."
            )
        );
        result.items.unshift(
            folderItem(
                "xmovies_pornstars",
                "XMovies Pornstars",
                {
                    provider: "xmovies",
                    section: "pornstars",
                    url: XMOVIES_PORNSTARS_URL
                },
                "",
                "Pornstars der Quelle oeffnen."
            )
        );
        result.items.unshift(
            folderItem(
                "xmovies_tags",
                "XMovies Tags",
                {
                    provider: "xmovies",
                    section: "tags",
                    url: XMOVIES_TAGS_URL
                },
                "",
                "Tags der Quelle oeffnen."
            )
        );
        result.items.unshift(
            folderItem(
                "xmovies_categories",
                "XMovies Kategorien",
                {
                    provider: "xmovies",
                    section: "categories",
                    url: XMOVIES_CATEGORIES_URL
                },
                "",
                "Alle Kategorien oeffnen."
            )
        );
        result.items.unshift(
            folderItem(
                "xmovies_reload",
                "XMoviesForYou neu laden",
                {
                    provider: "xmovies",
                    section: "home",
                    url: XMOVIES_HOME_URL
                },
                "",
                "Home-Feed erneut laden."
            )
        );
    }
    return result;
}

function getSxyPrnItems(args) {
    var url = args.url || SXYPRN_HOME_URL;
    var section = args.section || "home";
    if (url.indexOf("provider:") === 0) {
        url = SXYPRN_HOME_URL;
    }

    if (section === "keys" || stripQueryAndHash(url).indexOf("/searches/") >= 0) {
        return parseSxyPrnKeys(url);
    }
    if (section === "top") {
        return parseSxyPrnPostList(url || SXYPRN_TOP_URL, args || {});
    }
    if (section === "viewed") {
        return parseSxyPrnPostList(url || SXYPRN_VIEWED_URL, args || {});
    }
    if (section === "orgasmic") {
        return parseSxyPrnPostList(url || SXYPRN_ORGASMIC_URL, args || {});
    }
    if (section === "pornstars" || stripQueryAndHash(url).indexOf("/pornstars") >= 0) {
        return parseSxyPrnPornstars(url);
    }
    if (section === "detail" || stripQueryAndHash(url).indexOf("/post/") >= 0) {
        return parseSxyPrnDetail(url, args);
    }

    var result = parseSxyPrnPostList(url, args || {});
    if (section === "home") {
        result.items.unshift(
            folderItem(
                "sxyprn_keys",
                "SxyPrn Keys",
                {
                    provider: "sxyprn",
                    section: "keys",
                    url: SXYPRN_KEYS_URL
                },
                "",
                "Trend- und Kategoriebegriffe oeffnen."
            )
        );
        result.items.unshift(
            folderItem(
                "sxyprn_top",
                "SxyPrn Top",
                {
                    provider: "sxyprn",
                    section: "top",
                    url: SXYPRN_TOP_URL
                },
                "",
                "Top-Pop Feed oeffnen."
            )
        );
        result.items.unshift(
            folderItem(
                "sxyprn_viewed",
                "SxyPrn Viewed",
                {
                    provider: "sxyprn",
                    section: "viewed",
                    url: SXYPRN_VIEWED_URL
                },
                "",
                "Meistgesehene Videos oeffnen."
            )
        );
        result.items.unshift(
            folderItem(
                "sxyprn_orgasmic",
                "SxyPrn Orgasmic",
                {
                    provider: "sxyprn",
                    section: "orgasmic",
                    url: SXYPRN_ORGASMIC_URL
                },
                "",
                "Orgasmic/Porn Wall oeffnen."
            )
        );
        result.items.unshift(
            folderItem(
                "sxyprn_pornstars",
                "SxyPrn Pornstars",
                {
                    provider: "sxyprn",
                    section: "pornstars",
                    url: SXYPRN_PORNSTARS_URL
                },
                "",
                "Pornstars A-Z oeffnen."
            )
        );
        result.items.unshift(
            folderItem(
                "sxyprn_reload",
                "SxyPrn neu laden",
                {
                    provider: "sxyprn",
                    section: "home",
                    url: SXYPRN_HOME_URL
                },
                "",
                "Aktuellen Feed erneut laden."
            )
        );
    }
    return result;
}

function getPornHoarderItems(args) {
    var url = args.url || PORNHOARDER_STARS_URL;
    var section = args.section || "home";
    if (url.indexOf("provider:") === 0) {
        url = PORNHOARDER_STARS_URL;
    }

    if (section === "search" || stripQueryAndHash(url).indexOf("/search/") >= 0) {
        var searchQuery = args.query || extractQueryParam(url, "search");
        if (normalizeWhitespace(searchQuery)) {
            return parsePornHoarderSearch(
                searchQuery,
                parseInt(args.page || extractQueryParam(url, "page") || "1", 10) || 1
            );
        }
        return parsePornHoarderVideoList(url, args || {});
    }
    if (section === "detail" || stripQueryAndHash(url).indexOf("/pornvideo/") >= 0) {
        return parsePornHoarderDetail(url, args);
    }
    if (section === "categories" || stripQueryAndHash(url).indexOf("/categories/") >= 0) {
        return parsePornHoarderDirectory(url, "/category/", "PornHoarder-Kategorie");
    }
    if (section === "studios" || stripQueryAndHash(url).indexOf("/porn-studios/") >= 0) {
        return parsePornHoarderDirectory(url, "/porn-studio/", "PornHoarder-Studio");
    }
    if (stripQueryAndHash(url).indexOf("/porn-star/") >= 0) {
        return parsePornHoarderVideos(url, args);
    }
    if (stripQueryAndHash(url).indexOf("/category/") >= 0 || stripQueryAndHash(url).indexOf("/porn-studio/") >= 0 || stripQueryAndHash(url).indexOf("/trending-videos/") >= 0 || stripQueryAndHash(url).indexOf("/random-videos/") >= 0) {
        return parsePornHoarderVideoList(url, args || {});
    }

    var result = parsePornHoarderStars(url);
    if (section === "home") {
        result.items.unshift(
            folderItem(
                "pornhoarder_studios",
                "PornHoarder Studios",
                {
                    provider: "pornhoarder",
                    section: "studios",
                    url: PORNHOARDER_STUDIOS_URL
                },
                "",
                "Studio-Verzeichnis oeffnen."
            )
        );
        result.items.unshift(
            folderItem(
                "pornhoarder_categories",
                "PornHoarder Kategorien",
                {
                    provider: "pornhoarder",
                    section: "categories",
                    url: PORNHOARDER_CATEGORIES_URL
                },
                "",
                "Kategorie-Verzeichnis oeffnen."
            )
        );
        result.items.unshift(
            folderItem(
                "pornhoarder_random",
                "PornHoarder Random",
                {
                    provider: "pornhoarder",
                    section: "page",
                    url: PORNHOARDER_RANDOM_URL
                },
                "",
                "Zufaellige Videos oeffnen."
            )
        );
        result.items.unshift(
            folderItem(
                "pornhoarder_trending",
                "PornHoarder Trending",
                {
                    provider: "pornhoarder",
                    section: "page",
                    url: PORNHOARDER_TRENDING_URL
                },
                "",
                "Trending-Videos oeffnen."
            )
        );
        result.items.unshift(
            folderItem(
                "pornhoarder_popular",
                "PornHoarder Popular",
                {
                    provider: "pornhoarder",
                    section: "search",
                    url: PORNHOARDER_POPULAR_URL
                },
                "",
                "Beliebte Videos oeffnen."
            )
        );
        result.items.unshift(
            folderItem(
                "pornhoarder_latest",
                "PornHoarder Latest",
                {
                    provider: "pornhoarder",
                    section: "search",
                    url: PORNHOARDER_LATEST_URL
                },
                "",
                "Neueste Videos oeffnen."
            )
        );
        result.items.unshift(
            folderItem(
                "pornhoarder_reload",
                "PornHoarder neu laden",
                {
                    provider: "pornhoarder",
                    section: "home",
                    url: PORNHOARDER_STARS_URL
                },
                "",
                "Pornstar-Verzeichnis erneut laden."
            )
        );
    }
    return result;
}

function getHornySimpItems(args) {
    var url = args.url || HORNYSIMP_BASE;
    var section = args.section || "home";
    if (url.indexOf("provider:") === 0) {
        url = HORNYSIMP_BASE;
    }

    if (section === "models" || stripQueryAndHash(url).indexOf("/models") >= 0) {
        return parseHornySimpModels(url);
    }
    if (section === "detail" || looksLikeHornySimpDetail(url)) {
        return parseHornySimpDetail(url, args);
    }

    var result = parseHornySimpList(url, args || {});
    if (section === "home") {
        result.items.unshift(
            folderItem(
                "hornysimp_models",
                "HornySimp Models",
                {
                    provider: "hornysimp",
                    section: "models",
                    url: HORNYSIMP_MODELS_URL
                },
                "",
                "Alle Models oeffnen."
            )
        );
        result.items.unshift(
            folderItem(
                "hornysimp_jav",
                "HornySimp JAV",
                {
                    provider: "hornysimp",
                    section: "page",
                    url: HORNYSIMP_JAV_URL
                },
                "",
                "Japan/JAV-Bereich oeffnen."
            )
        );
        result.items.unshift(
            folderItem(
                "hornysimp_hd",
                "HornySimp HD Porns",
                {
                    provider: "hornysimp",
                    section: "page",
                    url: HORNYSIMP_HD_URL
                },
                "",
                "HD-Porn-Bereich oeffnen."
            )
        );
        result.items.unshift(
            folderItem(
                "hornysimp_leaked",
                "HornySimp Leaked Clips",
                {
                    provider: "hornysimp",
                    section: "page",
                    url: HORNYSIMP_LEAKED_URL
                },
                "",
                "Leaked-Clips-Bereich oeffnen."
            )
        );
        result.items.unshift(
            folderItem(
                "hornysimp_reload",
                "HornySimp neu laden",
                {
                    provider: "hornysimp",
                    section: "home",
                    url: HORNYSIMP_BASE
                },
                "",
                "Startseite erneut laden."
            )
        );
    }
    return result;
}

function getPornTrexItems(args) {
    var provider = args.provider || "porntrex";
    var section = args.section || "home";
    var url = args.url || (provider === "porntrex4k" ? PORNTREX_4K_URL : PORNTREX_LATEST_URL);
    if (url.indexOf("provider:") === 0) {
        url = provider === "porntrex4k" ? PORNTREX_4K_URL : PORNTREX_LATEST_URL;
    }

    if (section === "categories" || stripQueryAndHash(url).indexOf("/categories/") >= 0 && stripQueryAndHash(url) === stripQueryAndHash(PORNTREX_CATEGORIES_URL)) {
        return parsePornTrexCategories(url);
    }
    if (section === "models" || stripQueryAndHash(url).indexOf("/models/") >= 0 && isPornTrexModelsDirectoryUrl(url)) {
        return parsePornTrexModels(url, args);
    }
    if (section === "detail" || isPornTrexVideoUrl(url)) {
        return parsePornTrexDetail(url, args);
    }
    if (section === "model_videos" || isPornTrexModelProfileUrl(url)) {
        return parsePornTrexVideoList(url, args);
    }

    var result = parsePornTrexVideoList(url, args);
    if (section === "home") {
        result.items.unshift(
            folderItem(
                "porntrex_4k_search",
                "PornTrex 4K durchsuchen",
                {
                    action: "search_prompt",
                    provider: "porntrex4k"
                },
                "",
                "Nur innerhalb der 4K-Kategorie suchen."
            )
        );
        result.items.unshift(
            folderItem(
                "porntrex_4k",
                "PornTrex 4K Porn",
                {
                    provider: "porntrex4k",
                    section: "page",
                    url: PORNTREX_4K_URL
                },
                "",
                "4K-Kategorie direkt oeffnen."
            )
        );
        result.items.unshift(
            folderItem(
                "porntrex_models",
                "PornTrex Models",
                {
                    provider: "porntrex",
                    section: "models",
                    url: PORNTREX_MODELS_URL
                },
                "",
                "Model-Verzeichnis oeffnen."
            )
        );
        result.items.unshift(
            folderItem(
                "porntrex_categories",
                "PornTrex Kategorien",
                {
                    provider: "porntrex",
                    section: "categories",
                    url: PORNTREX_CATEGORIES_URL
                },
                "",
                "Alle PornTrex-Kategorien oeffnen."
            )
        );
        result.items.unshift(
            folderItem(
                "porntrex_reload",
                "PornTrex neu laden",
                {
                    provider: "porntrex",
                    section: "home",
                    url: PORNTREX_LATEST_URL
                },
                "",
                "Neueste PornTrex-Videos erneut laden."
            )
        );
    }
    return result;
}

function getHornyFapItems(args) {
    return getKernelSiteItems(
        args,
        "hornyfap",
        HORNYFAP_BASE,
        HORNYFAP_VIDEOS_URL,
        HORNYFAP_CATEGORIES_URL,
        HORNYFAP_MODELS_URL,
        "HornyFap"
    );
}

function getThotHDItems(args) {
    return getKernelSiteItems(
        args,
        "thothd",
        THOTHD_BASE,
        THOTHD_VIDEOS_URL,
        THOTHD_CATEGORIES_URL,
        THOTHD_MODELS_URL,
        "ThotHD"
    );
}

function getKernelSiteItems(args, provider, baseUrl, homeUrl, categoriesUrl, modelsUrl, label) {
    var url = args.url || homeUrl;
    var section = args.section || "home";
    if (url.indexOf("provider:") === 0) {
        url = homeUrl;
    }

    if (section === "models" || stripQueryAndHash(url).indexOf("/models/") >= 0 && !looksLikeKernelVideoUrl(url, baseUrl)) {
        return parseKernelModels(url || modelsUrl, baseUrl, provider, label);
    }
    if (section === "categories" || stripQueryAndHash(url).indexOf("/categories/") >= 0 && !looksLikeKernelVideoUrl(url, baseUrl)) {
        return parseKernelCategories(url || categoriesUrl, baseUrl, provider, label);
    }
    if (section === "detail" || looksLikeKernelVideoUrl(url, baseUrl)) {
        return parseKernelDetail(url, baseUrl, provider, label, args);
    }

    var result = parseKernelVideoList(url, baseUrl, provider, args || {});
    if (section === "home") {
        result.items.unshift(
            folderItem(
                safeId(provider + "_models"),
                label + " Models",
                {
                    provider: provider,
                    section: "models",
                    url: modelsUrl
                },
                "",
                "Model-Verzeichnis oeffnen."
            )
        );
        result.items.unshift(
            folderItem(
                safeId(provider + "_categories"),
                label + " Kategorien",
                {
                    provider: provider,
                    section: "categories",
                    url: categoriesUrl
                },
                "",
                "Kategorien der Quelle oeffnen."
            )
        );
        result.items.unshift(
            folderItem(
                safeId(provider + "_reload"),
                label + " neu laden",
                {
                    provider: provider,
                    section: "home",
                    url: homeUrl
                },
                "",
                "Start-/Videofeed erneut laden."
            )
        );
    }
    return result;
}

function getEroThotsItems(args) {
    var url = args.url || EROTHOTS_VIDEOS_URL;
    var section = args.section || "home";
    if (url.indexOf("provider:") === 0) {
        url = EROTHOTS_VIDEOS_URL;
    }
    if (section === "detail" || stripQueryAndHash(url).indexOf("/video/") >= 0) {
        return parseEroThotsDetail(url, args || {});
    }

    var result = parseEroThotsList(url, args || {});
    if (section === "home") {
        result.items.unshift(
            folderItem(
                "erothots_new",
                "EroThots Neue Videos",
                {
                    provider: "erothots",
                    section: "page",
                    url: EROTHOTS_NEW_URL
                },
                "",
                "Neueste EroThots-Eintraege oeffnen."
            )
        );
        result.items.unshift(
            folderItem(
                "erothots_reload",
                "EroThots neu laden",
                {
                    provider: "erothots",
                    section: "home",
                    url: EROTHOTS_VIDEOS_URL
                },
                "",
                "Startseite erneut laden."
            )
        );
    }
    return result;
}

function getPimpBunnyItems(args) {
    var url = args.url || PIMPBUNNY_VIDEOS_URL;
    var section = args.section || "home";
    if (url.indexOf("provider:") === 0) {
        url = PIMPBUNNY_VIDEOS_URL;
    }
    if (section === "albums") {
        return parsePimpBunnyDirectory(url || PIMPBUNNY_ALBUMS_URL, "albums", "PimpBunny-Album");
    }
    if (section === "models") {
        return parsePimpBunnyModels(url || PIMPBUNNY_MODELS_URL);
    }
    if (section === "categories") {
        return parsePimpBunnyCategories(url || PIMPBUNNY_CATEGORIES_URL);
    }
    if (section === "tags") {
        return parsePimpBunnyDirectory(url || PIMPBUNNY_TAGS_URL, "tags", "PimpBunny-Tag");
    }
    if (section === "detail" || looksLikePimpBunnyVideoUrl(url)) {
        return parsePimpBunnyDetail(url, args || {});
    }

    var result = parsePimpBunnyList(url, args || {});
    if (section === "home") {
        result.items.unshift(
            folderItem(
                "pimpbunny_tags",
                "PimpBunny Tags",
                {
                    provider: "pimpbunny",
                    section: "tags",
                    url: PIMPBUNNY_TAGS_URL
                },
                "",
                "Tag-Verzeichnis oeffnen."
            )
        );
        result.items.unshift(
            folderItem(
                "pimpbunny_albums",
                "PimpBunny Albums",
                {
                    provider: "pimpbunny",
                    section: "albums",
                    url: PIMPBUNNY_ALBUMS_URL
                },
                "",
                "Album-Verzeichnis oeffnen."
            )
        );
        result.items.unshift(
            folderItem(
                "pimpbunny_models",
                "PimpBunny Models",
                {
                    provider: "pimpbunny",
                    section: "models",
                    url: PIMPBUNNY_MODELS_URL
                },
                "",
                "OnlyFans-Creator-Verzeichnis oeffnen."
            )
        );
        result.items.unshift(
            folderItem(
                "pimpbunny_categories",
                "PimpBunny Kategorien",
                {
                    provider: "pimpbunny",
                    section: "categories",
                    url: PIMPBUNNY_CATEGORIES_URL
                },
                "",
                "Kategorien/Filter der Quelle oeffnen."
            )
        );
        result.items.unshift(
            folderItem(
                "pimpbunny_reload",
                "PimpBunny neu laden",
                {
                    provider: "pimpbunny",
                    section: "home",
                    url: PIMPBUNNY_VIDEOS_URL
                },
                "",
                "Videofeed erneut laden."
            )
        );
    }
    return result;
}

function parsePornTrexCategories(url) {
    var html = fetchHtml(url || PORNTREX_CATEGORIES_URL, PORNTREX_BASE);
    var items = [];
    var seen = {};
    var regex = /<a class="item" href="(https?:\/\/www\.porntrex\.(?:tv|com)\/categories\/[^"]+\/)" title="([^"]+)">[\s\S]*?<p class="text">([^<]+)<\/p>[\s\S]*?<span>\(([^<]+)\)<\/span>/gi;
    var match;

    while ((match = regex.exec(html)) !== null) {
        var pageUrl = normalizePorntrexUrl(match[1]);
        if (!pageUrl || seen[pageUrl]) {
            continue;
        }
        seen[pageUrl] = true;
        var title = decodeHtml(match[3] || match[2]);
        var provider = stripQueryAndHash(pageUrl) === stripQueryAndHash(PORNTREX_4K_URL) ? "porntrex4k" : "porntrex";
        items.push(
            folderItem(
                safeId("porntrex_category_" + pageUrl),
                title,
                {
                    provider: provider,
                    section: "page",
                    url: pageUrl
                },
                "",
                "PornTrex-Kategorie (" + normalizeWhitespace(match[4]) + ")"
            )
        );
    }

    return { categories: [], items: items };
}

function parsePornTrexModels(url, args) {
    var html = fetchPorntrexPagedHtml(url || PORNTREX_MODELS_URL, args || {}, PORNTREX_BASE);
    var items = [];
    var seen = {};
    var regex = /<a class="item" href="(https?:\/\/www\.porntrex\.(?:tv|com)\/models\/[^"]+\/)" title="([^"]+)">[\s\S]*?<img class="thumb" src="([^"]+)"[\s\S]*?<div class="videos">([^<]+)<\/div>/gi;
    var match;

    while ((match = regex.exec(html)) !== null) {
        var performerUrl = normalizePorntrexUrl(match[1]);
        if (!performerUrl || seen[performerUrl]) {
            continue;
        }
        seen[performerUrl] = true;
        items.push(
            performerFolderItem(
                "porntrex",
                decodeHtml(match[2]),
                performerUrl,
                ensureAbsoluteMediaUrl(cleanupUrl(match[3])),
                performerUrl,
                normalizeWhitespace(match[4] || "PornTrex-Model")
            )
        );
    }

    pushPorntrexNextFolder(items, html, url || PORNTREX_MODELS_URL, args || {}, "porntrex", "models", "Weitere Models laden.");
    return { categories: [], items: items };
}

function parsePornTrexVideoList(url, args) {
    var provider = args && args.provider === "porntrex4k" ? "porntrex4k" : "porntrex";
    var html = fetchPorntrexPagedHtml(url, args || {}, PORNTREX_BASE);
    var items = [];
    var seen = {};
    var regex = /<div class="video-preview-screen video-item thumb-item[\s\S]*?<\/ul><\/div>/gi;
    var match;

    while ((match = regex.exec(html)) !== null) {
        var block = match[0];
        var pageUrl = normalizePorntrexUrl(extractFirstGroup(block, /<a href="(https?:\/\/www\.porntrex\.(?:tv|com)\/video\/[^"]+)"/i));
        if (!pageUrl || seen[pageUrl]) {
            continue;
        }
        seen[pageUrl] = true;
        var thumb = ensureAbsoluteMediaUrl(cleanupUrl(
            extractFirstGroup(block, /<img class="cover[^"]*"data-src="([^"]+)"/i) ||
            extractFirstGroup(block, /<img class="cover[^"]*"src="([^"]+)"/i)
        ));
        var title = decodeHtml(
            extractFirstGroup(block, /<p class="inf"><a[^>]+title="([^"]+)"/i) ||
            extractFirstGroup(block, /alt="([^"]+)"/i)
        );
        var duration = normalizeWhitespace(extractFirstGroup(block, /<div class="durations">[\s\S]*?([0-9]+:[0-9]{2})/i));
        var quality = normalizeWhitespace(extractFirstGroup(block, /<span class="quality">([^<]+)<\/span>/i));
        var performerName = normalizeWhitespace((args && args.performerName) || "");
        var performerUrl = normalizePorntrexUrl((args && args.performerUrl) || "");
        var performerThumb = ensureAbsoluteMediaUrl(cleanupUrl((args && args.performerThumbnailUrl) || thumb));

        items.push(
            resolvablePlayableItem(
                provider,
                pageUrl,
                title || "PornTrex Video",
                thumb,
                appendTextDescription(duration, quality),
                {
                    performerName: performerName,
                    performerUrl: performerUrl,
                    performerThumbnailUrl: performerThumb,
                    searchUrl: performerUrl || buildProviderSearchUrl(provider, performerName),
                    quality: quality
                }
            )
        );
    }

    pushPorntrexNextFolder(items, html, url, args || {}, provider, args && args.section ? args.section : "page", "Weitere PornTrex-Videos laden.");
    return { categories: [], items: items };
}

function parsePornTrexDetail(url, args) {
    var context = resolvePornTrexContext(url, args || {});
    return buildPlayableDetailItems(
        (args && args.provider) || "porntrex",
        (args && args.title) || context.performerName || "PornTrex",
        url,
        (args && args.thumbnailUrl) || context.performerThumbnailUrl,
        context
    );
}

function parsePornTrexScopedSearch(query, scopeUrl, provider) {
    var normalizedQuery = normalizeWhitespace(query || "");
    if (!normalizedQuery) {
        return { categories: [], items: [] };
    }

    var items = [];
    var seen = {};
    var pageArgs = {
        provider: provider,
        section: "page",
        url: scopeUrl
    };
    var pageNumber;

    for (pageNumber = 1; pageNumber <= 5; pageNumber += 1) {
        var html = fetchPorntrexPagedHtml(scopeUrl, pageArgs, PORNTREX_BASE);
        var pageResult = parsePornTrexVideoList(scopeUrl, pageArgs).items || [];
        var index;
        for (index = 0; index < pageResult.length; index += 1) {
            var item = pageResult[index];
            if (item.title === "Naechste Seite") {
                continue;
            }
            if (searchItemScore(item, normalizedQuery) <= 0) {
                continue;
            }
            var itemKey = item.id || item.streamUrl || item.title;
            if (seen[itemKey]) {
                continue;
            }
            seen[itemKey] = true;
            items.push(item);
            if (items.length >= 36) {
                return { categories: [], items: items };
            }
        }

        var state = extractPorntrexAsyncState(html);
        if (!state.hasNextPage) {
            break;
        }
        pageArgs = {
            provider: provider,
            section: "page",
            url: scopeUrl,
            page: String((parseInt(pageArgs.page || "1", 10) || 1) + 1),
            asyncBlockId: state.blockId,
            asyncSortBy: state.sortBy,
            asyncPageParam: state.pageParam
        };
    }

    return { categories: [], items: items };
}

function parseXVideosList(url) {
    var html = fetchHtml(url, XVIDEOS_BASE);
    var items = [];
    var regex = /<div id="video_[\s\S]*?<a href="([^"]+)"[\s\S]*?data-src="([^"]+)"[\s\S]*?title="([^"]+)"[\s\S]*?<span class="duration">([^<]+)<\/span>/gi;
    var match;

    while ((match = regex.exec(html)) !== null) {
        var pageUrl = normalizeUrl(XVIDEOS_BASE, match[1]);
        var thumb = cleanupUrl(match[2]);
        var title = decodeHtml(match[3]);
        var duration = normalizeWhitespace(match[4]);
        items.push(
            playableItem(
                safeId("xvideos_" + pageUrl),
                title,
                {
                    provider: "xvideos",
                    pageUrl: pageUrl
                },
                thumb,
                duration
            )
        );
        if (items.length >= 36) {
            break;
        }
    }

    pushNextFolder(items, "xvideos", extractNextPageUrl(html, XVIDEOS_BASE), "Weitere xVideos laden.");
    return { categories: [], items: items };
}

function parseXNXXList(url) {
    var html = fetchHtml(url, XNXX_BASE);
    var items = [];
    var regex = /<div\s+id="video_[\s\S]*?<a href="([^"]+)"[\s\S]*?data-src="([^"]+)"[\s\S]*?title[^>]*>([^<]+)[\s\S]*?(\d+(?:min|sec))/gi;
    var match;

    while ((match = regex.exec(html)) !== null) {
        var pageUrl = normalizeUrl(XNXX_BASE, match[1]);
        var thumb = cleanupUrl(match[2]);
        var title = decodeHtml(match[3]);
        var duration = normalizeWhitespace(match[4]);
        items.push(
            playableItem(
                safeId("xnxx_" + pageUrl),
                title,
                {
                    provider: "xnxx",
                    pageUrl: pageUrl
                },
                thumb,
                duration
            )
        );
        if (items.length >= 36) {
            break;
        }
    }

    pushNextFolder(items, "xnxx", extractNextPageUrl(html, XNXX_BASE), "Weitere XNXX-Eintraege laden.");
    return { categories: [], items: items };
}

function parseXVideosCategories() {
    var html = fetchHtml(XVIDEOS_BASE, XVIDEOS_BASE);
    var items = [];
    var seen = {};
    var regex = /<a href="(\/c\/[^"]+)"[^>]*>([^<]+)<\/a>/gi;
    var match;

    while ((match = regex.exec(html)) !== null) {
        var pageUrl = normalizeUrl(XVIDEOS_BASE, match[1]);
        var title = decodeHtml(match[2]);
        if (!pageUrl || !title || seen[pageUrl] || /^(gay|shemale|all tags)$/i.test(title)) {
            continue;
        }
        seen[pageUrl] = true;
        items.push(
            folderItem(
                safeId("xvideos_cat_" + pageUrl),
                title,
                {
                    provider: "xvideos",
                    section: "page",
                    url: pageUrl
                },
                "",
                "xVideos-Kategorie"
            )
        );
    }

    return { categories: [], items: items };
}

function parseXNXXCategories() {
    var html = fetchHtml(XNXX_CATEGORIES_URL, XNXX_BASE);
    var items = [];
    var seen = {};
    var regex = /"label":"([^"]+)","url":"([^"]+)"[\s\S]*?"type":"cat"/gi;
    var match;

    while ((match = regex.exec(html)) !== null) {
        var pageUrl = normalizeUrl(XNXX_BASE, decodeEscapedUrl(match[2]));
        var title = decodeHtml(match[1]);
        if (!pageUrl || !title || seen[pageUrl] || /^sex stories$/i.test(title)) {
            continue;
        }
        seen[pageUrl] = true;
        items.push(
            folderItem(
                safeId("xnxx_cat_" + pageUrl),
                title,
                {
                    provider: "xnxx",
                    section: "page",
                    url: pageUrl
                },
                "",
                "XNXX-Kategorie"
            )
        );
        if (items.length >= 80) {
            break;
        }
    }

    return { categories: [], items: items };
}

function parseBTBFCategories(url) {
    var html = fetchHtml(url || BTBF_CATEGORIES_URL, BTBF_BASE);
    var items = [];
    var seen = {};
    var regex = /<li class="card category">[\s\S]*?<a href="([^"]+\/kategorien\/[^"]+)" class="card-link">[\s\S]*?<img[^>]+src="([^"]+)"[\s\S]*?<h3 class="card-title">([\s\S]*?)<\/h3>/gi;
    var match;

    while ((match = regex.exec(html)) !== null) {
        var categoryUrl = normalizeUrl(BTBF_BASE, match[1]);
        if (seen[categoryUrl]) {
            continue;
        }
        seen[categoryUrl] = true;

        items.push(
            folderItem(
                safeId("btbf_category_" + categoryUrl),
                decodeHtml(match[3]),
                {
                    provider: "btbf",
                    section: "category",
                    url: categoryUrl
                },
                cleanupUrl(match[2]),
                "BornToBeFuck-Kategorie"
            )
        );
    }

    pushNextFolder(items, "btbf", extractNextPageUrl(html, BTBF_BASE), "Weitere Kategorien laden.");
    return { categories: [], items: items };
}

function parseBTBFCountries() {
    var countries = {};
    var items = [];
    extractBTBFCountryEntries(fetchHtml(BTBF_MODELS_URL, BTBF_BASE)).forEach(function (entry) {
        storeBTBFCountry(
            countries,
            entry.url,
            entry.name,
            entry.thumbnailUrl,
            "models"
        );
        storeBTBFCountry(
            countries,
            entry.url,
            entry.name,
            entry.thumbnailUrl,
            "videos"
        );
    });

    Object.keys(countries).sort(function (left, right) {
        return countries[left].name.localeCompare(countries[right].name);
    }).forEach(function (key) {
        var country = countries[key];
        items.push(
            folderItem(
                safeId("btbf_country_" + country.url),
                country.name,
                {
                    provider: "btbf",
                    section: "country",
                    url: country.url,
                    countryName: country.name,
                    thumbnailUrl: country.thumbnailUrl,
                    modelsUrl: country.modelsUrl || country.url,
                    videosUrl: country.videosUrl || country.url
                },
                country.thumbnailUrl,
                "Top Models, neue Videos und Sortierungen fuer dieses Land."
            )
        );
    });

    return { categories: [], items: items };
}

function parseBTBFModels(url) {
    var html = fetchHtml(url || BTBF_MODELS_URL, BTBF_BASE);
    var items = [];
    var seen = {};
    extractBTBFModelBlocks(html).forEach(function (block) {
        var performerUrl = extractBTBFPerformerUrl(block);
        var performerName = extractBTBFPerformerName(block, performerUrl, "");
        if (!performerUrl || seen[performerUrl]) {
            return;
        }
        seen[performerUrl] = true;
        items.push(
            performerFolderItem(
                "btbf",
                performerName,
                performerUrl,
                extractBTBFPerformerThumbnail(block),
                performerUrl || buildBTBFSearchUrl(performerName),
                formatBTBFPerformerRankDescription(
                    extractFirstGroup(block, /<div class="avatar-rank">\s*([^<]+)\s*<\/div>/i),
                    ""
                )
            )
        );
    });

    pushNextFolder(items, "btbf", extractNextPageUrl(html, BTBF_BASE), "Weitere Models laden.");
    return { categories: [], items: items };
}

function parseBTBFSearchResults(query) {
    var searchUrls = [
        buildBTBFSearchUrl(query),
        BTBF_BASE + "suche?q=" + encodeURIComponent(String(query || "")),
        BTBF_BASE + "videos?search=" + encodeURIComponent(String(query || ""))
    ];
    var merged = { categories: [], items: [] };
    var seen = {};
    var index;

    for (index = 0; index < searchUrls.length; index += 1) {
        var searchUrl = searchUrls[index];
        if (!searchUrl) {
            continue;
        }
        var videos = parseBTBFVideoList(searchUrl).items || [];
        var models = parseBTBFModels(searchUrl).items || [];
        mergeUniqueAddonItems(merged.items, videos, seen);
        mergeUniqueAddonItems(merged.items, models, seen);
        if (merged.items.length > 0) {
            break;
        }
    }

    return merged;
}

function buildBTBFCountryMenu(countryUrl, countryName, thumbnailUrl, modelsUrl, videosUrl) {
    var cleanUrl = stripQueryAndHash(countryUrl || "");
    var cleanModelsUrl = stripQueryAndHash(modelsUrl || cleanUrl);
    var cleanVideosUrl = stripQueryAndHash(videosUrl || cleanUrl);
    var label = countryName || inferBTBFCountryName(cleanUrl);
    var thumb = thumbnailUrl || "";
    return {
        categories: [],
        items: [
            folderItem(
                safeId("btbf_country_latest_" + cleanUrl),
                "Neue Videos",
                {
                    provider: "btbf",
                    section: "country_videos",
                    url: setQueryParam(cleanVideosUrl, "sort", "latest"),
                    countryName: label,
                    thumbnailUrl: thumb,
                    modelsUrl: cleanModelsUrl,
                    videosUrl: cleanVideosUrl
                },
                thumb,
                "Neueste Videos aus " + label + "."
            ),
            folderItem(
                safeId("btbf_country_top_models_" + cleanUrl),
                "Top Models (Rank)",
                {
                    provider: "btbf",
                    section: "country_models",
                    url: setQueryParam(cleanModelsUrl, "sort", "topModels"),
                    countryName: label,
                    thumbnailUrl: thumb,
                    modelsUrl: cleanModelsUrl,
                    videosUrl: cleanVideosUrl
                },
                thumb,
                "Top Models aus " + label + " mit Landes-Rank."
            ),
            folderItem(
                safeId("btbf_country_most_watched_" + cleanUrl),
                "Meistgesehen",
                {
                    provider: "btbf",
                    section: "country_videos",
                    url: setQueryParam(cleanVideosUrl, "sort", "mostWatched"),
                    countryName: label,
                    thumbnailUrl: thumb,
                    modelsUrl: cleanModelsUrl,
                    videosUrl: cleanVideosUrl
                },
                thumb,
                "Meistgesehene Videos aus " + label + "."
            ),
            folderItem(
                safeId("btbf_country_most_liked_" + cleanUrl),
                "Beliebteste",
                {
                    provider: "btbf",
                    section: "country_videos",
                    url: setQueryParam(cleanVideosUrl, "sort", "mostLiked"),
                    countryName: label,
                    thumbnailUrl: thumb,
                    modelsUrl: cleanModelsUrl,
                    videosUrl: cleanVideosUrl
                },
                thumb,
                "Beliebteste Videos aus " + label + "."
            ),
            folderItem(
                safeId("btbf_country_oldest_" + cleanUrl),
                "Aelteste",
                {
                    provider: "btbf",
                    section: "country_videos",
                    url: setQueryParam(cleanVideosUrl, "sort", "oldest"),
                    countryName: label,
                    thumbnailUrl: thumb,
                    modelsUrl: cleanModelsUrl,
                    videosUrl: cleanVideosUrl
                },
                thumb,
                "Aeltere Videos aus " + label + "."
            )
        ]
    };
}

function parseBTBFCountryTopModels(url, countryName) {
    var html = fetchHtml(setQueryParam(url, "sort", "topModels"), BTBF_BASE);
    var items = [];
    var seen = {};
    extractBTBFVideoBlocks(html).forEach(function (block) {
        var performerUrl = extractBTBFPerformerUrl(block);
        var performerName = extractBTBFPerformerName(block, performerUrl, "");
        if (!performerUrl || seen[performerUrl]) {
            return;
        }
        seen[performerUrl] = true;
        items.push(
            performerFolderItem(
                "btbf",
                performerName,
                performerUrl,
                extractBTBFPerformerThumbnail(block),
                performerUrl || buildBTBFSearchUrl(performerName),
                formatBTBFPerformerRankDescription(
                    extractFirstGroup(block, /<div class="avatar-rank">\s*([^<]+)\s*<\/div>/i),
                    countryName
                )
            )
        );
    });

    var nextUrl = extractNextPageUrl(html, BTBF_BASE);
    if (nextUrl) {
        items.push(
            folderItem(
                safeId("btbf_country_models_next_" + nextUrl),
                "Naechste Seite",
                {
                    provider: "btbf",
                    section: "country_models",
                    url: nextUrl,
                    countryName: countryName || inferBTBFCountryName(url)
                },
                "",
                "Weitere Top Models laden."
            )
        );
    }

    return { categories: [], items: items };
}

function parseBTBFVideoList(url) {
    var html = fetchHtml(url, BTBF_BASE);
    var items = [];
    var seen = {};
    extractBTBFVideoBlocks(html).forEach(function (block) {
        var pageUrl = normalizeUrl(BTBF_BASE, extractFirstGroup(block, /<a href="([^"]+\/videos\/[^"]+)" class="cardVideo-top-link"/i));
        if (!pageUrl || seen[pageUrl]) {
            return;
        }
        seen[pageUrl] = true;
        var thumb = cleanupUrl(
            extractFirstGroup(block, /<img[^>]+class="thumbnail"[^>]+src="([^"]+)"/i) ||
            extractFirstGroup(block, /<img[^>]+src="([^"]+)"[^>]+class="thumbnail"/i)
        );
        var previewUrl = cleanupUrl(extractFirstGroup(block, /data-preview-url="([^"]+)"/i));
        var duration = extractFirstGroup(block, /data-duration="([^"]*)"/i);
        var title = decodeHtml(
            extractFirstGroup(block, /<h3 class="video-title">([\s\S]*?)<\/h3>/i) ||
            extractFirstGroup(block, /<img[^>]+class="thumbnail"[^>]+title="([^"]+) Borntobefuck"/i)
        );
        var performerUrl = extractBTBFPerformerUrl(block);
        var performerName = extractBTBFPerformerName(block, performerUrl, "");
        var performerThumb = extractBTBFPerformerThumbnail(block, thumb);
        var rank = normalizeWhitespace(extractFirstGroup(block, /<div class="avatar-rank">\s*([^<]+)\s*<\/div>/i));

        items.push(
            playableItemWithBackdrop(
                safeId("btbf_" + pageUrl),
                title,
                {
                    provider: "btbf",
                    pageUrl: pageUrl,
                    performerName: performerName,
                    performerUrl: performerUrl,
                    performerThumbnailUrl: performerThumb,
                    searchUrl: performerUrl || buildBTBFSearchUrl(performerName)
                },
                thumb,
                appendTextDescription(formatDurationSeconds(duration), rank ? "Rank " + rank : ""),
                previewUrl || thumb
            )
        );
    });

    if (items.length >= BTBF_PAGE_SIZE) {
        items.push(
            folderItem(
                safeId("btbf_next_" + url),
                "Naechste Seite",
                {
                    provider: "btbf",
                    section: inferBTBFSection(url),
                    url: setQueryParam(url, "page", String(getPageNumber(url) + 1))
                },
                "",
                "Weitere BornToBeFuck-Eintraege laden."
            )
        );
    }

    return { categories: [], items: items };
}

function parseCamCapsList(url) {
    var html = fetchHtml(url, CAMCAPS_BASE);
    var items = [];
    var seen = {};
    var regex = /href="(\/video\/[^"]+)"/gi;
    var match;

    while ((match = regex.exec(html)) !== null) {
        var pageUrl = normalizeUrl(CAMCAPS_BASE, match[1]);
        if (!pageUrl || seen[pageUrl]) {
            continue;
        }
        seen[pageUrl] = true;
        var snippet = extractSnippet(html, match.index, 1800);
        var thumb = cleanupUrl(extractFirstGroup(snippet, /<img[^>]+src="([^"]+)"[^>]+title="/i));
        var imageTitle = decodeHtml(extractFirstGroup(snippet, /<img[^>]+title="([^"]+)"/i));
        var title = decodeHtml(extractFirstGroup(snippet, /<span class="content-title">([\s\S]*?)<\/span>/i) || imageTitle);
        var duration = normalizeWhitespace(extractFirstGroup(snippet, /<div class="duration">\s*([^<]*)<\/div>/i));
        var performerName = inferCamCapsPerformer(title, snippet);

        items.push(
            externalVideoItem(
                "camcaps",
                pageUrl,
                title,
                thumb,
                duration,
                {
                    performerName: performerName,
                    performerThumbnailUrl: thumb,
                    searchUrl: buildCamCapsSearchUrl(performerName)
                }
            )
        );
    }

    if (items.length === 0) {
        regex = /href=['"](\/video\/[^'"]+)['"]/gi;
        while ((match = regex.exec(html)) !== null) {
            pageUrl = normalizeUrl(CAMCAPS_BASE, match[1]);
            if (!pageUrl || seen[pageUrl]) {
                continue;
            }
            seen[pageUrl] = true;
            snippet = extractSnippet(html, match.index, 2200);
            thumb = cleanupUrl(
                extractFirstGroup(snippet, /<img[^>]+(?:data-src|src)=["']([^"']+)["']/i)
            );
            title = decodeHtml(
                extractFirstGroup(snippet, /<span[^>]+class=["'][^"']*content-title[^"']*["'][^>]*>([\s\S]*?)<\/span>/i) ||
                extractFirstGroup(snippet, /title=["']([^"']+)["']/i)
            );
            performerName = inferCamCapsPerformer(title, snippet);
            items.push(
                externalVideoItem(
                    "camcaps",
                    pageUrl,
                    title || "CamCaps Video",
                    thumb,
                    "",
                    {
                        performerName: performerName,
                        performerThumbnailUrl: thumb,
                        searchUrl: buildCamCapsSearchUrl(performerName)
                    }
                )
            );
        }
    }

    pushNextFolder(items, "camcaps", extractNextPageUrl(html, CAMCAPS_BASE), "Weitere CamCaps-Eintraege laden.");
    return { categories: [], items: items };
}

function parseCamCapsCategories(url) {
    var html = fetchHtml(url || CAMCAPS_CATEGORIES_URL, CAMCAPS_BASE);
    var items = [];
    var seen = {};
    var regex = /<a href="(\/videos\/[^"]+)"[\s\S]*?<img[^>]+src="([^"]+)"[\s\S]*?<div class="float-left title-truncate">\s*([^<]+)\s*<\/div>/gi;
    var match;

    while ((match = regex.exec(html)) !== null) {
        var pageUrl = normalizeUrl(CAMCAPS_BASE, match[1]);
        if (!pageUrl || seen[pageUrl]) {
            continue;
        }
        seen[pageUrl] = true;
        items.push(
            folderItem(
                safeId("camcaps_category_" + pageUrl),
                decodeHtml(match[3]),
                {
                    provider: "camcaps",
                    section: "page",
                    url: pageUrl
                },
                normalizeUrl(CAMCAPS_BASE, match[2]),
                "CamCaps-Kategorie"
            )
        );
    }

    pushNextFolder(items, "camcaps", extractNextPageUrl(html, CAMCAPS_BASE), "Weitere Kategorien laden.");
    return { categories: [], items: items };
}

function parseCamCapsDetail(url, args) {
    var context = resolveCamCapsContext(url);
    return buildPlayableDetailItems("camcaps", args.title || context.performerName || "CamCaps", url, args.thumbnailUrl || context.performerThumbnailUrl, context);
}

function parseXMoviesList(url, args) {
    var html = fetchHtml(url, XMOVIES_BASE);
    var items = [];
    var regex = /<article[\s\S]*?<\/article>/gi;
    var match;

    while ((match = regex.exec(html)) !== null) {
        var block = match[0];
        var pageUrl = normalizeUrl(
            XMOVIES_BASE,
            extractFirstGroup(block, /<a href="(\/(?!pornstar\/)[^"]+)"[^>]*>/i)
        );
        if (!pageUrl) {
            continue;
        }
        var thumb = cleanupUrl(
            extractFirstGroup(block, /<img[^>]+src="([^"]+)"/i) ||
            extractFirstGroup(block, /<img[^>]+data-src="([^"]+)"/i)
        );
        var title = decodeHtml(
            extractFirstGroup(block, /<h3[^>]*>([\s\S]*?)<\/h3>/i) ||
            extractFirstGroup(block, /<img[^>]+alt="([^"]+)"/i)
        );
        var performerUrl = normalizeUrl(XMOVIES_BASE, extractFirstGroup(block, /<a href="(\/pornstar\/[^"]+)"/i));
        var performerName = decodeHtml(extractFirstGroup(block, /<a href="\/pornstar\/[^"]+"[^>]*>\s*([^<]+)\s*<\/a>/i));
        if (!performerName && args && args.performerName) {
            performerName = String(args.performerName);
        }
        items.push(
            externalVideoItem(
                "xmovies",
                pageUrl,
                title,
                thumb,
                "",
                {
                    performerName: performerName,
                    performerUrl: performerUrl,
                    performerThumbnailUrl: thumb,
                    searchUrl: performerUrl || buildXMoviesSearchUrl(performerName)
                }
            )
        );
    }

    if (items.length === 0) {
        regex = /<a href="(\/(?!pornstar\/)[^"#?]+)"[\s\S]*?<img[^>]+(?:data-src|src)="([^"]+)"/gi;
        while ((match = regex.exec(html)) !== null) {
            pageUrl = normalizeUrl(XMOVIES_BASE, match[1]);
            if (!pageUrl) {
                continue;
            }
            block = extractSnippet(html, match.index, 1800);
            title = decodeHtml(
                extractFirstGroup(block, /<h3[^>]*>([\s\S]*?)<\/h3>/i) ||
                extractFirstGroup(block, /alt="([^"]+)"/i)
            );
            performerUrl = normalizeUrl(XMOVIES_BASE, extractFirstGroup(block, /<a href="(\/pornstar\/[^"]+)"/i));
            performerName = decodeHtml(extractFirstGroup(block, /<a href="\/pornstar\/[^"]+"[^>]*>\s*([^<]+)\s*<\/a>/i));
            items.push(
                externalVideoItem(
                    "xmovies",
                    pageUrl,
                    title || "XMovies Video",
                    cleanupUrl(match[2]),
                    "",
                    {
                        performerName: performerName || (args && args.performerName) || "",
                        performerUrl: performerUrl,
                        searchUrl: performerUrl || buildXMoviesSearchUrl(performerName || (args && args.performerName) || "")
                    }
                )
            );
        }
    }

    pushNextFolder(items, "xmovies", extractNextPageUrl(html, XMOVIES_BASE), "Weitere XMoviesForYou-Eintraege laden.");
    return { categories: [], items: items };
}

function parseXMoviesDirectory(url, pathSegment, description) {
    var html = fetchHtml(url, XMOVIES_BASE);
    var items = [];
    var seen = {};
    var escaped = String(pathSegment || "").replace(/[.*+?^${}()|[\]\\]/g, "\\$&");
    var regex = new RegExp("<a href=\"(\\/(" + escaped + ")\\/[^\"#?]+)\"[\\s\\S]*?(?:>([^<]+)<|title=\"([^\"]+)\")", "gi");
    var match;

    while ((match = regex.exec(html)) !== null) {
        var pageUrl = normalizeUrl(XMOVIES_BASE, match[1]);
        if (!pageUrl || seen[pageUrl]) {
            continue;
        }
        seen[pageUrl] = true;
        var snippet = extractSnippet(html, match.index, 900);
        var thumb = cleanupUrl(extractFirstGroup(snippet, /<img[^>]+src="([^"]+)"/i));
        var title = decodeHtml(match[3] || match[4]);
        if (!title || /^(categories|tags|pornstars|studios)$/i.test(title)) {
            continue;
        }
        items.push(
            folderItem(
                safeId("xmovies_dir_" + pageUrl),
                title,
                {
                    provider: "xmovies",
                    section: "page",
                    url: pageUrl,
                    performerName: pathSegment === "pornstar" ? title : "",
                    performerUrl: pathSegment === "pornstar" ? pageUrl : "",
                    searchUrl: pathSegment === "pornstar" ? pageUrl : ""
                },
                thumb,
                description || "Verzeichnis"
            )
        );
    }

    pushNextFolder(items, "xmovies", extractNextPageUrl(html, XMOVIES_BASE), "Weitere Eintraege laden.");
    return { categories: [], items: items };
}

function parseXMoviesDetail(url, args) {
    var context = resolveXMoviesContext(url);
    if (!context.performerName && args && args.performerName) {
        context.performerName = args.performerName;
        context.performerUrl = args.performerUrl || "";
        context.searchUrl = args.searchUrl || buildXMoviesSearchUrl(args.performerName);
        context.performerThumbnailUrl = args.performerThumbnailUrl || args.thumbnailUrl || "";
    }
    var html = fetchHtml(url, XMOVIES_BASE);
    return buildHosterSelectionDetailItems(
        "xmovies",
        args.title || context.performerName || "XMoviesForYou",
        url,
        args.thumbnailUrl || context.performerThumbnailUrl,
        context,
        collectKnownHosterCandidates(html, url, XMOVIES_BASE),
        extractXMoviesDownloadStream(html, url),
        "Automatisch bester Hoster"
    );
}

function parseSxyPrnPornstars(url) {
    var html = fetchHtml(url || SXYPRN_PORNSTARS_URL, SXYPRN_BASE);
    var items = [];
    var seen = {};
    if (stripQueryAndHash(url || SXYPRN_PORNSTARS_URL).replace(/\/+$/g, "") === stripQueryAndHash(SXYPRN_PORNSTARS_URL).replace(/\/+$/g, "")) {
        mergeUniqueAddonItems(items, parseSxyPrnPornstarLetters(html).items, seen);
    }
    var regex = /<a href='(\/[^']+\.html\?ps[^']*)'[^>]*><div class='ps_el'>([^<]+)<\/div><\/a>/gi;
    var match;

    while ((match = regex.exec(html)) !== null) {
        var performerUrl = normalizeUrl(SXYPRN_BASE, match[1]);
        var performerName = decodeHtml(match[2]);
        if (!performerUrl || seen[performerUrl]) {
            continue;
        }
        seen[performerUrl] = true;
        items.push(
            performerFolderItem(
                "sxyprn",
                performerName,
                performerUrl,
                "",
                performerUrl,
                "SxyPrn-Pornstar"
            )
        );
    }

    var nextUrl = extractNextSxyPrnPornstarsUrl(html, url || SXYPRN_PORNSTARS_URL);
    pushNextFolder(items, "sxyprn", nextUrl, "Weitere Pornstars laden.");
    return { categories: [], items: items };
}

function parseSxyPrnKeys(url) {
    var html = fetchHtml(url || SXYPRN_KEYS_URL, SXYPRN_BASE);
    var items = [];
    var seen = {};
    var regex = /<a[^>]+class='trend_link'[^>]+href='([^']+)'[^>]*>([\s\S]*?)<\/a>/gi;
    var match;

    while ((match = regex.exec(html)) !== null) {
        var pageUrl = normalizeUrl(SXYPRN_BASE, match[1]);
        var title = decodeHtml(match[2]);
        if (!pageUrl || !title || seen[pageUrl]) {
            continue;
        }
        seen[pageUrl] = true;
        items.push(
            folderItem(
                safeId("sxyprn_key_" + pageUrl),
                title,
                {
                    provider: "sxyprn",
                    section: "page",
                    url: pageUrl,
                    performerName: title,
                    searchUrl: pageUrl
                },
                "",
                "SxyPrn-Key oeffnen."
            )
        );
    }

    pushNextFolder(items, "sxyprn", extractNextSxyPrnPageUrl(html, url || SXYPRN_KEYS_URL), "Weitere Keys laden.");
    return { categories: [], items: items };
}

function parseSxyPrnPostList(url, args) {
    var html = fetchHtml(url, SXYPRN_BASE);
    var items = [];
    var seen = {};
    var regex = /href='(\/post\/[^']+\.html[^']*)'/gi;
    var match;

    while ((match = regex.exec(html)) !== null) {
        var pageUrl = normalizeUrl(SXYPRN_BASE, match[1]);
        if (!pageUrl || seen[pageUrl]) {
            continue;
        }
        seen[pageUrl] = true;
        var snippet = extractSnippet(html, match.index, 2200);
        var thumb = ensureAbsoluteMediaUrl(cleanupUrl(extractFirstGroup(snippet, /data-src='([^']+)'/i)));
        var duration = normalizeWhitespace(extractFirstGroup(snippet, /<span class='duration_small'[^>]*>([^<]+)<\/span>/i));
        var title = decodeHtml(
            extractFirstGroup(snippet, /<a class='tdn post_time'[^>]+title='([^']+)'/i) ||
            extractFirstGroup(snippet, /aria-label='([^']*) video'/i)
        );
        var performerUrl = normalizeUrl(SXYPRN_BASE, extractFirstGroup(snippet, /<a class='ps_link[^']*'[^>]+href='([^']+)'/i));
        var performerName = decodeHtml(extractFirstGroup(snippet, /<a class='ps_link[^']*'[^>]+data-subkey='([^']+)'/i));
        if (!performerName && args && args.performerName) {
            performerName = String(args.performerName);
        }
        items.push(
            externalVideoItem(
                "sxyprn",
                pageUrl,
                title || performerName || "SxyPrn Video",
                thumb,
                duration,
                {
                    performerName: performerName,
                    performerUrl: performerUrl,
                    performerThumbnailUrl: thumb,
                    searchUrl: performerUrl || buildSxyPrnSearchUrl(performerName)
                }
            )
        );
    }

    pushNextFolder(items, "sxyprn", extractNextSxyPrnPageUrl(html, url), "Weitere SxyPrn-Eintraege laden.");
    return { categories: [], items: items };
}

function parseSxyPrnDetail(url, args) {
    var context = resolveSxyPrnContext(url);
    if (!context.performerName && args && args.performerName) {
        context.performerName = args.performerName;
        context.performerUrl = args.performerUrl || "";
        context.searchUrl = args.searchUrl || buildSxyPrnSearchUrl(args.performerName);
        context.performerThumbnailUrl = args.performerThumbnailUrl || args.thumbnailUrl || "";
    }
    var html = fetchHtml(url, SXYPRN_BASE);
    return buildHosterSelectionDetailItems(
        "sxyprn",
        args.title || context.performerName || "SxyPrn",
        url,
        args.thumbnailUrl || context.performerThumbnailUrl,
        context,
        collectKnownHosterCandidates(html, url, SXYPRN_BASE),
        extractSxyPrnDirectStreamUrl(html, url),
        "SxyPrn direkt"
    );
}

function parsePornHoarderStars(url) {
    var html = fetchHtml(url || PORNHOARDER_STARS_URL, PORNHOARDER_BASE);
    var items = [];
    var seen = {};
    var regex = /<a href="(\/porn-star\/[^"]+\/)" class="video-link" title="([^"]+) porn videos">/gi;
    var match;

    while ((match = regex.exec(html)) !== null) {
        var performerUrl = normalizeUrl(PORNHOARDER_BASE, match[1]);
        var performerName = decodeHtml(match[2]);
        if (!performerUrl || seen[performerUrl]) {
            continue;
        }
        seen[performerUrl] = true;
        var snippet = extractSnippet(html, match.index, 1200);
        var thumb = cleanupUrl(extractFirstGroup(snippet, /data-src="([^"]+)"/i));
        items.push(
            performerFolderItem(
                "pornhoarder",
                performerName,
                performerUrl,
                thumb,
                performerUrl,
                "PornHoarder-Pornstar"
            )
        );
    }

    if (items.length === 0) {
        regex = /<a href=["'](\/porn-star\/[^"']+\/)["'][^>]*>([\s\S]*?)<\/a>/gi;
        while ((match = regex.exec(html)) !== null) {
            performerUrl = normalizeUrl(PORNHOARDER_BASE, match[1]);
            if (!performerUrl || seen[performerUrl]) {
                continue;
            }
            seen[performerUrl] = true;
            snippet = match[0];
            performerName = decodeHtml(
                extractFirstGroup(snippet, /title=["']([^"']+)/i) ||
                stripTags(snippet)
            );
            thumb = cleanupUrl(extractFirstGroup(extractSnippet(html, match.index, 1200), /(?:data-src|src)=["']([^"']+)["']/i));
            items.push(
                performerFolderItem(
                    "pornhoarder",
                    performerName || "PornHoarder Profil",
                    performerUrl,
                    thumb,
                    performerUrl,
                    "PornHoarder-Pornstar"
                )
            );
        }
    }

    pushNextFolder(items, "pornhoarder", extractNextPageUrl(html, PORNHOARDER_BASE), "Weitere Pornstars laden.");
    return { categories: [], items: items };
}

function parsePornHoarderDirectory(url, pathSegment, description) {
    var html = fetchHtml(url, PORNHOARDER_BASE);
    var items = [];
    var seen = {};
    var escaped = String(pathSegment || "").replace(/[.*+?^${}()|[\]\\]/g, "\\$&");
    var regex = new RegExp("<a href=\"(" + escaped + "[^\"]+/)\" class=\"video-link\" title=\"([^\"]+) porn videos\">", "gi");
    var match;

    while ((match = regex.exec(html)) !== null) {
        var pageUrl = normalizeUrl(PORNHOARDER_BASE, match[1]);
        if (!pageUrl || seen[pageUrl]) {
            continue;
        }
        seen[pageUrl] = true;
        var snippet = extractSnippet(html, match.index, 1200);
        var thumb = cleanupUrl(extractFirstGroup(snippet, /data-src="([^"]+)"/i));
        items.push(
            folderItem(
                safeId("pornhoarder_dir_" + pageUrl),
                decodeHtml(match[2]),
                {
                    provider: "pornhoarder",
                    section: "page",
                    url: pageUrl
                },
                thumb,
                description || "Verzeichnis"
            )
        );
    }

    pushNextFolder(items, "pornhoarder", extractNextPageUrl(html, PORNHOARDER_BASE), "Weitere Eintraege laden.");
    return { categories: [], items: items };
}

function parsePornHoarderVideos(url, args) {
    var html = fetchHtml(url, PORNHOARDER_BASE);
    var items = [];
    var performerName = normalizeWhitespace(
        args.performerName ||
        decodeHtml(extractFirstGroup(html, /<title>([^<]+) porn videos/i)) ||
        decodeHtml(extractFirstGroup(html, /<li><a href="\/search\/\?search=[^"]+">([^<]+)<\/a><\/li>/i))
    ).replace(/\s+porn videos$/i, "");
    var performerThumb = cleanupUrl(
        extractFirstGroup(html, /class="user-avatar-image[^"]*" data-src="([^"]+)"/i) ||
        extractFirstGroup(html, /<meta property="og:image" content="([^"]+)"/i)
    );
    var regex = /<a href="(\/pornvideo\/[^"]+)" class="video-link" title="([^"]+)">/gi;
    var match;
    var seen = {};

    while ((match = regex.exec(html)) !== null) {
        var pageUrl = normalizeUrl(PORNHOARDER_BASE, match[1]);
        if (!pageUrl || seen[pageUrl]) {
            continue;
        }
        seen[pageUrl] = true;
        var snippet = extractSnippet(html, match.index, 1600);
        var thumb = cleanupUrl(extractFirstGroup(snippet, /data-src="([^"]+)"/i));
        var duration = normalizeWhitespace(extractFirstGroup(snippet, /<div class="video-length">([^<]+)<\/div>/i));
        items.push(
            externalVideoItem(
                "pornhoarder",
                pageUrl,
                decodeHtml(match[2]),
                thumb,
                duration,
                {
                    performerName: performerName,
                    performerUrl: url,
                    performerThumbnailUrl: performerThumb || thumb,
                    searchUrl: url
                }
            )
        );
    }

    pushNextFolder(items, "pornhoarder", extractNextPageUrl(html, PORNHOARDER_BASE), "Weitere Videos laden.");
    return { categories: [], items: items };
}

function parsePornHoarderVideoList(url, args) {
    var html = fetchHtml(url, PORNHOARDER_BASE);
    var items = [];
    var seen = {};
    var regex = /<a href="(\/pornvideo\/[^"]+)" class="video-link">/gi;
    var match;

    while ((match = regex.exec(html)) !== null) {
        var pageUrl = normalizeUrl(PORNHOARDER_BASE, match[1]);
        if (!pageUrl || seen[pageUrl]) {
            continue;
        }
        seen[pageUrl] = true;
        var snippet = extractSnippet(html, match.index, 1800);
        var title = decodeHtml(
            extractFirstGroup(snippet, /<p class="video-title">\s*([^<]+)\s*<\/p>/i) ||
            extractFirstGroup(snippet, /title="([^"]+)"/i)
        );
        var thumb = cleanupUrl(extractFirstGroup(snippet, /data-src="([^"]+)"/i));
        var duration = normalizeWhitespace(extractFirstGroup(snippet, /<div class="video-length">([^<]+)<\/div>/i));
        items.push(
            externalVideoItem(
                "pornhoarder",
                pageUrl,
                title || "PornHoarder Video",
                thumb,
                duration,
                {
                    performerName: args && args.performerName || "",
                    performerThumbnailUrl: thumb,
                    searchUrl: args && args.searchUrl || ""
                }
            )
        );
    }

    pushNextFolder(items, "pornhoarder", extractNextPageUrl(html, PORNHOARDER_BASE), "Weitere Videos laden.");
    return { categories: [], items: items };
}

function parsePornHoarderSearch(query, page) {
    var normalizedQuery = normalizeWhitespace(query || "");
    if (!normalizedQuery) {
        return { categories: [], items: [] };
    }

    var response = fetchHtmlPost(
        PORNHOARDER_BASE + "ajax_search.php",
        toFormBody({
            search: normalizedQuery,
            sort: "0",
            date: "0",
            author: "0",
            page: String(page || 1)
        }),
        {
            "Content-Type": "application/x-www-form-urlencoded; charset=UTF-8",
            "X-Requested-With": "XMLHttpRequest"
        },
        PORNHOARDER_BASE + "search/?search=" + encodeURIComponent(normalizedQuery)
    );
    var items = [];
    var seen = {};
    var regex = /<a href="(\/pornvideo\/[^"]+)" class="video-link" title="([^"]+)">/gi;
    var match;

    while ((match = regex.exec(response)) !== null) {
        var pageUrl = normalizeUrl(PORNHOARDER_BASE, match[1]);
        if (!pageUrl || seen[pageUrl]) {
            continue;
        }
        seen[pageUrl] = true;
        var snippet = extractSnippet(response, match.index, 1600);
        var thumb = cleanupUrl(extractFirstGroup(snippet, /data-src="([^"]+)"/i));
        var duration = normalizeWhitespace(extractFirstGroup(snippet, /<div class="video-length">([^<]+)<\/div>/i));
        items.push(
            externalVideoItem(
                "pornhoarder",
                pageUrl,
                decodeHtml(match[2]),
                thumb,
                duration,
                {
                    performerName: normalizedQuery,
                    performerThumbnailUrl: thumb,
                    searchUrl: buildPornHoarderSearchUrl(normalizedQuery)
                }
            )
        );
    }

    if (response.indexOf('id="search-pagination"') >= 0 && items.length > 0) {
        items.push(
            folderItem(
                safeId("pornhoarder_next_" + normalizedQuery + "_" + page),
                "Naechste Seite",
                {
                    provider: "pornhoarder",
                    section: "search",
                    query: normalizedQuery,
                    url: buildPornHoarderSearchUrl(normalizedQuery),
                    page: String((page || 1) + 1),
                    performerName: normalizedQuery,
                    searchUrl: buildPornHoarderSearchUrl(normalizedQuery)
                },
                "",
                "Weitere Suchtreffer laden."
            )
        );
    }

    return { categories: [], items: items };
}

function parsePornHoarderDetail(url, args) {
    var context = resolvePornHoarderContext(url, args);
    return buildPlayableDetailItems("pornhoarder", args.title || context.performerName || "PornHoarder", url, args.thumbnailUrl || context.performerThumbnailUrl, context);
}

function parseHornySimpList(url, args) {
    var html = fetchHtml(url, HORNYSIMP_BASE);
    var items = [];
    var regex = /<div class="pt-cv-ifield">[\s\S]*?<\/div>\s*<\/div>/gi;
    var match;
    var seen = {};

    while ((match = regex.exec(html)) !== null) {
        var block = match[0];
        var pageUrl = normalizeUrl(HORNYSIMP_BASE, extractFirstGroup(block, /<a href="([^"]+)"/i));
        if (!pageUrl || seen[pageUrl]) {
            continue;
        }
        seen[pageUrl] = true;
        var title = decodeHtml(
            extractFirstGroup(block, /<h4 class="pt-cv-title">[\s\S]*?<a [^>]*>([\s\S]*?)<\/a>/i) ||
            extractFirstGroup(block, /title="([^"]+)"/i)
        );
        var thumb = normalizeUrl(
            HORNYSIMP_BASE,
            extractFirstGroup(block, /<img[^>]+src="([^"]+)"/i) ||
            extractFirstGroup(block, /<img[^>]+data-src="([^"]+)"/i)
        );
        var performerName = normalizeWhitespace(
            (args && args.performerName) ||
            extractFirstGroup(title, /^([^,-:]+)\s*-/i)
        );

        items.push(
            externalVideoItem(
                "hornysimp",
                pageUrl,
                title || "HornySimp Video",
                thumb,
                "",
                {
                    performerName: performerName,
                    performerThumbnailUrl: thumb,
                    searchUrl: performerName ? buildHornySimpSearchUrl(performerName) : ""
                }
            )
        );
    }

    if (items.length === 0) {
        regex = /<a href="(https?:\/\/(?:hornysimp|hornyfanz)\.com\/[^"]+\/)"[\s\S]*?<img[^>]+(?:data-src|src)="([^"]+)"/gi;
        while ((match = regex.exec(html)) !== null) {
            pageUrl = cleanupUrl(match[1]);
            if (!pageUrl || seen[pageUrl]) {
                continue;
            }
            seen[pageUrl] = true;
            block = extractSnippet(html, match.index, 1800);
            title = decodeHtml(
                extractFirstGroup(block, /<h[234][^>]*>([\s\S]*?)<\/h[234]>/i) ||
                extractFirstGroup(block, /title="([^"]+)"/i)
            );
            performerName = normalizeWhitespace(
                (args && args.performerName) ||
                extractFirstGroup(title, /^([^,-:]+)\s*-/i)
            );
            items.push(
                externalVideoItem(
                    "hornysimp",
                    pageUrl,
                    title || "HornySimp Video",
                    normalizeUrl(HORNYSIMP_BASE, match[2]),
                    "",
                    {
                        performerName: performerName,
                        performerThumbnailUrl: normalizeUrl(HORNYSIMP_BASE, match[2]),
                        searchUrl: performerName ? buildHornySimpSearchUrl(performerName) : ""
                    }
                )
            );
        }
    }

    pushNextFolder(items, "hornysimp", extractNextPageUrl(html, HORNYSIMP_BASE), "Weitere HornySimp-Eintraege laden.");
    return { categories: [], items: items };
}

function parseHornySimpModels(url) {
    var html = fetchHtml(url || HORNYSIMP_MODELS_URL, HORNYSIMP_BASE);
    var items = [];
    var seen = {};
    var regex = /<a href="(https?:\/\/(?:hornysimp|hornyfanz)\.com\/[^"]+\/)">[\s\S]*?<img[^>]+src="([^"]+)"[\s\S]*?<h6[^>]*>[\s\S]*?<a href="https?:\/\/(?:hornysimp|hornyfanz)\.com\/[^"]+\/">([\s\S]*?)<\/a>/gi;
    var match;

    while ((match = regex.exec(html)) !== null) {
        var performerUrl = cleanupUrl(match[1]);
        if (!performerUrl || seen[performerUrl]) {
            continue;
        }
        seen[performerUrl] = true;
        items.push(
            performerFolderItem(
                "hornysimp",
                decodeHtml(match[3]),
                performerUrl,
                normalizeUrl(HORNYSIMP_BASE, match[2]),
                performerUrl,
                "HornySimp-Model"
            )
        );
    }

    return { categories: [], items: items };
}

function parseHornySimpDetail(url, args) {
    var context = resolveHornySimpContext(url, args);
    if (!context.performerName && args && args.performerName) {
        context.performerName = args.performerName;
        context.searchUrl = args.searchUrl || buildHornySimpSearchUrl(args.performerName);
        context.performerThumbnailUrl = args.performerThumbnailUrl || args.thumbnailUrl || "";
    }
    var html = fetchHtml(url, HORNYSIMP_BASE);
    return buildHosterSelectionDetailItems(
        "hornysimp",
        args.title || context.performerName || "HornySimp",
        url,
        args.thumbnailUrl || context.performerThumbnailUrl,
        context,
        collectKnownHosterCandidates(html, url, HORNYSIMP_BASE),
        extractEmbeddedStreamFromHtml(html, url, HORNYSIMP_BASE) || extractGenericStreamUrl(html),
        "HornySimp direkt"
    );
}

function parseKernelVideoList(url, baseUrl, provider, args) {
    var html = fetchHtml(url, baseUrl);
    var items = [];
    var seen = {};
    var regex = /<div class="item[\s\S]*?<\/a>\s*<\/div>/gi;
    var match;

    while ((match = regex.exec(html)) !== null) {
        var block = match[0];
        var pageUrl = cleanupUrl(extractFirstGroup(block, /<a href="(https?:\/\/[^"]+\/video\/[^"]+\/)"/i));
        if (!pageUrl || seen[pageUrl]) {
            continue;
        }
        seen[pageUrl] = true;
        var thumb =
            cleanupUrl(extractFirstGroup(block, /<img[^>]+data-webp="([^"]+)"/i)) ||
            cleanupUrl(extractFirstGroup(block, /<img[^>]+src="([^"]+)"/i));
        var title = decodeHtml(
            extractFirstGroup(block, /<strong class="title">\s*([\s\S]*?)\s*<\/strong>/i) ||
            extractFirstGroup(block, /title="([^"]+)"/i)
        );
        var duration = normalizeWhitespace(extractFirstGroup(block, /<div class="duration">([^<]+)<\/div>/i));
        var performerName = normalizeWhitespace((args && args.performerName) || extractFirstGroup(title, /^([^,-:]+)\s*-/i));
        items.push(
            resolvablePlayableItem(
                provider,
                pageUrl,
                title || "Video",
                thumb,
                duration,
                {
                    performerName: performerName,
                    performerThumbnailUrl: thumb,
                    searchUrl: buildProviderSearchUrl(provider, performerName)
                }
            )
        );
    }

    pushNextFolder(items, provider, extractNextPageUrl(html, baseUrl), "Weitere Eintraege laden.");
    return { categories: [], items: items };
}

function parseKernelModels(url, baseUrl, provider, label) {
    var html = fetchHtml(url, baseUrl);
    var items = [];
    var seen = {};
    var regex = /<a class="item" href="(https?:\/\/[^"]+\/models\/[^"]+\/)" title="([^"]+)">[\s\S]*?<div class="img">([\s\S]*?)<\/div>[\s\S]*?<div class="videos">([^<]+)<\/div>/gi;
    var match;

    while ((match = regex.exec(html)) !== null) {
        var performerUrl = cleanupUrl(match[1]);
        if (!performerUrl || seen[performerUrl]) {
            continue;
        }
        seen[performerUrl] = true;
        var thumb = cleanupUrl(extractFirstGroup(match[3], /<img[^>]+src="([^"]+)"/i));
        items.push(
            performerFolderItem(
                provider,
                decodeHtml(match[2]),
                performerUrl,
                thumb,
                performerUrl,
                label + "-Model | " + normalizeWhitespace(match[4])
            )
        );
    }

    pushNextFolder(items, provider, extractNextPageUrl(html, baseUrl), "Weitere Models laden.");
    return { categories: [], items: items };
}

function parseKernelCategories(url, baseUrl, provider, label) {
    var html = fetchHtml(url, baseUrl);
    var items = [];
    var seen = {};
    var regex = /<a class="item" href="(https?:\/\/[^"]+\/categories\/[^"]+\/)" title="([^"]+)">[\s\S]*?<div class="img">([\s\S]*?)<\/div>[\s\S]*?<div class="videos">([^<]+)<\/div>/gi;
    var match;

    while ((match = regex.exec(html)) !== null) {
        var pageUrl = cleanupUrl(match[1]);
        if (!pageUrl || seen[pageUrl]) {
            continue;
        }
        seen[pageUrl] = true;
        var thumb = cleanupUrl(extractFirstGroup(match[3], /<img[^>]+src="([^"]+)"/i));
        items.push(
            folderItem(
                safeId(provider + "_category_" + pageUrl),
                decodeHtml(match[2]),
                {
                    provider: provider,
                    section: "page",
                    url: pageUrl,
                    categoryName: decodeHtml(match[2])
                },
                thumb,
                label + "-Kategorie | " + normalizeWhitespace(match[4])
            )
        );
    }

    pushNextFolder(items, provider, extractNextPageUrl(html, baseUrl), "Weitere Kategorien laden.");
    return { categories: [], items: items };
}

function parseKernelDetail(url, baseUrl, provider, label, args) {
    var context = resolveKernelContext(url, baseUrl, provider, args);
    var html = fetchHtml(url, baseUrl);
    var streamUrl = extractKernelDirectStream(html, url, baseUrl) || extractEmbeddedStreamFromHtml(html, url, baseUrl) || extractGenericStreamUrl(html);
    return buildHosterSelectionDetailItems(
        provider,
        args.title || context.performerName || label,
        url,
        args.thumbnailUrl || context.performerThumbnailUrl,
        context,
        collectKnownHosterCandidates(html, url, baseUrl),
        streamUrl,
        label + " direkt"
    );
}

function resolveKernelContext(pageUrl, baseUrl, provider, args) {
    var html = safeFetchHtml(pageUrl, baseUrl);
    var performerName = normalizeWhitespace(
        (args && args.performerName) ||
        decodeHtml(extractFirstGroup(html, /video_models:\s*'([^']+)'/i)).split(",")[0] ||
        decodeHtml(extractFirstGroup(html, /<a href="https?:\/\/[^"]+\/models\/[^"]+\/">([^<]+)<\/a>/i))
    );
    var performerUrl = cleanupUrl(extractFirstGroup(html, /<a href="(https?:\/\/[^"]+\/models\/[^"]+\/)">/i));
    var thumb =
        cleanupUrl(extractFirstGroup(html, /preview_url:\s*'([^']+)'/i)) ||
        cleanupUrl(extractFirstGroup(html, /<meta property="og:image" content="([^"]+)"/i));
    return {
        performerName: performerName,
        performerUrl: performerUrl,
        performerThumbnailUrl: thumb,
        searchUrl: performerUrl || buildProviderSearchUrl(provider, performerName)
    };
}

function extractKernelDirectStream(html, pageUrl, baseUrl) {
    var streams = [];
    pushIfPresent(streams, cleanupUrl(extractFirstGroup(html, /video_alt_url:\s*'function\/0\/([^']+)'/i)));
    pushIfPresent(streams, cleanupUrl(extractFirstGroup(html, /video_url:\s*'function\/0\/([^']+)'/i)));
    pushIfPresent(streams, cleanupUrl(extractFirstGroup(html, /video_alt_url:\s*'([^']+\.mp4[^']*)'/i)));
    pushIfPresent(streams, cleanupUrl(extractFirstGroup(html, /video_url:\s*'([^']+\.mp4[^']*)'/i)));
    pushIfPresent(streams, cleanupUrl(extractFirstGroup(html, /video_alt_url:\s*"([^"]+\.mp4[^"]*)"/i)));
    pushIfPresent(streams, cleanupUrl(extractFirstGroup(html, /video_url:\s*"([^"]+\.mp4[^"]*)"/i)));
    pushIfPresent(streams, cleanupUrl(extractFirstGroup(html, /<source[^>]+src="([^"]+\.mp4[^"]*)"/i)));
    pushIfPresent(streams, cleanupUrl(extractFirstGroup(html, /<source[^>]+src='([^']+\.mp4[^']*)'/i)));
    if (streams.length === 0) {
        return "";
    }
    streams = uniqueNonEmpty(streams).sort(function (left, right) {
        return streamQualityScore(right) - streamQualityScore(left);
    });
    return normalizeUrl(baseUrl, streams[0]);
}

function extractHornyFapStream(pageUrl, title) {
    var html = fetchHtml(pageUrl, HORNYFAP_BASE);
    var streamUrl = extractKernelDirectStream(html, pageUrl, HORNYFAP_BASE) || extractEmbeddedStreamFromHtml(html, pageUrl, HORNYFAP_BASE) || extractGenericStreamUrl(html);
    return createResolverItem("hornyfap", pageUrl, title, streamUrl, [html], "HornyFap-Playerdaten fehlten.");
}

function extractThotHDStream(pageUrl, title) {
    var html = fetchHtml(pageUrl, THOTHD_BASE);
    var streamUrl = extractKernelDirectStream(html, pageUrl, THOTHD_BASE) || extractEmbeddedStreamFromHtml(html, pageUrl, THOTHD_BASE) || extractGenericStreamUrl(html);
    return createResolverItem("thothd", pageUrl, title, streamUrl, [html], "ThotHD-Playerdaten fehlten.");
}

function parseEroThotsList(url, args) {
    var html = fetchHtml(url, EROTHOTS_BASE);
    var items = [];
    var seen = {};
    var regex = /<a class="video(?:\s+video-media)?" href="(https?:\/\/erothots\.(?:co|com|1\.com)\/video\/[^"]+)"[\s\S]*?<img[^>]+(?:data-src|src)="([^"]+)"[^>]+alt="([^"]+)"[\s\S]*?<span class="caption[^"]*">([^<]+)<\/span>/gi;
    var match;

    while ((match = regex.exec(html)) !== null) {
        var pageUrl = cleanupUrl(match[1]);
        if (!pageUrl || seen[pageUrl]) {
            continue;
        }
        seen[pageUrl] = true;
        var title = decodeHtml(match[3]);
        var performerName = normalizeWhitespace((args && args.performerName) || title);
        items.push(
            resolvablePlayableItem(
                "erothots",
                pageUrl,
                title || "EroThots Video",
                cleanupUrl(match[2]),
                normalizeWhitespace(match[4]),
                {
                    performerName: performerName,
                    performerThumbnailUrl: cleanupUrl(match[2]),
                    searchUrl: buildEroThotsSearchUrl(performerName)
                }
            )
        );
    }

    pushNextFolder(items, "erothots", extractFirstGroup(html, /<a id="loadmore" href="([^"]+)"/i), "Weitere EroThots-Eintraege laden.");
    return { categories: [], items: items };
}

function parseEroThotsDetail(url, args) {
    var context = parseEroThotsDetailContext(url);
    var thumb = context.performerThumbnailUrl;
    return buildPlayableDetailItems(
        "erothots",
        args.title || context.performerName || "EroThots",
        url,
        args.thumbnailUrl || thumb,
        context
    );
}

function parseEroThotsDetailContext(url) {
    var html = safeFetchHtml(url, EROTHOTS_BASE);
    var performerName = normalizeWhitespace(
        decodeHtml(extractFirstGroup(html, /<h1[^>]*class="[^"]*title[^"]*"[^>]*>([^<]+)<\/h1>/i)) ||
        decodeHtml(extractFirstGroup(html, /"name":"([^"]+)"/i))
    );
    var searchUrl = cleanupUrl(extractFirstGroup(html, /<a class="btn small" href="(https?:\/\/erothots\.(?:co|com|1\.com)\/videos\/[^"]+)"/i));
    var thumb = cleanupUrl(
        extractFirstGroup(html, /<video[^>]+poster="([^"]+)"/i) ||
        extractFirstGroup(html, /<meta property="og:image" content="([^"]+)"/i)
    );
    return {
        performerName: performerName,
        performerUrl: "",
        performerThumbnailUrl: thumb,
        searchUrl: searchUrl || buildEroThotsSearchUrl(performerName)
    };
}

function extractEroThotsStream(pageUrl, title) {
    var html = fetchHtml(pageUrl, EROTHOTS_BASE);
    var streamUrl =
        cleanupUrl(extractFirstGroup(html, /<source[^>]+src="([^"]+\.mp4[^"]*)"/i)) ||
        cleanupUrl(extractFirstGroup(html, /<source[^>]+src='([^']+\.mp4[^']*)'/i)) ||
        cleanupUrl(extractFirstGroup(html, /<video[^>]+src="([^"]+\.mp4[^"]*)"/i)) ||
        extractEmbeddedStreamFromHtml(html, pageUrl, EROTHOTS_BASE) ||
        extractGenericStreamUrl(html);
    return createResolverItem("erothots", pageUrl, title, streamUrl, [html], "EroThots-MP4 fehlte.");
}

function parsePimpBunnyList(url, args) {
    var html = fetchHtml(url, PIMPBUNNY_BASE);
    var items = [];
    var seen = {};
    var regex = /href="(https?:\/\/pimpbunny\.com\/(?:[a-z]{2}\/)?videos\/[^"]+\/)"[\s\S]*?(?:data-src|src)="([^"]+)"[\s\S]*?(?:alt|title)="([^"]+)"/gi;
    var match;

    while ((match = regex.exec(html)) !== null) {
        var pageUrl = cleanupUrl(match[1]);
        if (!pageUrl || seen[pageUrl]) {
            continue;
        }
        seen[pageUrl] = true;
        var title = decodeHtml(match[3]);
        items.push(
            externalVideoItem(
                "pimpbunny",
                pageUrl,
                title || "PimpBunny Video",
                cleanupUrl(match[2]),
                "",
                {
                    performerName: normalizeWhitespace((args && args.performerName) || title),
                    performerThumbnailUrl: cleanupUrl(match[2]),
                    searchUrl: buildPimpBunnySearchUrl((args && args.performerName) || title)
                }
            )
        );
    }

    pushNextFolder(items, "pimpbunny", extractNextPageUrl(html, PIMPBUNNY_BASE), "Weitere PimpBunny-Eintraege laden.");
    return { categories: [], items: items };
}

function parsePimpBunnyModels(url) {
    var html = fetchHtml(url, PIMPBUNNY_BASE);
    var items = [];
    var seen = {};
    var regex = /href="(https?:\/\/pimpbunny\.com\/(?:[a-z]{2}\/)?onlyfans-creators\/[^"]+\/)"[\s\S]*?(?:data-src|src)="([^"]+)"[\s\S]*?(?:alt|title)="([^"]+)"/gi;
    var match;

    while ((match = regex.exec(html)) !== null) {
        var performerUrl = cleanupUrl(match[1]);
        if (!performerUrl || seen[performerUrl]) {
            continue;
        }
        seen[performerUrl] = true;
        items.push(
            performerFolderItem(
                "pimpbunny",
                decodeHtml(match[3]),
                performerUrl,
                cleanupUrl(match[2]),
                performerUrl,
                "PimpBunny-Creator"
            )
        );
    }

    pushNextFolder(items, "pimpbunny", extractNextPageUrl(html, PIMPBUNNY_BASE), "Weitere PimpBunny-Creator laden.");
    return { categories: [], items: items };
}

function parsePimpBunnyCategories(url) {
    var html = fetchHtml(url, PIMPBUNNY_BASE);
    var items = [];
    var seen = {};
    var regex = /href="(https?:\/\/pimpbunny\.com\/(?:[a-z]{2}\/)?categories\/[^"]+\/)"/gi;
    var match;

    while ((match = regex.exec(html)) !== null) {
        var pageUrl = cleanupUrl(match[1]);
        if (!pageUrl || seen[pageUrl]) {
            continue;
        }
        seen[pageUrl] = true;
        var snippet = extractSnippet(html, match.index, 1000);
        var title = decodeHtml(
            extractFirstGroup(snippet, /(?:alt|title)="([^"]+)"/i) ||
            slugToTitle(extractFirstGroup(pageUrl, /\/categories\/([^\/]+)\//i))
        );
        items.push(
            folderItem(
                safeId("pimpbunny_category_" + pageUrl),
                title || "PimpBunny Kategorie",
                {
                    provider: "pimpbunny",
                    section: "page",
                    url: pageUrl,
                    categoryName: title
                },
                "",
                "PimpBunny-Kategorie oeffnen."
            )
        );
    }

    if (items.length === 0) {
        regex = /<input name="(?:category|appearance|other)" type="checkbox" value="([^"]+)"><span>([^<]+)<\/span>/gi;
        while ((match = regex.exec(html)) !== null) {
            var value = normalizeWhitespace(match[1]);
            if (!value || seen[value]) {
                continue;
            }
            seen[value] = true;
            items.push(
                folderItem(
                    safeId("pimpbunny_category_" + value),
                    decodeHtml(match[2]),
                    {
                        provider: "pimpbunny",
                        section: "page",
                        url: buildPimpBunnySearchUrl(match[2]),
                        categoryName: decodeHtml(match[2])
                    },
                    "",
                    "PimpBunny-Filter/Tag oeffnen."
                )
            );
        }
    }

    pushNextFolder(items, "pimpbunny", extractNextPageUrl(html, PIMPBUNNY_BASE), "Weitere PimpBunny-Kategorien laden.");
    return { categories: [], items: items };
}

function parsePimpBunnyDirectory(url, section, descriptionLabel) {
    var html = fetchHtml(url, PIMPBUNNY_BASE);
    var items = [];
    var seen = {};
    var sectionPattern = section === "albums" ? "albums" : "tags";
    var regex = new RegExp('href="(https?:\\/\\/pimpbunny\\.com\\/(?:[a-z]{2}\\/)?' + sectionPattern + '\\/[^"]+\\/)"', "gi");
    var match;

    while ((match = regex.exec(html)) !== null) {
        var pageUrl = cleanupUrl(match[1]);
        if (!pageUrl || seen[pageUrl]) {
            continue;
        }
        seen[pageUrl] = true;
        var snippet = extractSnippet(html, match.index, 1000);
        var title = decodeHtml(
            extractFirstGroup(snippet, /(?:alt|title)="([^"]+)"/i) ||
            slugToTitle(extractFirstGroup(pageUrl, new RegExp("\\/" + sectionPattern + "\\/([^\\/]+)\\/", "i")))
        );
        items.push(
            folderItem(
                safeId("pimpbunny_" + section + "_" + pageUrl),
                title || ("albums" === section ? "PimpBunny Album" : "PimpBunny Tag"),
                {
                    provider: "pimpbunny",
                    section: "page",
                    url: pageUrl
                },
                "",
                descriptionLabel
            )
        );
        if (items.length >= 120) {
            break;
        }
    }

    pushNextFolder(items, "pimpbunny", extractNextPageUrl(html, PIMPBUNNY_BASE), "Weitere PimpBunny-Eintraege laden.");
    return { categories: [], items: items };
}

function parsePimpBunnyDetail(url, args) {
    var context = parsePimpBunnyDetailContext(url);
    var thumb = context.performerThumbnailUrl;
    return buildPlayableDetailItems(
        "pimpbunny",
        args.title || context.performerName || "PimpBunny",
        url,
        args.thumbnailUrl || thumb,
        context
    );
}

function parsePimpBunnyDetailContext(url) {
    var html = safeFetchHtml(url, PIMPBUNNY_BASE);
    var performerUrl = cleanupUrl(extractFirstGroup(html, /href="(https:\/\/pimpbunny\.com\/(?:[a-z]{2}\/)?onlyfans-creators\/[^"]+\/)"/i));
    var performerName = normalizeWhitespace(
        decodeHtml(extractFirstGroup(html, /<meta name="keywords" content="[^"]*?,\s*([^,"]+)"/i)) ||
        decodeHtml(extractFirstGroup(html, /<h1[^>]*>([^<]+)<\/h1>/i))
    );
    var thumb = cleanupUrl(extractFirstGroup(html, /<meta property="og:image" content="([^"]+)"/i));
    var videoId = normalizeWhitespace(extractFirstGroup(html, /videoId:\s*'([^']+)'/i));
    return {
        performerName: performerName,
        performerUrl: performerUrl,
        performerThumbnailUrl: thumb,
        searchUrl: performerUrl || buildPimpBunnySearchUrl(performerName),
        embedUrl: videoId ? normalizeUrl(PIMPBUNNY_BASE, "/embed/" + videoId) : ""
    };
}

function extractPimpBunnyStream(pageUrl, title) {
    var html = fetchHtml(pageUrl, PIMPBUNNY_BASE);
    var videoId = normalizeWhitespace(extractFirstGroup(html, /videoId:\s*'([^']+)'/i));
    var embedUrl = videoId ? normalizeUrl(PIMPBUNNY_BASE, "/embed/" + videoId) : "";
    var embedHtml = embedUrl ? safeFetchHtml(embedUrl, pageUrl) : "";
    var streamUrl =
        cleanupUrl(extractFirstGroup(embedHtml, /<source[^>]+src="([^"]+)"/i)) ||
        cleanupUrl(extractFirstGroup(html, /<source[^>]+src="([^"]+)"/i)) ||
        extractGenericStreamUrl(embedHtml) ||
        extractGenericStreamUrl(html);
    return createResolverItem("pimpbunny", pageUrl, title, streamUrl, [html, embedHtml], "PimpBunny stellt den Stream im aktuellen HTML nicht offen bereit.");
}

function extractVideoStream(pageUrl, provider, title) {
    var referer = provider === "xnxx" ? XNXX_BASE : XVIDEOS_BASE;
    var html = fetchHtml(pageUrl, referer);
    var streamUrl =
        extractFirstGroup(html, /setVideoHLS\('([^']+)/) ||
        extractFirstGroup(html, /setVideoUrlHigh\('([^']+)/) ||
        extractFirstGroup(html, /setVideoUrlLow\('([^']+)/) ||
        extractFirstGroup(html, /html5player\.setVideoUrl\('([^']+)/) ||
        extractFirstGroup(html, /["']contentUrl["']\s*:\s*["']([^"']+)["']/i) ||
        extractGenericStreamUrl(html);

    return createResolverItem(provider, pageUrl, title, streamUrl, [html], "HTML5-Playerdaten fehlten.");
}

function extractBTBFStream(pageUrl, title) {
    var cleanPageUrl = normalizeUrl(BTBF_BASE, pageUrl);
    var pageHtml = safeFetchHtml(cleanPageUrl, BTBF_BASE);
    var diagnosticHtml = [pageHtml];
    var playerUrl =
        extractBTBFPlayerUrl(pageHtml, cleanPageUrl) ||
        (cleanPageUrl.indexOf("/player?") >= 0 ? cleanPageUrl : buildBTBFPlayerUrl(cleanPageUrl));
    var streamUrl = extractBTBFStreamUrl(pageHtml);

    if (!streamUrl && playerUrl) {
        var playerHtml = safeFetchHtml(playerUrl, cleanPageUrl);
        diagnosticHtml.push(playerHtml);
        streamUrl =
            extractBTBFStreamUrl(playerHtml) ||
            extractEmbeddedStreamFromHtml(playerHtml, playerUrl, BTBF_BASE) ||
            extractGenericStreamUrl(playerHtml);
    }

    if (!streamUrl && cleanPageUrl.indexOf("/player?") < 0) {
        var fallbackPlayerHtml = safeFetchHtml(buildBTBFPlayerUrl(cleanPageUrl), cleanPageUrl);
        diagnosticHtml.push(fallbackPlayerHtml);
        streamUrl =
            extractBTBFStreamUrl(fallbackPlayerHtml) ||
            extractEmbeddedStreamFromHtml(fallbackPlayerHtml, cleanPageUrl, BTBF_BASE) ||
            extractGenericStreamUrl(fallbackPlayerHtml);
    }

    return createResolverItem("btbf", cleanPageUrl, title, streamUrl, diagnosticHtml, "BTBF-Player lieferte keinen direkten Stream.");
}

function extractSxyPrnStream(pageUrl, title) {
    var html = fetchHtml(pageUrl, SXYPRN_BASE);
    var streamUrl = extractSxyPrnDirectStreamUrl(html, pageUrl) ||
        extractEmbeddedStreamFromHtml(html, pageUrl, SXYPRN_BASE) ||
        extractGenericStreamUrl(html);

    return createResolverItem("sxyprn", pageUrl, title, streamUrl, [html], "SxyPrn-Map konnte keinen Stream liefern.");
}

function extractCamCapsStream(pageUrl, title) {
    var html = fetchHtml(pageUrl, CAMCAPS_BASE);
    var streamUrl =
        cleanupUrl(extractFirstGroup(html, /<source[^>]+src="([^"]+\.mp4[^"]*)"/i)) ||
        extractKernelDirectStream(html, pageUrl, CAMCAPS_BASE) ||
        extractEmbeddedStreamFromHtml(html, pageUrl, CAMCAPS_BASE) ||
        extractGenericStreamUrl(html);
    return createResolverItem("camcaps", pageUrl, title, streamUrl, [html], "CamCaps-Detailseite enthielt keinen nativen Stream.");
}

function extractXMoviesStream(pageUrl, title) {
    var html = fetchHtml(pageUrl, XMOVIES_BASE);
    var streamUrl =
        extractXMoviesDownloadStream(html, pageUrl) ||
        extractEmbeddedStreamFromHtml(html, pageUrl, XMOVIES_BASE) ||
        extractGenericStreamUrl(html);
    return createResolverItem("xmovies", pageUrl, title, streamUrl, [html], "XMovies-Hoster konnten nicht aufgeloest werden.");
}

function extractPornHoarderStream(pageUrl, title) {
    var html = fetchHtml(pageUrl, PORNHOARDER_BASE);
    var playerUrl = normalizeUrl(PORNHOARDER_BASE, extractFirstGroup(html, /<iframe[^>]+src="([^"]*player\.php\?[^"]+)"/i));
    var playerHtml = playerUrl ? safeFetchHtml(playerUrl, pageUrl) : html;
    var streamUrl =
        extractEmbeddedStreamFromHtml(playerHtml, playerUrl || pageUrl, PORNHOARDER_BASE) ||
        extractGenericStreamUrl(playerHtml);
    return createResolverItem("pornhoarder", pageUrl, title, streamUrl, [html, playerHtml], "PornHoarder-Player lieferte keinen direkten Stream.");
}

function extractHornySimpStream(pageUrl, title) {
    var html = fetchHtml(pageUrl, HORNYSIMP_BASE);
    var streamUrl =
        extractKernelDirectStream(html, pageUrl, HORNYSIMP_BASE) ||
        extractEmbeddedStreamFromHtml(html, pageUrl, HORNYSIMP_BASE) ||
        extractGenericStreamUrl(html);
    return createResolverItem("hornysimp", pageUrl, title, streamUrl, [html], "HornySimp-Detailseite enthielt keinen nativen Stream.");
}

function extractPornTrexStream(pageUrl, title) {
    var html = fetchHtml(pageUrl, PORNTREX_BASE);
    var streamUrl = extractPornTrexDownloadStream(html, pageUrl) ||
        extractEmbeddedStreamFromHtml(html, pageUrl, PORNTREX_BASE) ||
        extractGenericStreamUrl(html);
    return createResolverItem("porntrex", normalizePorntrexUrl(pageUrl), title, streamUrl, [html], "PornTrex-Detailseite enthielt keinen direkten MP4-Link.");
}

function resolvePerformerContext(args, provider) {
    var context = performerContextFromArgs(args);
    if (context.performerName || context.performerUrl || context.searchUrl) {
        if (!context.searchUrl) {
            context.searchUrl = buildProviderSearchUrl(provider, context.performerName);
        }
        return context;
    }

    var pageUrl = args && (args.pageUrl || args.url || "") || "";
    if (!pageUrl) {
        return context;
    }

    if (provider === "xvideos") {
        return resolveXVideosContext(pageUrl);
    }
    if (provider === "xnxx") {
        return resolveXNXXContext(pageUrl);
    }
    if (provider === "btbf") {
        return resolveBTBFContext(pageUrl);
    }
    if (provider === "camcaps") {
        return resolveCamCapsContext(pageUrl);
    }
    if (provider === "xmovies") {
        return resolveXMoviesContext(pageUrl);
    }
    if (provider === "sxyprn") {
        return resolveSxyPrnContext(pageUrl);
    }
    if (provider === "pornhoarder") {
        return resolvePornHoarderContext(pageUrl, args || {});
    }
    if (provider === "hornysimp") {
        return resolveHornySimpContext(pageUrl, args || {});
    }
    if (provider === "porntrex" || provider === "porntrex4k") {
        return resolvePornTrexContext(pageUrl, args || {});
    }
    if (provider === "hornyfap") {
        return resolveKernelContext(pageUrl, HORNYFAP_BASE, provider, args || {});
    }
    if (provider === "thothd") {
        return resolveKernelContext(pageUrl, THOTHD_BASE, provider, args || {});
    }
    if (provider === "erothots") {
        return parseEroThotsDetailContext(pageUrl);
    }
    if (provider === "pimpbunny") {
        return parsePimpBunnyDetailContext(pageUrl);
    }

    return context;
}

function resolveXVideosContext(pageUrl) {
    var html = fetchHtml(pageUrl, XVIDEOS_BASE);
    var performerUrl = normalizeUrl(
        XVIDEOS_BASE,
        extractFirstGroup(html, /<li class="model">[\s\S]*?<a href="([^"]+)/i) ||
            extractFirstGroup(html, /"video_models":\{"[^"]+":\{"name":"[^"]+","profile":"[^"]+","uri":"([^"]+)/i) ||
            extractFirstGroup(html, /<li class="main-uploader">[\s\S]*?<a href="([^"]+)/i) ||
            extractFirstGroup(html, /"uploader_url":"([^"]+)/i)
    );
    var performerName = decodeHtml(
        extractFirstGroup(html, /<li class="model">[\s\S]*?<span class="name">([^<]+)/i) ||
            extractFirstGroup(html, /"video_models":\{"[^"]+":\{"name":"([^"]+)/i) ||
            extractFirstGroup(html, /html5player\.setUploaderName\('([^']+)/i) ||
            extractFirstGroup(html, /"uploader":"([^"]+)/i)
    );
    var performerThumb = cleanupUrl(extractFirstGroup(html, /<meta property="og:image" content="([^"]+)/i));

    return {
        performerName: performerName,
        performerUrl: performerUrl,
        performerThumbnailUrl: performerThumb,
        searchUrl: performerUrl || buildXVideosSearchUrl(performerName)
    };
}

function resolveXNXXContext(pageUrl) {
    var html = fetchHtml(pageUrl, XNXX_BASE);
    var performerUrl = normalizeUrl(
        XNXX_BASE,
        extractFirstGroup(html, /<li class="model">[\s\S]*?<a href="([^"]+)/i) ||
            extractFirstGroup(html, /"video_models":\[\{"id":[\s\S]*?"u":"([^"]+)/i) ||
            extractFirstGroup(html, /"uploader_url":"([^"]+)/i)
    );
    var performerName = decodeHtml(
        extractFirstGroup(html, /<li class="model">[\s\S]*?<span class="name">([^<]+)/i) ||
            extractFirstGroup(html, /"video_models":\[\{"id":[\s\S]*?"n":"([^"]+)/i) ||
            extractFirstGroup(html, /html5player\.setUploaderName\('([^']+)/i) ||
            extractFirstGroup(html, /"uploader":"([^"]+)/i)
    );
    var performerThumb = cleanupUrl(extractFirstGroup(html, /<meta property="og:image" content="([^"]+)/i));

    return {
        performerName: performerName,
        performerUrl: performerUrl,
        performerThumbnailUrl: performerThumb,
        searchUrl: performerUrl || buildXNXXSearchUrl(performerName)
    };
}

function resolveBTBFContext(pageUrl) {
    var html = fetchHtml(pageUrl, BTBF_BASE);
    var performerUrl = extractBTBFPerformerUrl(html, pageUrl);
    var performerName = extractBTBFPerformerName(html, performerUrl, "");
    var performerThumb = extractBTBFPerformerThumbnail(html);

    return {
        performerName: performerName,
        performerUrl: performerUrl,
        performerThumbnailUrl: performerThumb,
        searchUrl: performerUrl || buildBTBFSearchUrl(performerName)
    };
}

function resolveCamCapsContext(pageUrl) {
    var html = fetchHtml(pageUrl, CAMCAPS_BASE);
    var title = decodeHtml(
        extractFirstGroup(html, /<meta property="og:title" content="([^"]+)"/i) ||
        extractFirstGroup(html, /<title>([^<]+)<\/title>/i)
    );
    var performerName = inferCamCapsPerformer(title, html);
    var performerThumb = cleanupUrl(extractFirstGroup(html, /<meta property="og:image" content="([^"]+)"/i));
    return {
        performerName: performerName,
        performerUrl: "",
        performerThumbnailUrl: performerThumb,
        searchUrl: buildCamCapsSearchUrl(performerName)
    };
}

function resolveXMoviesContext(pageUrl) {
    var html = fetchHtml(pageUrl, XMOVIES_BASE);
    var performerUrl = normalizeUrl(XMOVIES_BASE, extractFirstGroup(html, /<a href="(\/pornstar\/[^"]+)"/i));
    var performerName = decodeHtml(
        extractFirstGroup(html, /<a href="\/pornstar\/[^"]+"[^>]*>\s*([^<]+)\s*<\/a>/i) ||
        extractFirstGroup(html, /<title>([^<]+)<\/title>/i)
    );
    performerName = performerName.replace(/\s*\|\s*XMoviesForYou.*$/i, "");
    var performerThumb = cleanupUrl(extractFirstGroup(html, /<meta property="og:image" content="([^"]+)"/i));
    return {
        performerName: performerName,
        performerUrl: performerUrl,
        performerThumbnailUrl: performerThumb,
        searchUrl: performerUrl || buildXMoviesSearchUrl(performerName)
    };
}

function resolveSxyPrnContext(pageUrl) {
    var html = fetchHtml(pageUrl, SXYPRN_BASE);
    var performerUrl = normalizeUrl(SXYPRN_BASE, extractFirstGroup(html, /<a class='ps_link[^']*'[^>]+href='([^']+)'/i));
    var performerName = decodeHtml(
        extractFirstGroup(html, /<a class='ps_link[^']*'[^>]+data-subkey='([^']+)'/i) ||
        extractFirstGroup(html, /<title>([^<]+)<\/title>/i)
    );
    performerName = performerName.replace(/\s+video.*$/i, "").replace(/\s+SexyPorn.*$/i, "");
    var performerThumb = ensureAbsoluteMediaUrl(cleanupUrl(extractFirstGroup(html, /data-src='([^']+)'/i)));
    return {
        performerName: performerName,
        performerUrl: performerUrl,
        performerThumbnailUrl: performerThumb,
        searchUrl: performerUrl || buildSxyPrnSearchUrl(performerName)
    };
}

function resolvePornHoarderContext(pageUrl, args) {
    var context = performerContextFromArgs(args);
    if (context.performerName || context.performerUrl || context.searchUrl) {
        if (!context.searchUrl) {
            context.searchUrl = context.performerUrl || buildPornHoarderSearchUrl(context.performerName);
        }
        return context;
    }
    var html = fetchHtml(pageUrl, PORNHOARDER_BASE);
    var performerUrl = normalizeUrl(PORNHOARDER_BASE, extractFirstGroup(html, /<a href="(\/porn-star\/[^"]+\/)"/i));
    var searchQuery = decodeHtml(extractFirstGroup(html, /<a href="\/search\/\?search=([^"]+)">Search<\/a>/i));
    var performerName = decodeHtml(searchQuery || extractFirstGroup(html, /<title>([^<]+)<\/title>/i)).replace(/\s*\|\s*PornHoarder.*$/i, "");
    var performerThumb = cleanupUrl(
        extractFirstGroup(html, /class="user-avatar-image[^"]*" data-src="([^"]+)"/i) ||
        extractFirstGroup(html, /<meta property="og:image" content="([^"]+)"/i)
    );
    return {
        performerName: performerName,
        performerUrl: performerUrl,
        performerThumbnailUrl: performerThumb,
        searchUrl: performerUrl || buildPornHoarderSearchUrl(performerName)
    };
}

function resolveHornySimpContext(pageUrl, args) {
    var context = performerContextFromArgs(args);
    if (context.performerName || context.performerUrl || context.searchUrl) {
        if (!context.searchUrl) {
            context.searchUrl = context.performerUrl || buildHornySimpSearchUrl(context.performerName);
        }
        return context;
    }
    var html = fetchHtml(pageUrl, HORNYSIMP_BASE);
    var performerUrl = cleanupUrl(
        extractFirstGroup(html, /<h6[^>]*>\s*<a href="(https?:\/\/(?:hornysimp|hornyfanz)\.com\/[^"]+\/)">/i) ||
        extractFirstGroup(html, /<a href="(https?:\/\/(?:hornysimp|hornyfanz)\.com\/[^"]+\/)">\s*<img[^>]+/i)
    );
    var performerName = decodeHtml(
        extractFirstGroup(html, /<title>([^<]+)<\/title>/i)
    ).replace(/\s*-\s*HornySimp.*$/i, "");
    var performerThumb = cleanupUrl(extractFirstGroup(html, /<meta property="og:image" content="([^"]+)"/i));
    return {
        performerName: performerName,
        performerUrl: performerUrl,
        performerThumbnailUrl: performerThumb,
        searchUrl: performerUrl || buildHornySimpSearchUrl(performerName)
    };
}

function resolvePornTrexContext(pageUrl, args) {
    var context = performerContextFromArgs(args);
    if (context.performerName || context.performerUrl || context.searchUrl) {
        if (!context.searchUrl) {
            context.searchUrl = context.performerUrl || buildPornTrexSearchUrl(context.performerName);
        }
        return context;
    }
    var html = fetchHtml(pageUrl, PORNTREX_BASE);
    var modelsBlock = extractFirstGroup(html, /<span class="title-item">Models:<\/span>[\s\S]*?<div class="items-holder">([\s\S]*?)<\/div>/i);
    var performerUrl = normalizePorntrexUrl(
        extractFirstGroup(modelsBlock, /<a href="(https?:\/\/www\.porntrex\.(?:tv|com)\/models\/[^"]+\/)"/i)
    );
    var performerName = decodeHtml(
        extractFirstGroup(modelsBlock, /<a href="https?:\/\/www\.porntrex\.(?:tv|com)\/models\/[^"]+\/"><i[^>]*><\/i>\s*([^<]+)<\/a>/i)
    );
    var performerThumb = ensureAbsoluteMediaUrl(cleanupUrl(extractFirstGroup(html, /og:image" content="([^"]+)"/i)));
    return {
        performerName: performerName,
        performerUrl: performerUrl,
        performerThumbnailUrl: performerThumb,
        searchUrl: performerUrl || buildPornTrexSearchUrl(performerName)
    };
}

function performerContextFromArgs(args) {
    if (!args) {
        return {
            performerName: "",
            performerUrl: "",
            performerThumbnailUrl: "",
            searchUrl: ""
        };
    }

    return {
        performerName: String(
            args.performerName || args.actorName || args.modelName || args.uploaderName || args.profileName || ""
        ),
        performerUrl: String(
            args.performerUrl || args.actorUrl || args.modelUrl || args.profileUrl || args.uploaderUrl || ""
        ),
        performerThumbnailUrl: String(
            args.performerThumbnailUrl || args.actorThumbnailUrl || args.modelThumbnailUrl || args.profileThumbnailUrl || ""
        ),
        searchUrl: String(args.searchUrl || args.fallbackSearchUrl || "")
    };
}

function buildProviderSearchUrl(provider, performerName) {
    if (provider === "xvideos") {
        return buildXVideosSearchUrl(performerName);
    }
    if (provider === "xnxx") {
        return buildXNXXSearchUrl(performerName);
    }
    if (provider === "btbf") {
        return buildBTBFSearchUrl(performerName);
    }
    if (provider === "camcaps") {
        return buildCamCapsSearchUrl(performerName);
    }
    if (provider === "xmovies") {
        return buildXMoviesSearchUrl(performerName);
    }
    if (provider === "sxyprn") {
        return buildSxyPrnSearchUrl(performerName);
    }
    if (provider === "pornhoarder") {
        return buildPornHoarderSearchUrl(performerName);
    }
    if (provider === "hornysimp") {
        return buildHornySimpSearchUrl(performerName);
    }
    if (provider === "porntrex" || provider === "porntrex4k") {
        return buildPornTrexSearchUrl(performerName);
    }
    if (provider === "hornyfap") {
        return buildHornyFapSearchUrl(performerName);
    }
    if (provider === "thothd") {
        return buildThotHDSearchUrl(performerName);
    }
    if (provider === "erothots") {
        return buildEroThotsSearchUrl(performerName);
    }
    if (provider === "pimpbunny") {
        return buildPimpBunnySearchUrl(performerName);
    }
    return "";
}

function buildXVideosSearchUrl(performerName) {
    return performerName ? XVIDEOS_BASE + "?k=" + encodeURIComponent(String(performerName)) : "";
}

function buildXNXXSearchUrl(performerName) {
    return performerName ? XNXX_BASE + "search/" + encodeURIComponent(String(performerName)) : "";
}

function buildBTBFSearchUrl(performerName) {
    return performerName ? BTBF_BASE + "suche/ergebnisse?search=" + encodeURIComponent(String(performerName)) : "";
}

function buildCamCapsSearchUrl(performerName) {
    return performerName ? CAMCAPS_BASE + "search/videos/" + encodeURIComponent(String(performerName)) : "";
}

function buildXMoviesSearchUrl(performerName) {
    return performerName ? XMOVIES_BASE + "search?q=" + encodeURIComponent(String(performerName)) : "";
}

function buildSxyPrnSearchUrl(performerName) {
    if (!performerName) {
        return "";
    }
    return SXYPRN_BASE + "Search" + slugifySegment(String(performerName), "-") + ".html";
}

function buildPornHoarderSearchUrl(performerName) {
    return performerName ? PORNHOARDER_BASE + "search/?search=" + encodeURIComponent(String(performerName)) : "";
}

function buildHornySimpSearchUrl(performerName) {
    return performerName ? HORNYSIMP_BASE + "?s=" + encodeURIComponent(String(performerName)) : "";
}

function buildPornTrexSearchUrl(performerName) {
    return performerName ? PORNTREX_BASE + "search/?q=" + encodeURIComponent(String(performerName)) : "";
}

function buildHornyFapSearchUrl(performerName) {
    return performerName ? HORNYFAP_BASE + "search/" + encodeURIComponent(String(performerName)) + "/" : "";
}

function buildThotHDSearchUrl(performerName) {
    return performerName ? THOTHD_BASE + "search/" + encodeURIComponent(String(performerName)) + "/" : "";
}

function buildEroThotsSearchUrl(performerName) {
    return performerName ? EROTHOTS_BASE + "videos/" + encodeURIComponent(String(performerName)) : "";
}

function buildPimpBunnySearchUrl(performerName) {
    return performerName ? PIMPBUNNY_SEARCH_URL + "?q=" + encodeURIComponent(String(performerName)) : "";
}

function safeFetchHtml(url, referer) {
    try {
        return fetchHtml(url, referer);
    } catch (error) {
        if (typeof _log === "function") {
            _log("safeFetchHtml fehlgeschlagen: " + String(url || "").substring(0, 120) + " — " + String(error.message || error).substring(0, 200));
        }
        return "";
    }
}

function fetchHtml(url, referer) {
    var cacheKey = buildHtmlCacheKey(url, referer);
    if (Object.prototype.hasOwnProperty.call(HTML_CACHE, cacheKey)) {
        return HTML_CACHE[cacheKey];
    }
    var headers = defaultHeaders(referer);
    var html = String(httpGet(url, headers) || "");
    if (shouldCacheHtml(url, html)) {
        storeHtmlCache(cacheKey, html);
    }
    return html;
}

function fetchHtmlPost(url, body, extraHeaders, referer) {
    var headers = defaultHeaders(referer);
    var key;
    for (key in extraHeaders) {
        if (Object.prototype.hasOwnProperty.call(extraHeaders, key)) {
            headers[key] = extraHeaders[key];
        }
    }
    return String(httpPost(url, body == null ? "" : String(body), headers) || "");
}

function defaultHeaders(referer) {
    var headers = {
        "User-Agent": USER_AGENT,
        "Accept-Language": "de-DE,de;q=0.9,en-US;q=0.8,en;q=0.7"
    };
    if (referer) {
        headers["Referer"] = referer;
    }
    return headers;
}

function buildHtmlCacheKey(url, referer) {
    return String(url || "") + "|" + String(referer || "");
}

function storeHtmlCache(cacheKey, html) {
    if (!cacheKey) {
        return;
    }
    HTML_CACHE[cacheKey] = html;
    HTML_CACHE_KEYS.push(cacheKey);
    while (HTML_CACHE_KEYS.length > HTML_CACHE_LIMIT) {
        var oldest = HTML_CACHE_KEYS.shift();
        delete HTML_CACHE[oldest];
    }
}

function shouldCacheHtml(url, html) {
    var lowerUrl = String(url || "").toLowerCase();
    if (!html || html.length > HTML_CACHE_MAX_LENGTH) {
        return false;
    }
    return !(
        lowerUrl.indexOf("streamtape") >= 0 ||
        lowerUrl.indexOf("mixdrop") >= 0 ||
        lowerUrl.indexOf("m1xdrop") >= 0 ||
        lowerUrl.indexOf("dood") >= 0 ||
        lowerUrl.indexOf("myvidplay") >= 0 ||
        lowerUrl.indexOf("netu") >= 0 ||
        lowerUrl.indexOf("waaw") >= 0 ||
        lowerUrl.indexOf("hqq") >= 0 ||
        lowerUrl.indexOf("voe") >= 0 ||
        lowerUrl.indexOf("ok.ru") >= 0 ||
        lowerUrl.indexOf("mp4upload") >= 0 ||
        lowerUrl.indexOf("uqload") >= 0 ||
        lowerUrl.indexOf("streamwish") >= 0 ||
        lowerUrl.indexOf("filemoon") >= 0 ||
        lowerUrl.indexOf("vidhide") >= 0 ||
        lowerUrl.indexOf("streamhide") >= 0 ||
        lowerUrl.indexOf("upstream") >= 0 ||
        lowerUrl.indexOf("streamhub") >= 0 ||
        lowerUrl.indexOf("vidoza") >= 0 ||
        lowerUrl.indexOf("vidguard") >= 0 ||
        lowerUrl.indexOf("filelions") >= 0 ||
        lowerUrl.indexOf("luluvdo") >= 0 ||
        lowerUrl.indexOf("lulustream") >= 0 ||
        lowerUrl.indexOf("vtube") >= 0 ||
        lowerUrl.indexOf("pass_md5") >= 0 ||
        lowerUrl.indexOf("embed") >= 0 ||
        lowerUrl.indexOf("iframe") >= 0
    );
}

function categoryItem(id, title, url, thumbnailUrl) {
    return {
        id: id,
        title: title,
        url: url,
        thumbnailUrl: thumbnailUrl || ""
    };
}

function playableItem(id, title, extras, thumb, description) {
    return {
        id: id,
        title: title,
        description: description || "",
        thumbnailUrl: thumb || "",
        streamUrl: "",
        type: "video",
        isPlayable: true,
        extras: extras || {}
    };
}

function playableItemWithBackdrop(id, title, extras, thumb, description, backdropUrl) {
    return {
        id: id,
        title: title,
        description: description || "",
        thumbnailUrl: thumb || "",
        backdropUrl: backdropUrl || thumb || "",
        streamUrl: "",
        type: "video",
        isPlayable: true,
        extras: extras || {}
    };
}

function folderItem(id, title, extras, thumb, description) {
    return {
        id: id,
        title: title,
        description: description || "",
        thumbnailUrl: thumb || "",
        type: "folder",
        isPlayable: false,
        extras: extras || {}
    };
}

function performerFolderItem(provider, performerName, performerUrl, thumbnailUrl, searchUrl, description) {
    return folderItem(
        safeId(provider + "_performer_" + (performerUrl || performerName)),
        performerName || "Profil",
        {
            provider: provider,
            section: inferPerformerSection(provider, performerUrl, searchUrl),
            url: performerUrl || searchUrl,
            pageUrl: performerUrl || searchUrl,
            performerName: performerName,
            performerUrl: performerUrl,
            profileUrl: performerUrl,
            modelUrl: performerUrl,
            performerThumbnailUrl: thumbnailUrl || "",
            searchUrl: searchUrl || performerUrl || "",
            fallbackSearchUrl: searchUrl || performerUrl || ""
        },
        thumbnailUrl || "",
        description || "Profil oeffnen"
    );
}

function externalVideoItem(provider, pageUrl, title, thumb, description, extraContext) {
    var extras = copyExtras(extraContext);
    extras.provider = provider;
    extras.section = "detail";
    extras.url = pageUrl;
    extras.pageUrl = pageUrl;
    return folderItem(
        safeId(provider + "_detail_" + pageUrl),
        title,
        extras,
        thumb || "",
        description || "Detailansicht"
    );
}

function resolvablePlayableItem(provider, pageUrl, title, thumb, description, extraContext) {
    var extras = copyExtras(extraContext);
    extras.provider = provider;
    extras.section = "detail";
    extras.url = pageUrl;
    extras.pageUrl = pageUrl;
    return playableItemWithBackdrop(
        safeId(provider + "_play_" + pageUrl),
        title,
        extras,
        thumb || "",
        description || "Video abspielen",
        thumb || ""
    );
}

function createResolverItem(provider, pageUrl, title, streamUrl, htmlSources, reason) {
    var hosters = detectKnownHostersInHtml((htmlSources || []).join("\n"));
    var diagnostics = reason || "Kein direkter Stream erkannt.";
    if (hosters.length > 0) {
        diagnostics += " Hoster: " + hosters.join(", ");
    } else {
        diagnostics += " Keine bekannten Hoster erkannt.";
    }
    return {
        id: safeId(provider + "_stream_" + pageUrl),
        title: title,
        description: streamUrl ? "" : "Resolver: " + diagnostics,
        streamUrl: cleanupUrl(streamUrl),
        type: "video",
        isPlayable: true,
        extras: {
            provider: provider,
            pageUrl: pageUrl,
            resolverError: streamUrl ? "" : diagnostics,
            resolverHosters: hosters.join(", ")
        }
    };
}

function buildDetailItems(provider, title, pageUrl, thumb, context) {
    var items = [];
    var description = "Direkter Stream ist fuer diese Quelle noch nicht nativ aufgeloest.";
    if (context.performerUrl || context.searchUrl) {
        items.push(
            performerFolderItem(
                provider,
                context.performerName || title,
                context.performerUrl,
                context.performerThumbnailUrl || thumb || "",
                context.searchUrl,
                description
            )
        );
    } else if (context.performerName) {
        items.push(
            performerFolderItem(
                provider,
                context.performerName,
                "",
                context.performerThumbnailUrl || thumb || "",
                buildProviderSearchUrl(provider, context.performerName),
                description
            )
        );
    }
    return { categories: [], items: items };
}

function buildPlayableDetailItems(provider, title, pageUrl, thumb, context) {
    var items = [
        resolvablePlayableItem(
            provider,
            pageUrl,
            title,
            thumb || context.performerThumbnailUrl || "",
            "Video direkt abspielen",
            context
        )
    ];
    var detailItems = buildDetailItems(provider, title, pageUrl, thumb, context).items;
    return { categories: [], items: items.concat(detailItems) };
}

function buildHosterSelectionDetailItems(provider, title, pageUrl, thumb, context, hosters, directStream, directLabel) {
    var items = [];
    var list = hosters || [];
    var seen = {};
    var index;

    if (directStream) {
        items.push(
            playableItemWithBackdrop(
                safeId(provider + "_direct_" + pageUrl),
                directLabel || "Direkt abspielen",
                copyExtras(context),
                thumb || context.performerThumbnailUrl || "",
                "Direkter Stream",
                thumb || context.performerThumbnailUrl || ""
            )
        );
        items[0].extras.provider = provider;
        items[0].extras.pageUrl = pageUrl;
        items[0].extras.streamUrl = directStream;
    }

    for (index = 0; index < list.length; index += 1) {
        var hoster = list[index];
        var hosterUrl = cleanupUrl(hoster && hoster.url);
        if (!hosterUrl || seen[hosterUrl]) {
            continue;
        }
        seen[hosterUrl] = true;
        items.push(
            hosterSelectionItem(
                provider,
                title,
                pageUrl,
                thumb || context.performerThumbnailUrl || "",
                context,
                hosterUrl,
                hoster && hoster.name
            )
        );
    }

    if (items.length === 0) {
        items.push(
            resolvablePlayableItem(
                provider,
                pageUrl,
                title,
                thumb || context.performerThumbnailUrl || "",
                "Automatische Stream-Aufloesung",
                context
            )
        );
    }

    return { categories: [], items: items.concat(buildDetailItems(provider, title, pageUrl, thumb, context).items) };
}

function hosterSelectionItem(provider, title, pageUrl, thumb, context, hosterUrl, hosterName) {
    var extras = copyExtras(context);
    extras.provider = provider;
    extras.pageUrl = pageUrl;
    extras.hosterUrl = hosterUrl;
    extras.referer = pageUrl;
    return playableItemWithBackdrop(
        safeId(provider + "_hoster_" + hosterUrl),
        (hosterName || detectKnownHosterName(hosterUrl) || "Hoster") + " oeffnen",
        extras,
        thumb || "",
        "Hoster-Auswahl",
        thumb || ""
    );
}

function resolveSelectedHosterItem(provider, hosterUrl, title, referer) {
    var streamUrl = resolveKnownHosterStream(hosterUrl, referer || hosterUrl);
    return createResolverItem(provider, hosterUrl, title, streamUrl, [hosterUrl], "Der ausgewaehlte Hoster lieferte keinen Stream.");
}

function collectKnownHosterCandidates(html, referer, base) {
    var regex = /(?:href|src|data-src|data-href|data-url)=["']([^"'<>]+)["']/gi;
    var items = [];
    var seen = {};
    var match;
    while ((match = regex.exec(html || "")) !== null) {
        var candidateUrl = normalizeUrl(base || referer || "", match[1]);
        if (!candidateUrl || !isKnownHosterReference(candidateUrl) || seen[candidateUrl]) {
            continue;
        }
        seen[candidateUrl] = true;
        items.push({
            url: candidateUrl,
            name: detectKnownHosterName(candidateUrl)
        });
    }
    return items;
}

function detectKnownHosterName(url) {
    var cleanUrl = String(url || "").toLowerCase();
    if (cleanUrl.indexOf("streamtape") >= 0) return "StreamTape";
    if (cleanUrl.indexOf("mixdrop") >= 0 || cleanUrl.indexOf("m1xdrop") >= 0) return "MixDrop";
    if (cleanUrl.indexOf("dood") >= 0) return "DoodStream";
    if (cleanUrl.indexOf("myvidplay") >= 0) return "MyVidPlay";
    if (cleanUrl.indexOf("waaw") >= 0 || cleanUrl.indexOf("netu") >= 0 || cleanUrl.indexOf("hqq") >= 0) return "Netu/Waaw";
    if (cleanUrl.indexOf("voe") >= 0) return "VOE";
    if (cleanUrl.indexOf("ok.ru") >= 0 || cleanUrl.indexOf("okru") >= 0) return "OK.ru";
    if (cleanUrl.indexOf("mp4upload") >= 0) return "MP4Upload";
    if (cleanUrl.indexOf("uqload") >= 0) return "Uqload";
    if (cleanUrl.indexOf("hrnyvid") >= 0) return "HrnyVid";
    if (cleanUrl.indexOf("lulustream") >= 0) return "Lulustream";
    if (cleanUrl.indexOf("byseraguci") >= 0) return "Byseraguci";
    if (cleanUrl.indexOf("filemoon") >= 0) return "FileMoon";
    if (cleanUrl.indexOf("streamwish") >= 0) return "StreamWish";
    if (cleanUrl.indexOf("vidhide") >= 0) return "VidHide";
    if (cleanUrl.indexOf("streamhide") >= 0) return "StreamHide";
    if (cleanUrl.indexOf("upstream") >= 0) return "Upstream";
    if (cleanUrl.indexOf("streamhub") >= 0) return "StreamHub";
    if (cleanUrl.indexOf("vidoza") >= 0) return "Vidoza";
    if (cleanUrl.indexOf("vidara") >= 0) return "Vidara";
    if (cleanUrl.indexOf("luluvdo") >= 0 || cleanUrl.indexOf("luluvid") >= 0) return "LuluVid";
    if (cleanUrl.indexOf("vidguard") >= 0) return "VidGuard";
    if (cleanUrl.indexOf("zavastream") >= 0) return "ZavaStream";
    return "Hoster";
}

function copyExtras(extras) {
    var result = {};
    var key;
    if (!extras) {
        return result;
    }
    for (key in extras) {
        if (Object.prototype.hasOwnProperty.call(extras, key)) {
            result[key] = extras[key];
        }
    }
    return result;
}

function firstObjectValue(value) {
    var key;
    if (!value) {
        return "";
    }
    for (key in value) {
        if (Object.prototype.hasOwnProperty.call(value, key)) {
            return value[key];
        }
    }
    return "";
}

function buildSxyPrnStreamUrl(rawPath) {
    var decodedPath = String(rawPath || "").replace(/\\\//g, "/");
    if (!decodedPath) {
        return "";
    }
    if (/^https?:\/\//i.test(decodedPath)) {
        return cleanupUrl(decodedPath);
    }

    var parts = decodedPath.split("/");
    if (parts.length < 8) {
        return normalizeUrl(SXYPRN_BASE, decodedPath);
    }

    parts[1] += "8/" + sxyPrnToken(sxyPrnDigitSum(parts[6]), sxyPrnDigitSum(parts[7]));
    parts[5] = String(
        Math.max(
            0,
            parseInt(parts[5] || "0", 10) - sxyPrnDigitSum(parts[6]) - sxyPrnDigitSum(parts[7])
        )
    );

    return normalizeUrl(SXYPRN_BASE, parts.join("/"));
}

function extractSxyPrnDirectStreamUrl(html, pageUrl) {
    var encodedMap = extractFirstGroup(html, /class='vidsnfo'[^>]+data-vnfo='([^']+)'/i);
    var postId =
        extractFirstGroup(pageUrl, /\/post\/([^\/.?]+)\.html/i) ||
        extractFirstGroup(html, /data-postid='([^']+)'/i);

    if (encodedMap) {
        try {
            var parsedMap = JSON.parse(encodedMap);
            return buildSxyPrnStreamUrl(parsedMap[postId] || firstObjectValue(parsedMap));
        } catch (error) {
            return buildSxyPrnStreamUrl(
                extractFirstGroup(encodedMap, /"[^"]+"\s*:\s*"([^"]+)"/i)
            );
        }
    }
    return "";
}

function extractNextSxyPrnPageUrl(html, currentUrl) {
    // 1. Explizite next-Links im HTML
    var explicit =
        extractFirstGroup(html, /<link rel='next' href='([^']+)'/i) ||
        extractFirstGroup(html, /<link rel="next" href="([^"]+)"/i) ||
        extractFirstGroup(html, /<a[^>]+href='([^']+)'[^>]*>\s*Next Page\s*</i) ||
        extractFirstGroup(html, /<a[^>]+href="([^"]+)"[^>]*>\s*Next Page\s*</i) ||
        extractFirstGroup(html, /<a[^>]+class='[^']*next[^']*'[^>]+href='([^']+)'/i) ||
        extractFirstGroup(html, /<a[^>]+class="[^"]*next[^"]*"[^>]+href="([^"]+)"/i);
    if (explicit) {
        return normalizeUrl(SXYPRN_BASE, explicit);
    }

    // 2. SxyPrn nummerierte Seiten: /xxx/0.html → /xxx/1.html, /key/xxx.html?page=2 etc.
    var url = String(currentUrl || "");

    // Format: /searches/xxx/0.html → /searches/xxx/1.html
    var numberedMatch = url.match(/^(.*\/)(\d+)(\.html.*)$/i);
    if (numberedMatch) {
        var nextNum = parseInt(numberedMatch[2], 10) + 1;
        return normalizeUrl(SXYPRN_BASE, numberedMatch[1] + nextNum + numberedMatch[3]);
    }

    // Format: /Search-xxx.html → /Search-xxx/0.html (Erste Paginierungsseite)
    // Format: /blog.html → /blog/0.html
    // Format: /key-xxx.html (keine Zahl vor .html) → anhaengen /0.html
    var basePathMatch = url.match(/^(.*\/[A-Za-z][^\/]*?)\.html(.*)$/i);
    if (basePathMatch && basePathMatch[1].indexOf("/post/") < 0) {
        return normalizeUrl(SXYPRN_BASE, basePathMatch[1] + "/0.html");
    }

    // Startseite: sxyprn.com → sxyprn.com/blog/0.html
    if (url.indexOf(".html") < 0 || url === SXYPRN_HOME_URL || url === SXYPRN_BASE) {
        return normalizeUrl(SXYPRN_BASE, "/blog/0.html");
    }

    return "";
}

function parseSxyPrnPornstarLetters(html) {
    var items = [];
    var seen = {};
    var regex = /<a href='(\/pornstars\/[A-Z]\.html)'[^>]*>\s*<div class='ctrl_el[^']*'>\s*([A-Z])\s*<\/div>\s*<\/a>/gi;
    var match;
    while ((match = regex.exec(html || "")) !== null) {
        var pageUrl = normalizeUrl(SXYPRN_BASE, match[1]);
        if (!pageUrl || seen[pageUrl]) {
            continue;
        }
        seen[pageUrl] = true;
        items.push(
            folderItem(
                safeId("sxyprn_pornstars_letter_" + pageUrl),
                "Pornstars " + match[2],
                {
                    provider: "sxyprn",
                    section: "pornstars",
                    url: pageUrl
                },
                "",
                "Pornstars mit " + match[2] + " oeffnen."
            )
        );
    }
    return { categories: [], items: items };
}

function sxyPrnDigitSum(value) {
    var digits = String(value || "").replace(/[^0-9]/g, "");
    var sum = 0;
    var index;
    for (index = 0; index < digits.length; index += 1) {
        sum += parseInt(digits.charAt(index), 10);
    }
    return sum;
}

function sxyPrnToken(startSum, endSum) {
    return base64EncodeAscii(startSum + "-" + extractHost(SXYPRN_BASE) + "-" + endSum)
        .replace(/\+/g, "-")
        .replace(/\//g, "_")
        .replace(/=/g, ".");
}

function extractHost(url) {
    return String(url || "")
        .replace(/^https?:\/\//i, "")
        .replace(/\/.*$/, "")
        .toLowerCase();
}

function base64EncodeAscii(value) {
    var chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/";
    var input = String(value || "");
    var result = "";
    var index = 0;

    while (index < input.length) {
        var chr1 = input.charCodeAt(index++);
        var chr2 = index < input.length ? input.charCodeAt(index++) : NaN;
        var chr3 = index < input.length ? input.charCodeAt(index++) : NaN;

        var enc1 = chr1 >> 2;
        var enc2 = ((chr1 & 3) << 4) | (isNaN(chr2) ? 0 : (chr2 >> 4));
        var enc3 = isNaN(chr2) ? 64 : (((chr2 & 15) << 2) | (isNaN(chr3) ? 0 : (chr3 >> 6)));
        var enc4 = isNaN(chr3) ? 64 : (chr3 & 63);

        result += chars.charAt(enc1);
        result += chars.charAt(enc2);
        result += enc3 === 64 ? "=" : chars.charAt(enc3);
        result += enc4 === 64 ? "=" : chars.charAt(enc4);
    }

    return result;
}

function pushNextFolder(items, provider, nextUrl, description) {
    if (!nextUrl) {
        return;
    }
    items.push(
        folderItem(
            safeId(provider + "_next_" + nextUrl),
            "Naechste Seite",
            {
                provider: provider,
                section: "page",
                url: nextUrl
            },
            "",
            description || "Weitere Eintraege laden."
        )
    );
}

function looksLikeKernelVideoUrl(url, baseUrl) {
    var cleanBase = String(baseUrl || "").toLowerCase();
    var cleanUrl = stripQueryAndHash(url || "").toLowerCase();
    return cleanUrl.indexOf(cleanBase) >= 0 && cleanUrl.indexOf("/video/") >= 0;
}

function looksLikePimpBunnyVideoUrl(url) {
    return /https?:\/\/pimpbunny\.com\/(?:[a-z]{2}\/)?videos\/[^\/?#]+\/?$/i.test(stripQueryAndHash(url || ""));
}

function detectProvider(args) {
    if (!args) {
        return "";
    }
    if (args.provider) {
        return String(args.provider);
    }
    if (
        args.id === "xvideos" ||
        args.id === "xnxx" ||
        args.id === "btbf" ||
        args.id === "camcaps" ||
        args.id === "xmovies" ||
        args.id === "sxyprn" ||
        args.id === "pornhoarder" ||
        args.id === "hornysimp" ||
        args.id === "porntrex" ||
        args.id === "porntrex4k" ||
        args.id === "hornyfap" ||
        args.id === "thothd" ||
        args.id === "erothots" ||
        args.id === "pimpbunny"
    ) {
        return String(args.id);
    }

    var url = String(args.url || args.pageUrl || "");
    if (url.indexOf("xvideos.com") >= 0) return "xvideos";
    if (url.indexOf("xnxx.com") >= 0) return "xnxx";
    if (url.indexOf("borntobefuck.com") >= 0) return "btbf";
    if (url.indexOf("camcaps.tv") >= 0) return "camcaps";
    if (url.indexOf("xmoviesforyou.com") >= 0) return "xmovies";
    if (url.indexOf("sxyprn.com") >= 0) return "sxyprn";
    if (url.indexOf("pornhoarder.tv") >= 0) return "pornhoarder";
    if (url.indexOf("hornysimp.com") >= 0 || url.indexOf("hornyfanz.com") >= 0) return "hornysimp";
    if (url.indexOf("porntrex.tv") >= 0 || url.indexOf("porntrex.com") >= 0 || url.indexOf("ptx.cdntrex.com") >= 0) return "porntrex";
    if (url.indexOf("hornyfap.tv") >= 0) return "hornyfap";
    if (url.indexOf("thothd.com/de/") >= 0 || url.indexOf("thothd.com/") >= 0) return "thothd";
    if (url.indexOf("erothots.co") >= 0 || url.indexOf("erothots1.com") >= 0 || url.indexOf("erothots.com") >= 0) {
        return "erothots";
    }
    if (url.indexOf("pimpbunny.com") >= 0) return "pimpbunny";
    return "";
}

function buildBTBFPlayerUrl(pageUrl) {
    var cleanUrl = stripQueryAndHash(pageUrl).replace(/\/+$/, "");
    var videoId = extractFirstGroup(cleanUrl, /\/videos\/(\d+)(?:[-\/]|$)/i);
    if (videoId) {
        return BTBF_BASE + "videos/" + videoId + "/player?lang=de";
    }
    return cleanUrl + "/player?lang=de";
}

function inferBTBFSection(url) {
    var cleanUrl = stripQueryAndHash(url);
    if (cleanUrl.indexOf("/kategorien/") >= 0) {
        return "category";
    }
    if (isBTBFModelProfileUrl(cleanUrl)) {
        return "model_videos";
    }
    if (isBTBFModelsDirectoryUrl(cleanUrl)) {
        return "models";
    }
    return "page";
}

function isBTBFModelProfileUrl(url) {
    var cleanUrl = stripQueryAndHash(url || "").replace(/^https?:\/\/[^\/]+/i, "").replace(/\/+$/g, "");
    return /\/models\/[^\/?#]+$/i.test(cleanUrl);
}

function isBTBFModelsDirectoryUrl(url) {
    var cleanUrl = stripQueryAndHash(url || "").replace(/^https?:\/\/[^\/]+/i, "").replace(/\/+$/g, "");
    return cleanUrl === "/models";
}

function inferBTBFCountryName(url) {
    var slug = extractFirstGroup(stripQueryAndHash(url || ""), /\/kategorien\/([^\/?#]+)/i);
    var names = {
        usa: "USA",
        uk: "UK",
        sudkorea: "Suedkorea",
        "tschechische-republik": "Tschechische Republik",
        "dominikanische-republik": "Dominikanische Republik"
    };
    return names[slug] || titleCaseWords(slug.replace(/-/g, " "));
}

function storeBTBFCountry(target, url, name, thumbnailUrl, sourceSection) {
    var cleanUrl = stripQueryAndHash(url || "");
    if (!cleanUrl) {
        return;
    }
    var key = cleanUrl.toLowerCase();
    if (!target[key]) {
        target[key] = {
            url: cleanUrl,
            name: name || inferBTBFCountryName(cleanUrl),
            thumbnailUrl: thumbnailUrl || "",
            videosUrl: sourceSection === "videos" ? cleanUrl : "",
            modelsUrl: sourceSection === "models" ? cleanUrl : ""
        };
    }
    if (name) {
        target[key].name = name;
    }
    if (thumbnailUrl && !target[key].thumbnailUrl) {
        target[key].thumbnailUrl = thumbnailUrl;
    }
    if (sourceSection === "videos" && !target[key].videosUrl) {
        target[key].videosUrl = cleanUrl;
    }
    if (sourceSection === "models" && !target[key].modelsUrl) {
        target[key].modelsUrl = cleanUrl;
    }
    if (!target[key].videosUrl) {
        target[key].videosUrl = cleanUrl;
    }
    if (!target[key].modelsUrl) {
        target[key].modelsUrl = cleanUrl;
    }
}

function extractBTBFCountryEntries(html) {
    var entries = [];
    var seen = {};
    var blocks = collectMatchSlices(
        String(html || ""),
        /<(?:a|button|div)[^>]+class="[^"]*(?:flag_country_model|country|nationality|filter_nationality_models_(?:main|dropdown))[^"]*"/gi,
        1200
    );

    blocks.forEach(function (block) {
        var countryUrl = extractBTBFCountryUrl(block);
        var key = stripQueryAndHash(countryUrl || "").toLowerCase();
        if (!countryUrl || seen[key]) {
            return;
        }
        seen[key] = true;
        entries.push({
            url: countryUrl,
            name: extractBTBFCountryNameFromBlock(block, countryUrl),
            thumbnailUrl: extractBTBFCountryThumbnail(block)
        });
    });

    return entries;
}

function extractBTBFCountryUrl(block) {
    return normalizeUrl(
        BTBF_BASE,
        extractFirstGroup(block, /href="([^"]+\/kategorien\/[^"]+)"/i) ||
            extractFirstGroup(block, /href='([^']+\/kategorien\/[^']+)'/i) ||
            extractFirstGroup(block, /data-href="([^"]+\/kategorien\/[^"]+)"/i) ||
            extractFirstGroup(block, /data-href='([^']+\/kategorien\/[^']+)'/i) ||
            extractFirstGroup(block, /data-url="([^"]+\/kategorien\/[^"]+)"/i) ||
            extractFirstGroup(block, /data-url='([^']+\/kategorien\/[^']+)'/i) ||
            extractFirstGroup(block, /location(?:\.href)?\s*=\s*['"]([^'"]+\/kategorien\/[^'"]+)['"]/i)
    );
}

function extractBTBFCountryNameFromBlock(block, countryUrl) {
    return decodeHtml(
        extractFirstGroup(block, /<span[^>]+class="[^"]*filter-dropdown-text[^"]*"[^>]*>([\s\S]*?)<\/span>/i) ||
            extractFirstGroup(block, /<img[^>]+alt="([^"]+)"/i) ||
            extractFirstGroup(block, /<img[^>]+title="([^"]+)"/i) ||
            extractFirstGroup(block, /aria-label="([^"]+)"/i) ||
            extractFirstGroup(block, /title="([^"]+)"/i) ||
            stripTags(block)
    ) || inferBTBFCountryName(countryUrl);
}

function extractBTBFCountryThumbnail(block) {
    return cleanupUrl(
        extractFirstGroup(block, /<img[^>]+src="([^"]+)"/i) ||
            extractFirstGroup(block, /<img[^>]+data-src="([^"]+)"/i)
    );
}

function extractBTBFPerformerUrl(text, pageUrl) {
    var performerUrl = normalizeUrl(
        BTBF_BASE,
        extractFirstGroup(text, /<a[^>]+href="([^"]+\/models\/[^"]+)"[^>]*class="[^"]*(?:active-video-channel|active-video-featuring-txt|card-link|profil channel_avatar_video_card)[^"]*"/i) ||
            extractFirstGroup(text, /<a[^>]+href='([^']+\/models\/[^']+)'[^>]*class='[^']*(?:active-video-channel|active-video-featuring-txt|card-link|profil channel_avatar_video_card)[^']*'/i) ||
            extractFirstGroup(text, /<a[^>]+href="([^"]+\/models\/[^"]+)"/i) ||
            extractFirstGroup(text, /<a[^>]+href='([^']+\/models\/[^']+)'/i) ||
            extractFirstGroup(text, /<meta property="og:url" content="(https?:\/\/[^"]+\/models\/[^"]+)"/i)
    );
    if (!performerUrl && pageUrl && isBTBFModelProfileUrl(pageUrl)) {
        performerUrl = stripQueryAndHash(pageUrl);
    }
    return performerUrl;
}

function extractBTBFPerformerName(text, performerUrl, fallbackTitle) {
    var performerName = decodeHtml(
        extractFirstGroup(text, /<a[^>]+href="[^"]+\/models\/[^"]+"[^>]*class="[^"]*active-video-featuring-txt[^"]*"[^>]*>([^<]+)</i) ||
            extractFirstGroup(text, /<h3 class="card-title">([\s\S]*?)<\/h3>/i) ||
            extractFirstGroup(text, /<p class="video-channel[^"]*">\s*([^<]+)\s*<\/p>/i) ||
            extractFirstGroup(text, /<img[^>]+class="avatar"[^>]+alt="([^"]+?)\s+Borntobefuck"/i) ||
            extractFirstGroup(text, /<img[^>]+class="model-image"[^>]+alt="([^"]+?)\s+Borntobefuck"/i) ||
            extractFirstGroup(text, /<meta property="og:title" content="([^"]+)"/i) ||
            extractFirstGroup(text, /<title>([^<]+)<\/title>/i)
    );

    performerName = performerName
        .replace(/\s*[-|]\s*BornToBeFuck.*$/i, "")
        .replace(/\s+Borntobefuck.*$/i, "")
        .replace(/\s+\|\s*Videos?.*$/i, "")
        .replace(/\s+\|\s*Models?.*$/i, "")
        .replace(/\s+\|\s*Profil.*$/i, "");

    if (!performerName && performerUrl) {
        performerName = decodeURIComponent(
            extractFirstGroup(stripQueryAndHash(performerUrl), /\/models\/([^\/?#]+)/i).replace(/-/g, " ")
        );
    }
    if (!performerName && fallbackTitle) {
        performerName = normalizeWhitespace(fallbackTitle);
    }
    return normalizeWhitespace(performerName);
}

function extractBTBFPerformerThumbnail(text, fallbackThumbnail) {
    return cleanupUrl(
        extractFirstGroup(text, /<img[^>]+class="avatar"[^>]+src="([^"]+)"/i) ||
            extractFirstGroup(text, /<img[^>]+src="([^"]+)"[^>]+class="avatar"/i) ||
            extractFirstGroup(text, /<img[^>]+class="model-image"[^>]+src="([^"]+)"/i) ||
            extractFirstGroup(text, /<img[^>]+src="([^"]+)"[^>]+class="model-image"/i) ||
            extractFirstGroup(text, /<meta property="og:image" content="([^"]+)"/i) ||
            fallbackThumbnail ||
            ""
    );
}

function inferPerformerSection(provider, performerUrl, searchUrl) {
    var targetUrl = performerUrl || searchUrl || "";
    if (provider === "btbf" && isBTBFModelProfileUrl(targetUrl)) {
        return "model_videos";
    }
    if (provider === "camcaps" && targetUrl.indexOf("/video/") >= 0) {
        return "detail";
    }
    if ((provider === "porntrex" || provider === "porntrex4k") && isPornTrexModelProfileUrl(targetUrl)) {
        return "model_videos";
    }
    if ((provider === "hornyfap" || provider === "thothd") && targetUrl.indexOf("/models/") >= 0) {
        return "page";
    }
    if (provider === "pimpbunny" && targetUrl.indexOf("/onlyfans-creators/") >= 0) {
        return "page";
    }
    return "";
}

function filterSearchResults(result, query) {
    var items = (result && result.items) || [];
    var filtered = [];
    var fallbackFolders = [];
    var ranked = [];
    var seen = {};
    var index;

    for (index = 0; index < items.length; index += 1) {
        var item = items[index];
        var score = searchItemScore(item, query);
        if (score > 0) {
            ranked.push({ score: score, item: item, index: index });
        } else if (isSearchNavigationItem(item)) {
            fallbackFolders.push(item);
        }
    }

    ranked.sort(function (left, right) {
        if (right.score !== left.score) {
            return right.score - left.score;
        }
        return left.index - right.index;
    });

    ranked.forEach(function (entry) {
        var dedupeKey = buildSearchResultKey(entry.item);
        if (seen[dedupeKey]) {
            return;
        }
        seen[dedupeKey] = true;
        filtered.push(entry.item);
    });

    if (filtered.length > 0) {
        fallbackFolders.forEach(function (item) {
            filtered.push(item);
        });
    }

    return {
        categories: (result && result.categories) || [],
        items: filtered
    };
}

function searchItemScore(item, query) {
    if (!item || isSearchNavigationItem(item)) {
        return 0;
    }

    var queryTokens = tokenizeSearchQuery(query);
    if (queryTokens.length === 0) {
        return 0;
    }

    var titleText = normalizeSearchText(item.title);
    var performerText = normalizeSearchText([
        item.extras && item.extras.performerName,
        item.extras && item.extras.actorName,
        item.extras && item.extras.modelName,
        item.extras && item.extras.profileName,
        item.extras && item.extras.uploaderName,
        item.extras && item.extras.channelName
    ].join(" "));
    var categoryText = normalizeSearchText([
        item.extras && item.extras.categoryName,
        item.extras && item.extras.countryName,
        item.extras && item.extras.rank,
        item.extras && item.extras.studioName,
        item.extras && item.extras.siteName
    ].join(" "));
    var metaText = normalizeSearchText([
        item.description,
        performerText,
        categoryText,
        item.extras && item.extras.performerUrl,
        item.extras && item.extras.searchUrl,
        item.extras && item.extras.url,
        item.extras && item.extras.pageUrl
    ].join(" "));
    var queryText = normalizeSearchText(query);
    var score = 0;
    var matchedTokens = 0;
    var matchedTitleTokens = 0;
    var matchedPerformerTokens = 0;
    var tokenIndex;
    var missingImportantTokens = 0;

    if (!metaText && !titleText) {
        return 0;
    }
    if (titleText === queryText) {
        score += 260;
    } else if (performerText === queryText) {
        score += 240;
    } else if (titleText.indexOf(queryText) === 0) {
        score += 190;
    } else if (titleText.indexOf(queryText) >= 0) {
        score += 150;
    } else if (performerText.indexOf(queryText) >= 0) {
        score += 130;
    } else if (metaText.indexOf(queryText) >= 0) {
        score += 80;
    }

    for (tokenIndex = 0; tokenIndex < queryTokens.length; tokenIndex += 1) {
        var token = queryTokens[tokenIndex];
        if (!token) {
            continue;
        }
        if (titleText.indexOf(token) >= 0) {
            score += 60;
            matchedTokens += 1;
            matchedTitleTokens += 1;
        } else if (performerText.indexOf(token) >= 0) {
            score += 52;
            matchedTokens += 1;
            matchedPerformerTokens += 1;
        } else if (categoryText.indexOf(token) >= 0) {
            score += 28;
            matchedTokens += 1;
        } else if (metaText.indexOf(token) >= 0) {
            score += 18;
            matchedTokens += 1;
        } else if (token.length >= 3) {
            missingImportantTokens += 1;
        }
    }

    if (matchedTokens === 0) {
        return 0;
    }
    if (queryTokens.length > 1 && missingImportantTokens > 0 && titleText.indexOf(queryText) < 0 && performerText.indexOf(queryText) < 0) {
        return 0;
    }
    if (matchedTokens === queryTokens.length) {
        score += 60;
    }
    if (matchedTitleTokens === queryTokens.length) {
        score += 50;
    }
    if (matchedPerformerTokens === queryTokens.length) {
        score += 45;
    }
    if (titleText.indexOf(queryText) >= 0 && performerText.indexOf(queryText) >= 0) {
        score += 30;
    }

    return score > 0 ? score : 0;
}

function buildSearchResultKey(item) {
    var url =
        item && item.extras && (item.extras.pageUrl || item.extras.url || item.extras.performerUrl) ||
        item && item.streamUrl ||
        "";
    var title = normalizeSearchText(item && item.title);
    return String(url || title || item && item.id || "");
}

function mergeUniqueAddonItems(target, source, seen) {
    var index;
    for (index = 0; index < (source || []).length; index += 1) {
        var item = source[index];
        var key = buildSearchResultKey(item);
        if (!key || seen[key]) {
            continue;
        }
        seen[key] = true;
        target.push(item);
    }
}

function isSearchNavigationItem(item) {
    if (!item || !item.extras) {
        return false;
    }
    return item.extras.section === "search" || /naechste seite/i.test(String(item.title || ""));
}

function tokenizeSearchQuery(query) {
    var normalized = normalizeSearchText(query);
    if (!normalized) {
        return [];
    }
    return normalized.split(" ").filter(function (token) {
        return token.length > 0;
    });
}

function normalizeSearchText(value) {
    return normalizeWhitespace(decodeHtml(value || ""))
        .toLowerCase()
        .replace(/[\u00e4]/g, "ae")
        .replace(/[\u00f6]/g, "oe")
        .replace(/[\u00fc]/g, "ue")
        .replace(/[\u00df]/g, "ss")
        .replace(/[\u00e0\u00e1\u00e2\u00e3\u0101]/g, "a")
        .replace(/[\u00e8\u00e9\u00ea\u00eb\u0113]/g, "e")
        .replace(/[\u00ec\u00ed\u00ee\u00ef\u012b]/g, "i")
        .replace(/[\u00f2\u00f3\u00f4\u00f5\u014d]/g, "o")
        .replace(/[\u00f9\u00fa\u00fb\u016b]/g, "u")
        .replace(/[^a-z0-9]+/g, " ")
        .replace(/\s+/g, " ")
        .replace(/^\s+|\s+$/g, "");
}

function extractBTBFPlayerUrl(pageHtml, pageUrl) {
    var iframeUrl = normalizeUrl(
        BTBF_BASE,
        extractFirstGroup(pageHtml || "", /<iframe[^>]+src="([^"]+\/player\?[^"]+)"/i)
    );
    if (iframeUrl) {
        return iframeUrl;
    }
    if (String(pageUrl || "").indexOf("/player?") >= 0) {
        return String(pageUrl);
    }
    return "";
}

function extractBTBFStreamUrl(html) {
    return (
        extractFirstGroup(html || "", /data-hls-url="([^"]+)/i) ||
        extractFirstGroup(html || "", /data-hls-url='([^']+)/i) ||
        extractFirstGroup(html || "", /["']contentUrl["']\s*:\s*["']([^"']+\.(?:m3u8|mp4)[^"']*)["']/i) ||
        extractFirstGroup(html || "", /["']streamUrl["']\s*:\s*["']([^"']+\.(?:m3u8|mp4)[^"']*)["']/i) ||
        extractFirstGroup(html || "", /<source[^>]+src="([^"]+\.m3u8[^"]*)"/i) ||
        extractFirstGroup(html || "", /src:\s*"([^"]+\.m3u8[^"]*)"/i) ||
        extractFirstGroup(html || "", /<source[^>]+src="([^"]+\.mp4[^"]*)"/i) ||
        extractFirstGroup(html || "", /data-src="([^"]+\.mp4[^"]*)"/i)
    );
}

function formatBTBFPerformerRankDescription(rank, countryName) {
    var cleanRank = normalizeWhitespace(rank);
    if (!cleanRank && !countryName) {
        return "BornToBeFuck-Model";
    }
    if (!cleanRank) {
        return "Top Model aus " + countryName;
    }
    if (!countryName) {
        return "Rank " + cleanRank;
    }
    return "Rank " + cleanRank + " in " + countryName;
}

function inferCamCapsPerformer(title, html) {
    var normalizedTitle = normalizeWhitespace(title || "");
    if (normalizedTitle.indexOf(" - ") > 0) {
        return normalizeWhitespace(normalizedTitle.split(" - ")[0]);
    }
    var tag = decodeHtml(extractFirstGroup(html || "", /<meta property="video:tag" content="([^"]+)"/i));
    return normalizeWhitespace(tag);
}

function looksLikeXMoviesDetail(url) {
    var cleanUrl = stripQueryAndHash(url || "").replace(/^https?:\/\/[^\/]+/i, "");
    return cleanUrl.length > 1 && cleanUrl.indexOf("/search") !== 0 && cleanUrl.indexOf("/pornstar/") !== 0;
}

function looksLikeHornySimpDetail(url) {
    var cleanUrl = stripQueryAndHash(url || "").toLowerCase();
    return cleanUrl.indexOf("hornysimp.com/") >= 0 &&
        cleanUrl.indexOf("/leaked-clips") < 0 &&
        cleanUrl.indexOf("/hd-porns") < 0 &&
        cleanUrl.indexOf("/jav") < 0 &&
        cleanUrl.indexOf("/models") < 0 &&
        !/https?:\/\/hornysimp\.com\/?$/.test(cleanUrl);
}

function extractXMoviesDownloadStream(html, referer) {
    var regex = /<a[^>]+href="([^"]+)"[^>]*>\s*(?:[^<]*?(?:streamtape|mixdrop|m1xdrop|dood|myvidplay|netu|waaw|hqq|voe|streamwish|filemoon|uqload|mp4upload|ok\.ru|okru|vidhide|xdrop|stream))[\s\S]*?<\/a>/gi;
    var match;
    var tried = 0;
    while ((match = regex.exec(html || "")) !== null) {
        if (tried >= 3) break;
        tried++;
        var hosterUrl = normalizeUrl(referer || XMOVIES_BASE, match[1]);
        var streamUrl = resolveKnownHosterStream(hosterUrl, referer);
        if (streamUrl) {
            return streamUrl;
        }
    }
    return "";
}

function extractEmbeddedStreamFromHtml(html, referer, base) {
    var iframeRegex = /<iframe[^>]+src="([^"]+)"/gi;
    var match;
    while ((match = iframeRegex.exec(html || "")) !== null) {
        var iframeUrl = normalizeUrl(base || referer || "", match[1]);
        var streamUrl = resolveKnownHosterStream(iframeUrl, referer);
        if (streamUrl) {
            return streamUrl;
        }
    }
    return extractLinkedHosterStream(html, referer, base);
}

function extractLinkedHosterStream(html, referer, base) {
    var regex = /(?:href|src|data-src|data-href)=["']([^"'<>]+)["']/gi;
    var match;
    var tried = 0;
    var seen = {};
    while ((match = regex.exec(html || "")) !== null) {
        var candidateUrl = normalizeUrl(base || referer || "", match[1]);
        if (!isKnownHosterReference(candidateUrl) || seen[candidateUrl]) {
            continue;
        }
        seen[candidateUrl] = true;
        if (tried >= 3) {
            break;
        }
        tried++;
        var streamUrl = resolveKnownHosterStream(candidateUrl, referer || base || candidateUrl);
        if (streamUrl) {
            return streamUrl;
        }
    }
    return "";
}

function resolveKnownHosterStream(url, referer) {
    var cleanUrl = normalizeKnownHosterUrl(url);
    if (!cleanUrl) {
        return "";
    }
    if (cleanUrl.indexOf("streamtape.com") >= 0) {
        return extractStreamTapeStream(cleanUrl, referer);
    }
    if (
        cleanUrl.indexOf("mixdrop") >= 0 ||
        cleanUrl.indexOf("m1xdrop") >= 0 ||
        cleanUrl.indexOf("mxcontent.net") >= 0
    ) {
        return extractMixDropStream(cleanUrl, referer);
    }
    if (
        cleanUrl.indexOf("dood") >= 0 ||
        cleanUrl.indexOf("myvidplay.com") >= 0
    ) {
        return extractDoodStream(cleanUrl, referer);
    }
    if (
        cleanUrl.indexOf("waaw.") >= 0 ||
        cleanUrl.indexOf("netu.") >= 0 ||
        cleanUrl.indexOf("hqq.") >= 0
    ) {
        return extractNetuStream(cleanUrl, referer);
    }
    if (
        cleanUrl.indexOf("voe.") >= 0 ||
        cleanUrl.indexOf("voe-network.") >= 0 ||
        cleanUrl.indexOf("voe.sx") >= 0
    ) {
        return extractVoeStream(cleanUrl, referer);
    }
    if (
        cleanUrl.indexOf("ok.ru") >= 0 ||
        cleanUrl.indexOf("okru") >= 0
    ) {
        return extractOkruStream(cleanUrl, referer);
    }
    if (cleanUrl.indexOf("mp4upload.com") >= 0) {
        return extractMp4UploadStream(cleanUrl, referer);
    }
    if (cleanUrl.indexOf("uqload") >= 0) {
        return extractUqloadStream(cleanUrl, referer);
    }
    if (
        cleanUrl.indexOf("hrnyvid.") >= 0 ||
        cleanUrl.indexOf("lulustream.") >= 0 ||
        cleanUrl.indexOf("myvidplay.") >= 0 ||
        cleanUrl.indexOf("byseraguci.") >= 0 ||
        cleanUrl.indexOf("vtube.to") >= 0 ||
        cleanUrl.indexOf("xdrop") >= 0 ||
        cleanUrl.indexOf("streamwish") >= 0 ||
        cleanUrl.indexOf("filemoon") >= 0 ||
        cleanUrl.indexOf("vidhide") >= 0 ||
        cleanUrl.indexOf("streamhide") >= 0 ||
        cleanUrl.indexOf("upstream.to") >= 0 ||
        cleanUrl.indexOf("streamhub.") >= 0 ||
        cleanUrl.indexOf("vidoza.") >= 0 ||
        cleanUrl.indexOf("vidara.") >= 0 ||
        cleanUrl.indexOf("vidnest.") >= 0 ||
        cleanUrl.indexOf("strmup.") >= 0 ||
        cleanUrl.indexOf("luluvdo.") >= 0 ||
        cleanUrl.indexOf("luluvid.") >= 0 ||
        cleanUrl.indexOf("filelions.") >= 0 ||
        cleanUrl.indexOf("vidguard.") >= 0
    ) {
        return extractGenericEmbedStream(cleanUrl, referer);
    }
    if (cleanUrl.indexOf("http://") === 0 || cleanUrl.indexOf("https://") === 0) {
        return extractGenericEmbedStream(cleanUrl, referer);
    }
    return "";
}

function extractStreamTapeStream(url, referer) {
    var html = safeFetchHtml(url, referer || XMOVIES_BASE);
    var directUrl =
        extractFirstGroup(html, /id="ideoolink"[^>]*>([^<]+)/i) ||
        extractFirstGroup(html, /id="botlink"[^>]*>([^<]+)/i) ||
        extractFirstGroup(html, /id="robotlink"[^>]*>([^<]+)/i) ||
        extractFirstGroup(html, /id="norobotlink"[^>]*>([^<]+)/i) ||
        extractFirstGroup(html, /(\/\/streamtape\.com\/get_vid[^"'<> ]+)/i);
    if (!directUrl) {
        // StreamTape JS-Obfuskation: document.getElementById('xxx').innerHTML = '//' + 'strea...'
        var jsConcat = extractFirstGroup(html, /\.innerHTML\s*=\s*['"][^'"]*['"][\s+]*\+\s*['"]([^'"]+)['"]/i);
        if (jsConcat && jsConcat.indexOf("streamtape") >= 0) {
            directUrl = "//" + jsConcat;
        }
        if (!directUrl) {
            // Fallback: Token-URL aus dem Script-Block
            directUrl = extractFirstGroup(html, /(?:token|robotlink)[^=]*=\s*['"]([^'"]*streamtape\.com\/get_vid[^'"]*)['"]/i);
        }
    }
    directUrl = cleanupUrl(directUrl);
    if (!directUrl) {
        return "";
    }
    if (directUrl.indexOf("//") === 0) {
        directUrl = "https:" + directUrl;
    } else if (directUrl.indexOf("/streamtape.com/") === 0) {
        directUrl = "https:/" + directUrl;
    }
    if (directUrl.indexOf("&stream=1") < 0) {
        directUrl += "&stream=1";
    }
    return directUrl;
}

function extractGenericEmbedStream(url, referer) {
    return extractGenericEmbedStreamDepth(url, referer, 0);
}

function extractGenericEmbedStreamDepth(url, referer, depth) {
    var html;
    if ((depth || 0) > 2) {
        return "";
    }
    html = safeFetchHtml(url, referer || url);
    var directUrl = extractGenericStreamUrl(html);
    if (directUrl) {
        return directUrl;
    }
    directUrl = extractLinkedHosterStream(html, url, url);
    if (directUrl) {
        return directUrl;
    }
    var iframeUrl = normalizeUrl(url, extractFirstGroup(html, /<iframe[^>]+src="([^"]+)"/i));
    if (iframeUrl && iframeUrl !== url) {
        return resolveKnownHosterStream(iframeUrl, url) || extractGenericEmbedStreamDepth(iframeUrl, url, (depth || 0) + 1);
    }
    return "";
}

function extractMixDropStream(url, referer) {
    var html = safeFetchHtml(url, referer || url);
    var streamUrl =
        cleanupUrl(extractFirstGroup(html, /MDCore\.(?:furl|wurl)\s*=\s*"([^"]+)"/i)) ||
        cleanupUrl(extractFirstGroup(html, /(?:wurl|furl)\s*:\s*"([^"]+\.mp4[^"]*)"/i)) ||
        cleanupUrl(extractFirstGroup(html, /(?:wurl|furl)\s*=\s*"([^"]+)"/i)) ||
        cleanupUrl(extractFirstGroup(html, /(?:wurl|furl)\s*:\s*'([^']+\.mp4[^']*)'/i)) ||
        cleanupUrl(extractFirstGroup(html, /\|\|([a-z0-9]+)\.(?:mp4|m3u8)\|\|/i));
    if (streamUrl && streamUrl.indexOf("//") === 0) {
        streamUrl = "https:" + streamUrl;
    }
    return streamUrl || "";
}

function extractDoodStream(url, referer) {
    var html = safeFetchHtml(url, referer || url);
    var passPath =
        extractFirstGroup(html, /\$.get\('([^']*\/pass_md5\/[^']+)'/i) ||
        extractFirstGroup(html, /\$\.get\("([^"]*\/pass_md5\/[^"]+)"/i) ||
        extractFirstGroup(html, /['"]([^'"]*\/pass_md5\/[^'"]+)['"]/i);
    var token =
        extractFirstGroup(html, /token=([A-Za-z0-9]+)/i) ||
        extractFirstGroup(html, /makePlay\.className\s*=\s*"([^"]+)"/i);
    var baseUrl;
    if (!passPath) {
        return extractGenericStreamUrl(html);
    }
    baseUrl = safeFetchHtml(normalizeUrl(url, passPath), url);
    baseUrl = cleanupUrl(baseUrl).replace(/\s+/g, "");
    if (!baseUrl) {
        return "";
    }
    return baseUrl + randomAlphaNumeric(10) + "?token=" + encodeURIComponent(token || "") + "&expiry=" + String(new Date().getTime());
}

function extractNetuStream(url, referer) {
    var html = safeFetchHtml(url, referer || url);
    var streamUrl =
        cleanupUrl(extractFirstGroup(html, /["']hls["']\s*:\s*["']([^"']+)["']/i)) ||
        cleanupUrl(extractFirstGroup(html, /["']hlsUrl["']\s*:\s*["']([^"']+)["']/i)) ||
        cleanupUrl(extractFirstGroup(html, /["']playlist["']\s*:\s*["']([^"']+\.m3u8[^"']*)["']/i)) ||
        cleanupUrl(extractFirstGroup(html, /["']file["']\s*:\s*["']([^"']+\.(?:m3u8|mp4)[^"']*)["']/i)) ||
        cleanupUrl(extractFirstGroup(html, /sources:\s*\[\s*\{file:"([^"]+)"/i)) ||
        extractGenericStreamUrl(html);
    if (streamUrl.indexOf("//") === 0) {
        streamUrl = "https:" + streamUrl;
    }
    return streamUrl;
}

function extractVoeStream(url, referer) {
    var html = safeFetchHtml(url, referer || url);
    var streamUrl =
        cleanupUrl(extractFirstGroup(html, /['"]hls['"]\s*:\s*['"]([^'"]+)['"]/i)) ||
        cleanupUrl(extractFirstGroup(html, /['"]mp4['"]\s*:\s*['"]([^'"]+)['"]/i)) ||
        cleanupUrl(extractFirstGroup(html, /['"]video_height['"][\s\S]*?['"]file['"]\s*:\s*['"]([^'"]+)['"]/i)) ||
        cleanupUrl(extractFirstGroup(html, /['"]direct_access['"]\s*:\s*\{[^}]*['"]url['"]\s*:\s*['"]([^'"]+)['"]/i));
    if (!streamUrl) {
        // Voe nutzt teilweise Base64-kodierte URLs
        var b64 = extractFirstGroup(html, /atob\(\s*['"]([A-Za-z0-9+/=]{20,})["']\s*\)/i);
        if (b64) {
            try {
                var decoded = decodeBase64(b64);
                if (decoded && decoded.indexOf("http") === 0) { streamUrl = decoded; }
            } catch(e) { /* ignore */ }
        }
    }
    if (!streamUrl) {
        streamUrl = extractGenericStreamUrl(html);
    }
    if (streamUrl && streamUrl.indexOf("//") === 0) {
        streamUrl = "https:" + streamUrl;
    }
    return streamUrl || "";
}

function extractOkruStream(url, referer) {
    var html = safeFetchHtml(url, referer || url);
    var streamUrl =
        cleanupUrl(extractFirstGroup(html, /hlsMasterPlaylistUrl\\?"\s*:\s*\\?"([^"\\]+)\\?"/i)) ||
        cleanupUrl(extractFirstGroup(html, /hlsMasterPlaylistUrl["']?\s*:\s*["']([^"']+)["']/i)) ||
        cleanupUrl(extractFirstGroup(html, /videoSrc["']?\s*:\s*["']([^"']+)["']/i)) ||
        cleanupUrl(extractFirstGroup(html, /metadataUrl["']?\s*:\s*["']([^"']+)["']/i));
    if (streamUrl.indexOf("//") === 0) {
        streamUrl = "https:" + streamUrl;
    }
    return streamUrl;
}

function extractMp4UploadStream(url, referer) {
    var html = safeFetchHtml(url, referer || url);
    var streamUrl =
        cleanupUrl(extractFirstGroup(html, /player\.src\(\s*{\s*type:\s*["']video\/mp4["']\s*,\s*src:\s*["']([^"']+)["']/i)) ||
        cleanupUrl(extractFirstGroup(html, /["']src["']\s*:\s*["']([^"']+\.mp4[^"']*)["']/i)) ||
        extractGenericStreamUrl(html);
    if (streamUrl.indexOf("//") === 0) {
        streamUrl = "https:" + streamUrl;
    }
    return streamUrl;
}

function extractUqloadStream(url, referer) {
    var html = safeFetchHtml(url, referer || url);
    var streamUrl =
        cleanupUrl(extractFirstGroup(html, /sources:\s*\[\s*["']([^"']+)["']/i)) ||
        cleanupUrl(extractFirstGroup(html, /video_url["']?\s*:\s*["']([^"']+)["']/i)) ||
        extractGenericStreamUrl(html);
    if (streamUrl.indexOf("//") === 0) {
        streamUrl = "https:" + streamUrl;
    }
    return streamUrl;
}

function isKnownHosterReference(url) {
    var cleanUrl = String(url || "").toLowerCase();
    return /streamtape|mixdrop|m1xdrop|mxcontent|dood|myvidplay|waaw|netu|hqq|voe|ok\.ru|okru|mp4upload|uqload|streamwish|filemoon|vidhide|streamhide|upstream|streamhub|vidoza|vtube|xdrop|hrnyvid|lulustream|byseraguci|vidara|vidnest|strmup|luluvdo|luluvid|filelions|vidguard|zavastream/.test(cleanUrl);
}

function detectKnownHostersInHtml(html) {
    var text = String(html || "").toLowerCase();
    var hosters = [];
    [
        "streamtape",
        "mixdrop",
        "m1xdrop",
        "dood",
        "myvidplay",
        "waaw",
        "netu",
        "hqq",
        "voe",
        "ok.ru",
        "mp4upload",
        "uqload",
        "streamwish",
        "filemoon",
        "vidhide",
        "streamhide",
        "upstream",
        "streamhub",
        "vidoza",
        "vtube",
        "xdrop",
        "hrnyvid",
        "lulustream",
        "byseraguci",
        "vidara",
        "vidnest",
        "strmup",
        "luluvdo",
        "luluvid",
        "filelions",
        "vidguard",
        "zavastream",
        "hls"
    ].forEach(function (name) {
        if (text.indexOf(name) >= 0) {
            hosters.push(name);
        }
    });
    return hosters;
}

function normalizeKnownHosterUrl(url) {
    var cleanUrl = cleanupUrl(url);
    if (!cleanUrl) {
        return "";
    }
    cleanUrl = cleanUrl.replace(/\/amp$/i, "");
    cleanUrl = cleanUrl.replace(/\/d\/([A-Za-z0-9]+)/i, "/e/$1");
    cleanUrl = cleanUrl.replace(/\/f\/([A-Za-z0-9]+)/i, "/e/$1");
    return cleanUrl;
}

function decodeBase64(str) {
    try {
        var chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/=";
        var output = "";
        var i = 0;
        str = String(str || "").replace(/[^A-Za-z0-9+/=]/g, "");
        while (i < str.length) {
            var a = chars.indexOf(str.charAt(i++));
            var b = chars.indexOf(str.charAt(i++));
            var c = chars.indexOf(str.charAt(i++));
            var d = chars.indexOf(str.charAt(i++));
            var n = (a << 18) | (b << 12) | (c << 6) | d;
            output += String.fromCharCode((n >> 16) & 255);
            if (c !== 64) output += String.fromCharCode((n >> 8) & 255);
            if (d !== 64) output += String.fromCharCode(n & 255);
        }
        return output;
    } catch (e) {
        return "";
    }
}

function randomAlphaNumeric(length) {
    var alphabet = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
    var result = "";
    var index;
    for (index = 0; index < (length || 0); index += 1) {
        result += alphabet.charAt(Math.floor(Math.random() * alphabet.length));
    }
    return result;
}

function normalizePorntrexUrl(url) {
    var value = cleanupUrl(url);
    if (!value) {
        return "";
    }
    if (value.indexOf("//ptx.cdntrex.com") === 0) {
        return "https:" + value;
    }
    value = value.replace(/^https?:\/\/www\.porntrex\.com\//i, PORNTREX_BASE);
    value = value.replace(/^https?:\/\/ptx\.cdntrex\.com\//i, PORNTREX_BASE);
    return normalizeUrl(PORNTREX_BASE, value);
}

function isPornTrexVideoUrl(url) {
    return /\/video\/\d+\//i.test(stripQueryAndHash(url || ""));
}

function isPornTrexModelProfileUrl(url) {
    return /\/models\/[^\/?#]+\/?$/i.test(stripQueryAndHash(url || "")) && !/\/models\/(?:[a-z]\/?)?$/i.test(stripQueryAndHash(url || ""));
}

function isPornTrexModelsDirectoryUrl(url) {
    var cleanUrl = stripQueryAndHash(url || "").replace(/^https?:\/\/[^\/]+/i, "").replace(/\/+$/g, "/");
    return cleanUrl === "/models/" || /^\/models\/[a-z]\/$/i.test(cleanUrl);
}

function fetchPorntrexPagedHtml(url, args, refererBase) {
    var page = parseInt((args && args.page) || "1", 10) || 1;
    if (page <= 1 || !args || !args.asyncBlockId || !args.asyncPageParam) {
        return fetchHtml(normalizePorntrexUrl(url), refererBase || PORNTREX_BASE);
    }
    var asyncUrl = buildPorntrexAsyncUrl(normalizePorntrexUrl(url), args.asyncBlockId, args.asyncSortBy || "post_date", args.asyncPageParam, page);
    return fetchHtml(asyncUrl, normalizePorntrexUrl(url));
}

function buildPorntrexAsyncUrl(url, blockId, sortBy, pageParam, page) {
    return normalizePorntrexUrl(url) +
        (normalizePorntrexUrl(url).indexOf("?") >= 0 ? "&" : "?") +
        "mode=async&function=get_block&block_id=" + encodeURIComponent(blockId) +
        "&sort_by=" + encodeURIComponent(sortBy || "post_date") +
        "&" + encodeURIComponent(pageParam || "from") + "=" + encodeURIComponent(String(page || 1));
}

function extractPorntrexAsyncState(html) {
    var blockId = extractFirstGroup(html, /<div id="(list_(?:videos|models)_[^"]+)"/i);
    var parametersDef =
        extractFirstGroup(html, /data-parameters-def="([^"]+)"/i) ||
        extractFirstGroup(html, /data-parameters="([^"]*from[0-9]*:[^"]*)"/i);
    var sortBy = extractFirstGroup(parametersDef, /sort_by:([^;"]+)/i) || "post_date";
    var pageParam = extractFirstGroup(parametersDef, /;(from[0-9]*):/i) || extractFirstGroup(parametersDef, /^(from[0-9]*):/i);
    var currentPage = parseInt(extractFirstGroup(html, /<li class="page-current"><span>(\d+)/i) || "1", 10) || 1;
    var hasNextPage = /<li class="next"><a/i.test(html) || new RegExp(pageParam + ":[0-9]{2,}", "i").test(parametersDef);
    return {
        blockId: blockId,
        sortBy: sortBy,
        pageParam: pageParam || "from",
        currentPage: currentPage,
        hasNextPage: hasNextPage && !!blockId
    };
}

function pushPorntrexNextFolder(items, html, url, args, provider, section, description) {
    var state = extractPorntrexAsyncState(html);
    if (!state.hasNextPage) {
        return;
    }
    var currentPage = parseInt((args && args.page) || String(state.currentPage || 1), 10) || 1;
    items.push(
        folderItem(
            safeId(provider + "_next_" + url + "_" + String(currentPage + 1)),
            "Naechste Seite",
            {
                provider: provider,
                section: section || "page",
                url: normalizePorntrexUrl(url),
                page: String(currentPage + 1),
                asyncBlockId: state.blockId,
                asyncSortBy: state.sortBy,
                asyncPageParam: state.pageParam,
                performerName: args && args.performerName ? args.performerName : "",
                performerUrl: args && args.performerUrl ? args.performerUrl : "",
                performerThumbnailUrl: args && args.performerThumbnailUrl ? args.performerThumbnailUrl : ""
            },
            "",
            description || "Weitere PornTrex-Eintraege laden."
        )
    );
}

function extractPornTrexDownloadStream(html, pageUrl) {
    var matches = [ ];
    var regex = /get_file\/[^"'<> ]+\.mp4\/?/gi;
    var match;
    while ((match = regex.exec(String(html || ""))) !== null) {
        matches.push(normalizeUrl(PORNTREX_BASE, cleanupUrl(match[0])));
    }
    if (matches.length === 0) {
        return extractGenericStreamUrl(html);
    }
    matches.sort(function (left, right) {
        return porntrexStreamRank(right) - porntrexStreamRank(left);
    });
    return matches[0];
}

function porntrexStreamRank(url) {
    var text = String(url || "").toLowerCase();
    if (text.indexOf("2160p") >= 0 || text.indexOf("4k") >= 0) return 4;
    if (text.indexOf("1080p") >= 0) return 3;
    if (text.indexOf("720p") >= 0) return 2;
    return 1;
}

function extractGenericStreamUrl(html) {
    return cleanupUrl(
        extractFirstGroup(html || "", /data-hls-url="([^"]+)"/i) ||
        extractFirstGroup(html || "", /data-hls-url='([^']+)'/i) ||
        extractFirstGroup(html || "", /data-mp4-url="([^"]+)"/i) ||
        extractFirstGroup(html || "", /data-mp4-url='([^']+)'/i) ||
        extractFirstGroup(html || "", /sources:\s*\[\s*\{file:"([^"]+)"/i) ||
        extractFirstGroup(html || "", /sources:\s*\[\s*\{src:"([^"]+)"/i) ||
        extractFirstGroup(html || "", /sources\s*:\s*\[\s*\{\s*file\s*:\s*'([^']+)'/i) ||
        extractFirstGroup(html || "", /sources\s*:\s*\[\s*\{\s*src\s*:\s*'([^']+)'/i) ||
        extractFirstGroup(html || "", /["']file["']\s*:\s*["']([^"']+\.m3u8[^"']*)["']/i) ||
        extractFirstGroup(html || "", /["']file["']\s*:\s*["']([^"']+\.mp4[^"']*)["']/i) ||
        extractFirstGroup(html || "", /["']src["']\s*:\s*["']([^"']+\.m3u8[^"']*)["']/i) ||
        extractFirstGroup(html || "", /["']src["']\s*:\s*["']([^"']+\.mp4[^"']*)["']/i) ||
        extractFirstGroup(html || "", /file:\s*"([^"]+\.m3u8[^"]*)"/i) ||
        extractFirstGroup(html || "", /file:\s*"([^"]+\.mp4[^"]*)"/i) ||
        extractFirstGroup(html || "", /file:\s*'([^']+\.m3u8[^']*)'/i) ||
        extractFirstGroup(html || "", /file:\s*'([^']+\.mp4[^']*)'/i) ||
        extractFirstGroup(html || "", /src:\s*"([^"]+\.m3u8[^"]*)"/i) ||
        extractFirstGroup(html || "", /src:\s*"([^"]+\.mp4[^"]*)"/i) ||
        extractFirstGroup(html || "", /src:\s*'([^']+\.m3u8[^']*)'/i) ||
        extractFirstGroup(html || "", /src:\s*'([^']+\.mp4[^']*)'/i) ||
        extractFirstGroup(html || "", /<source[^>]+src="([^"]+\.m3u8[^"]*)"/i) ||
        extractFirstGroup(html || "", /<source[^>]+src="([^"]+\.mp4[^"]*)"/i) ||
        extractFirstGroup(html || "", /<source[^>]+src='([^']+\.m3u8[^']*)'/i) ||
        extractFirstGroup(html || "", /<source[^>]+src='([^']+\.mp4[^']*)'/i) ||
        extractFirstGroup(html || "", /contentUrl["']?\s*:\s*["']([^"']+\.(?:m3u8|mp4)[^"']*)["']/i) ||
        extractFirstGroup(html || "", /["']hls["']\s*:\s*["']([^"']+)["']/i) ||
        extractFirstGroup(html || "", /["']hlsUrl["']\s*:\s*["']([^"']+)["']/i) ||
        extractFirstGroup(html || "", /["']playlist["']\s*:\s*["']([^"']+\.m3u8[^"']*)["']/i) ||
        extractFirstGroup(html || "", /["']videoSrc["']\s*:\s*["']([^"']+)["']/i) ||
        extractFirstGroup(html || "", /masterPlaylistUrl["']?\s*:\s*["']([^"']+)["']/i) ||
        extractFirstGroup(html || "", /streamUrl["']?\s*:\s*["']([^"']+\.(?:m3u8|mp4)[^"']*)["']/i) ||
        extractFirstGroup(html || "", /https?:\\\/\\\/[^"'\\\s]+\.m3u8[^"'\\\s]*/i) ||
        extractFirstGroup(html || "", /https?:\\\/\\\/[^"'\\\s]+\.mp4[^"'\\\s]*/i) ||
        extractFirstGroup(html || "", /["']contentUrl["']\s*:\s*["']([^"']+\.(?:m3u8|mp4)[^"']*)["']/i) ||
        extractFirstGroup(html || "", /hlsMasterPlaylistUrl\\?"\s*:\s*\\?"([^"\\]+)\\?"/i)
    );
}

function extractNextSxyPrnPornstarsUrl(html, currentUrl) {
    var current = stripQueryAndHash(currentUrl || SXYPRN_PORNSTARS_URL);
    if (current.indexOf("/pornstars/") >= 0) {
        return "";
    }
    var currentLetter = extractFirstGroup(current, /\/pornstars\/([A-Z])\.html/i) || "A";
    var controlRegex = /<a href='([^']+)' title='([A-Z]) - PornStars Page'><div class='ctrl_el[^']*'>[A-Z]<\/div><\/a>/gi;
    var match;
    var foundCurrent = false;
    while ((match = controlRegex.exec(html)) !== null) {
        if (match[2] === currentLetter) {
            foundCurrent = true;
            continue;
        }
        if (foundCurrent) {
            return normalizeUrl(SXYPRN_BASE, match[1]);
        }
    }
    if (current.indexOf("/pornstars") >= 0 && current.indexOf(".html") < 0) {
        return normalizeUrl(SXYPRN_BASE, "/pornstars/A.html");
    }
    return "";
}

function pushIfPresent(items, value) {
    var normalized = cleanupUrl(value);
    if (normalized) {
        items.push(normalized);
    }
}

function uniqueNonEmpty(items) {
    var seen = {};
    var result = [];
    var index;
    for (index = 0; index < (items || []).length; index += 1) {
        var value = cleanupUrl(items[index]);
        if (!value || seen[value]) {
            continue;
        }
        seen[value] = true;
        result.push(value);
    }
    return result;
}

function streamQualityScore(url) {
    var text = String(url || "").toLowerCase();
    if (text.indexOf("2160") >= 0 || text.indexOf("4k") >= 0) return 5;
    if (text.indexOf("1080") >= 0) return 4;
    if (text.indexOf("720") >= 0) return 3;
    if (text.indexOf("480") >= 0) return 2;
    return 1;
}

function extractNextPageUrl(html, base) {
    var nextUrl =
        extractFirstGroup(html, /<a[^>]+href="([^"]+)"[^>]+rel="next"/i) ||
        extractFirstGroup(html, /<a[^>]+href='([^']+)'[^>]+rel='next'/i) ||
        extractFirstGroup(html, /<a[^>]+href="([^"]+)"[^>]*class="[^"]*next[^"]*"/i) ||
        extractFirstGroup(html, /<a[^>]+href='([^']+)'[^>]*class='[^']*next[^']*'/i) ||
        extractFirstGroup(html, /<a[^>]+href="([^"]+)"[^>]*>\s*(?:Next|Older|Weiter|›|»|Nächste)\s*<\/a>/i) ||
        extractFirstGroup(html, /<a[^>]+href='([^']+)'[^>]*>\s*(?:Next|Older|Weiter|›|»|Nächste)\s*<\/a>/i) ||
        extractFirstGroup(html, /<link rel="next" href="([^"]+)"/i) ||
        extractFirstGroup(html, /<link rel='next' href='([^']+)'/i) ||
        extractFirstGroup(html, /id="loadmore"[^>]*data-url="([^"]+)"/i) ||
        extractFirstGroup(html, /class="[^"]*load[_-]?more[^"]*"[^>]+href="([^"]+)"/i) ||
        extractFirstGroup(html, /class='[^']*load[_-]?more[^']*'[^>]+href='([^']+)'/i);
    return nextUrl ? normalizeUrl(base, nextUrl) : "";
}

function extractBTBFVideoBlocks(html) {
    return collectMatchSlices(
        String(html || ""),
        /<a href="[^"]+\/videos\/[^"]+" class="cardVideo-top-link"/gi,
        2000
    );
}

function extractBTBFModelBlocks(html) {
    return collectMatchSlices(
        String(html || ""),
        /<a class="card-link[^"]*" href="[^"]+\/models\/[^"]+"/gi,
        1200
    );
}

function collectMatchSlices(text, regex, tailLength) {
    var items = [];
    var match;
    var matches = [];
    while ((match = regex.exec(text)) !== null) {
        matches.push({ index: match.index, value: match[0] });
    }
    for (var index = 0; index < matches.length; index += 1) {
        var start = matches[index].index;
        var end = index + 1 < matches.length
            ? matches[index + 1].index
            : Math.min(text.length, start + Math.max(tailLength || 0, matches[index].value.length));
        items.push(text.substring(start, end));
    }
    return items;
}

function extractSnippet(text, index, size) {
    var from = index - size;
    var to = index + size;
    if (from < 0) {
        from = 0;
    }
    if (to > text.length) {
        to = text.length;
    }
    return text.substring(from, to);
}

function formatDurationSeconds(rawValue) {
    var seconds = parseInt(String(rawValue || "0"), 10);
    if (!seconds || seconds < 0) {
        return "";
    }
    var minutes = Math.floor(seconds / 60);
    var restSeconds = seconds % 60;
    if (minutes <= 0) {
        return restSeconds + "s";
    }
    return minutes + "m " + (restSeconds < 10 ? "0" : "") + restSeconds + "s";
}

function getPageNumber(url) {
    var value = extractFirstGroup(String(url || ""), /[?&]page=(\d+)/i);
    var page = parseInt(value || "1", 10);
    return page > 0 ? page : 1;
}

function setQueryParam(url, key, value) {
    var text = String(url || "");
    var hashIndex = text.indexOf("#");
    var hash = hashIndex >= 0 ? text.substring(hashIndex) : "";
    if (hashIndex >= 0) {
        text = text.substring(0, hashIndex);
    }

    var separator = text.indexOf("?") >= 0 ? "&" : "?";
    var pattern = new RegExp("([?&])" + key + "=[^&]*", "i");
    if (pattern.test(text)) {
        text = text.replace(pattern, "$1" + key + "=" + value);
    } else {
        text += separator + key + "=" + value;
    }
    return text + hash;
}

function extractQueryParam(url, key) {
    return decodeURIComponent(extractFirstGroup(String(url || ""), new RegExp("[?&]" + key + "=([^&#]+)", "i")) || "");
}

function toFormBody(data) {
    var key;
    var parts = [];
    for (key in data) {
        if (Object.prototype.hasOwnProperty.call(data, key)) {
            parts.push(encodeURIComponent(key) + "=" + encodeURIComponent(String(data[key] == null ? "" : data[key])));
        }
    }
    return parts.join("&");
}

function stripQueryAndHash(url) {
    return String(url || "").replace(/[?#].*$/, "");
}

function extractFirstGroup(text, regex) {
    var match = regex.exec(text);
    return match && match[1] ? match[1] : "";
}

function normalizeUrl(base, url) {
    var value = cleanupUrl(url);
    if (!value) {
        return "";
    }
    if (value.indexOf("http://") === 0 || value.indexOf("https://") === 0) {
        return value;
    }
    if (value.indexOf("//") === 0) {
        return "https:" + value;
    }
    if (value.charAt(0) === "/") {
        return base.replace(/\/+$/, "") + value;
    }
    return base.replace(/\/+$/, "") + "/" + value.replace(/^\/+/, "");
}

function ensureAbsoluteMediaUrl(url) {
    var value = cleanupUrl(url);
    if (!value) {
        return "";
    }
    if (value.indexOf("//") === 0) {
        return "https:" + value;
    }
    return value;
}

function cleanupUrl(url) {
    var value = String(url || "");
    value = value.replace(/&amp;/g, "&");
    value = value.replace(/\\u002F/g, "/");
    value = value.replace(/\\\//g, "/");
    value = value.replace(/\\u0026/g, "&");
    value = value.replace(/\\x2f/ig, "/");
    value = value.replace(/\\x3a/ig, ":");
    value = value.replace(/\\x26/ig, "&");
    value = value.replace(/\\u003A/ig, ":");
    return value;
}

function decodeHtml(text) {
    var value = String(text || "");
    value = value.replace(/&amp;/g, "&");
    value = value.replace(/&quot;/g, "\"");
    value = value.replace(/&#39;/g, "'");
    value = value.replace(/&rsquo;/g, "'");
    value = value.replace(/&nbsp;/g, " ");
    value = value.replace(/&lt;/g, "<");
    value = value.replace(/&gt;/g, ">");
    value = value.replace(/<[^>]+>/g, "");
    return normalizeWhitespace(value);
}

function decodeEscapedUrl(text) {
    return String(text || "")
        .replace(/\\\//g, "/")
        .replace(/\\u0026/g, "&")
        .replace(/\\u003d/g, "=");
}

function normalizeWhitespace(text) {
    return String(text || "").replace(/\s+/g, " ").replace(/^\s+|\s+$/g, "");
}

function stripTags(text) {
    return normalizeWhitespace(String(text || "").replace(/<[^>]+>/g, " "));
}

function appendTextDescription(primary, secondary) {
    var left = normalizeWhitespace(primary);
    var right = normalizeWhitespace(secondary);
    if (!left) {
        return right;
    }
    if (!right) {
        return left;
    }
    return left + " | " + right;
}

function titleCaseWords(text) {
    return normalizeWhitespace(text).replace(/\b[a-z]/g, function (letter) {
        return letter.toUpperCase();
    });
}

function slugToTitle(text) {
    return titleCaseWords(String(text || "").replace(/[-_]+/g, " "));
}

function slugifySegment(value, separator) {
    return String(value || "")
        .replace(/[^a-zA-Z0-9]+/g, separator || "-")
        .replace(new RegExp((separator || "-") + "+", "g"), separator || "-")
        .replace(new RegExp("^" + (separator || "-") + "+|" + (separator || "-") + "+$", "g"), "");
}

function safeId(value) {
    return String(value || "")
        .replace(/[^a-zA-Z0-9_]+/g, "_")
        .replace(/^_+|_+$/g, "")
        .substring(0, 120);
}
