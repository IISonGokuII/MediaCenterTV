package com.mediacenter.tv.data.addon

import android.content.Context
import android.content.SharedPreferences
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class RepoRepository @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private val prefs: SharedPreferences =
        context.getSharedPreferences("orbittv_repos", Context.MODE_PRIVATE)

    /** Eingebaute URLs + optionale Zeilen aus `assets/repos/known_repos.txt`. */
    private val builtInRepoUrls: List<String> by lazy { loadBuiltInRepoUrls() }

    private val _repos = MutableStateFlow(loadRepos())
    val repos: StateFlow<List<String>> = _repos.asStateFlow()

    private fun loadBuiltInRepoUrls(): List<String> {
        val fromAsset = runCatching {
            context.assets.open(KNOWN_REPOS_ASSET).bufferedReader().useLines { lines ->
                lines.map { it.trim() }
                    .filter { line -> line.isNotEmpty() && !line.startsWith("#") }
                    .toList()
            }
        }.getOrDefault(emptyList())
        return (DEFAULT_REPOS + fromAsset).distinct()
    }

    private fun loadRepos(): List<String> {
        val saved = prefs.getStringSet(KEY_REPOS, null)
        val base = builtInRepoUrls
        return if (saved.isNullOrEmpty()) {
            base.sorted()
        } else {
            (base + saved).distinct().sorted()
        }
    }

    fun addRepo(url: String) {
        val trimmed = url.trim()
        if (trimmed.isEmpty()) return
        val current = _repos.value.toMutableList()
        if (trimmed !in current) {
            current.add(trimmed)
            save(current)
        }
    }

    fun removeRepo(url: String) {
        val current = _repos.value.toMutableList()
        current.remove(url)
        save(current)
    }

    private fun save(list: List<String>) {
        prefs.edit().putStringSet(KEY_REPOS, list.toSet()).apply()
        _repos.value = list
    }

    companion object {
        private const val KEY_REPOS = "repo_urls"
        private const val KNOWN_REPOS_ASSET = "repos/known_repos.txt"

        /** Vorinstallierte Kodi-kompatible Repositories (addons.xml Format) */
        val DEFAULT_REPOS = listOf(
            // Eingebautes, schlankes MediaCenter-JS-Repo
            "asset://repos/builtin_repo.json",
            // Cumination, Ultimate Whitecream u.a. (18+)
            "https://raw.githubusercontent.com/dobbelina/repository.dobbelina/master/addons.xml",
            // The Crew Repository
            "https://raw.githubusercontent.com/thecrewwh/zips/master/matrix/_zip/addons.xml",
            // Michaz Repo — diverse Video-Addons
            "https://michaz1988.github.io/repo/addons.xml",
            // StreamedEZ
            "https://blazeymcblaze.github.io/streamedez/addons.xml",
            // Bugatsinho Repository
            "https://raw.githubusercontent.com/bugatsinho/bugatsinho.github.io/master/addons.xml"
        )
    }
}
