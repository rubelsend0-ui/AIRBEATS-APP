package com.aurora.music.ui.screens

import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import com.aurora.music.ui.screens.onboarding.OnboardingScreen

@Composable
fun LoginScreen(navController: NavController) {
    OnboardingScreen(navController = navController)
}
