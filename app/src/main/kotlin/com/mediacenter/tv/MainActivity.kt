package com.mediacenter.tv

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.navigation.compose.rememberNavController
import com.mediacenter.tv.ui.navigation.MediaCenterNavGraph
import com.mediacenter.tv.ui.theme.MediaCenterTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MediaCenterTheme {
                val navController = rememberNavController()
                MediaCenterNavGraph(navController = navController)
            }
        }
    }
}
