package com.algodrill.showsflow

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.algodrill.designsystem.theme.isSystemInDarkTheme
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.algodrill.concerts.ui.ConcertNavHost
import com.algodrill.datastore.ThemeMode
import com.algodrill.datastore.ThemePreferences
import com.algodrill.navigation.FlowNavTransitions
import com.algodrill.showsflow.settings.SettingsScreen
import com.algodrill.designsystem.theme.FlowTheme
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    @Inject
    lateinit var themePreferences: ThemePreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val themeMode by themePreferences.themeMode.collectAsStateWithLifecycle(ThemeMode.SYSTEM)
            val isDarkTheme = when (themeMode) {
                ThemeMode.SYSTEM -> isSystemInDarkTheme()
                ThemeMode.LIGHT -> false
                ThemeMode.DARK -> true
            }

            FlowTheme(isDarkTheme = isDarkTheme) {
                val navController = rememberNavController()
                NavHost(
                    navController = navController,
                    startDestination = "main",
                    enterTransition = { FlowNavTransitions.enterTransition },
                    exitTransition = { FlowNavTransitions.exitTransition },
                    popEnterTransition = { FlowNavTransitions.popEnterTransition },
                    popExitTransition = { FlowNavTransitions.popExitTransition },
                ) {
                    composable("main") {
                        ConcertNavHost(
                            onSettingsClick = { navController.navigate("settings") },
                        )
                    }
                    composable("settings") {
                        SettingsScreen(
                            onBack = { navController.popBackStack() },
                        )
                    }
                }
            }
        }
    }
}
