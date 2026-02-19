package com.boxcity.app.navigation

import androidx.compose.runtime.*
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.boxcity.app.screens.*
import com.boxcity.app.viewmodel.*

object AppRoutes {
    const val LOGIN = "login"
}

@Composable
fun AppNavigation(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = AppRoutes.LOGIN,
    ) {
        composable(AppRoutes.LOGIN) {
            val viewModel = viewModel { LoginViewModel() }
            LoginScreen(
                viewModel = viewModel,
                onLoginSuccess = {
                    // TODO: Navigate to home or dashboard when implemented
                }
            )
        }
    }
}

