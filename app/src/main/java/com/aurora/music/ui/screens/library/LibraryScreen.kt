package com.aurora.music.ui.screens.library

import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import com.aurora.music.ui.screens.SpotifyLibraryScreen

@Composable
fun LibraryScreen(navController: NavController) {
    SpotifyLibraryScreen(navController = navController)
}
