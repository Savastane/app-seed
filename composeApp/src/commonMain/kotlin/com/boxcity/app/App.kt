package com.boxcity.app

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.getValue
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.foundation.layout.Box
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import com.boxcity.app.data.service.SupabaseConfig
import com.boxcity.app.navigation.AppNavigation
import com.boxcity.app.platform.SupabaseSettings
import com.boxcity.app.theme.RedecityTheme

@Composable
fun App() {
    var isSupabaseInitialized by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        SupabaseConfig.initialize(
            supabaseUrl = SupabaseSettings.url,
            supabaseAnonKey = SupabaseSettings.anonKey,
        )
        isSupabaseInitialized = true
    }

    RedecityTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            if (!isSupabaseInitialized) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center,
                ) {
                    CircularProgressIndicator()
                }
            } else {
                val navController = rememberNavController()
                AppNavigation(navController = navController)
            }
        }
    }
}
