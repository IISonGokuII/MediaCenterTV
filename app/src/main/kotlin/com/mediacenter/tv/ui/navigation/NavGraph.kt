package com.mediacenter.tv.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.mediacenter.tv.ui.addons.AddonBrowserScreen
import com.mediacenter.tv.ui.addons.AddonsScreen
import com.mediacenter.tv.ui.downloads.DownloadsScreen
import com.mediacenter.tv.ui.home.HomeScreen
import com.mediacenter.tv.ui.player.PlayerScreen
import com.mediacenter.tv.ui.settings.SettingsScreen
import com.mediacenter.tv.util.AppLogger

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Player : Screen("player?url={url}&title={title}") {
        fun createRoute(url: String, title: String) =
            "player?url=${url.encode()}&title=${title.encode()}"
    }
    object Addons : Screen("addons")
    object AddonBrowser : Screen("addon-browser/{addonId}?title={title}") {
        fun createRoute(addonId: String, title: String) =
            "addon-browser/${addonId.encode()}?title=${title.encode()}"
    }
    object Downloads : Screen("downloads")
    object Settings : Screen("settings")
}

private fun String.encode() = java.net.URLEncoder.encode(this, "UTF-8")

@Composable
fun MediaCenterNavGraph(navController: NavHostController) {
    fun navigateToPlayer(url: String, title: String) {
        AppLogger.i("Navigation", "Zu Player navigieren: title='$title' url='${url.take(180)}'")
        if (navController.currentDestination?.route == Screen.Player.route) {
            AppLogger.d("Navigation", "Vorherigen Player-Screen aus Backstack entfernen")
            navController.popBackStack()
        }
        navController.navigate(Screen.Player.createRoute(url, title)) {
            launchSingleTop = true
            restoreState = false
        }
    }

    NavHost(navController = navController, startDestination = Screen.Home.route) {

        composable(Screen.Home.route) {
            HomeScreen(
                onPlayMedia = { url, title ->
                    navigateToPlayer(url, title)
                },
                onOpenAddons = { navController.navigate(Screen.Addons.route) },
                onOpenDownloads = { navController.navigate(Screen.Downloads.route) },
                onOpenSettings = { navController.navigate(Screen.Settings.route) }
            )
        }

        composable(
            route = Screen.Player.route,
            arguments = listOf(
                navArgument("url") { type = NavType.StringType; defaultValue = "" },
                navArgument("title") { type = NavType.StringType; defaultValue = "" }
            )
        ) { backStack ->
            val url = backStack.arguments?.getString("url")?.let {
                java.net.URLDecoder.decode(it, "UTF-8")
            } ?: ""
            val title = backStack.arguments?.getString("title")?.let {
                java.net.URLDecoder.decode(it, "UTF-8")
            } ?: ""
            PlayerScreen(
                streamUrl = url,
                title = title,
                onBack = { navController.popBackStack() }
            )
        }

        composable(Screen.Addons.route) {
            AddonsScreen(
                onBack = { navController.popBackStack() },
                onBrowseAddon = { addonId, title ->
                    navController.navigate(Screen.AddonBrowser.createRoute(addonId, title))
                }
            )
        }

        composable(
            route = Screen.AddonBrowser.route,
            arguments = listOf(
                navArgument("addonId") { type = NavType.StringType },
                navArgument("title") { type = NavType.StringType; defaultValue = "" }
            )
        ) {
            AddonBrowserScreen(
                onBack = { navController.popBackStack() },
                onPlayMedia = { url, title ->
                    navigateToPlayer(url, title)
                }
            )
        }

        composable(Screen.Downloads.route) {
            DownloadsScreen(
                onBack = { navController.popBackStack() },
                onPlay = { url, title ->
                    navigateToPlayer(url, title)
                }
            )
        }

        composable(Screen.Settings.route) {
            SettingsScreen(onBack = { navController.popBackStack() })
        }
    }
}
