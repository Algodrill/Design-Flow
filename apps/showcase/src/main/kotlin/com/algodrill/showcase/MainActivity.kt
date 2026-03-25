package com.algodrill.showcase

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.algodrill.designsystem.component.atom.IconButton
import com.algodrill.designsystem.component.organism.Scaffold
import com.algodrill.designsystem.component.organism.TopAppBar
import com.algodrill.designsystem.component.token.icon.Icons
import com.algodrill.designsystem.component.token.icon.filled.Moon
import com.algodrill.designsystem.component.token.icon.filled.Sun
import com.algodrill.designsystem.theme.FlowTheme
import com.algodrill.showcase.navigation.ShowcaseRoute
import com.algodrill.showcase.navhost.ShowcaseNavHost
import com.algodrill.showcase.viewmodel.ThemeViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ShowcaseApp()
        }
    }
}

@Composable
fun ShowcaseApp() {
    val viewModel: ThemeViewModel = viewModel()
    val isDarkTheme by viewModel.isDarkTheme.collectAsState()
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route
    val canGoBack = currentRoute != null && currentRoute != ShowcaseRoute.HOME
    val title = ShowcaseRoute.titleFor(currentRoute, navBackStackEntry?.arguments?.getString("name"))

    FlowTheme(isDarkTheme = isDarkTheme) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = title,
                    isNavigateUpEnabled = canGoBack,
                    containerColor = FlowTheme.colors.background,
                    titleContentColor = FlowTheme.colors.onBackground,
                    navigationIconContentColor = FlowTheme.colors.onBackground,
                    actionIconContentColor = FlowTheme.colors.onBackground,
                    navigationIconContentDescription = stringResource(R.string.cd_back_button),
                    onNavigationUpAction = { navController.popBackStack() },
                    actions = {
                        IconButton(
                            imageVector = if (isDarkTheme) Icons.Filled.Sun else Icons.Filled.Moon,
                            contentDescription = stringResource(
                                if (isDarkTheme) R.string.cd_switch_to_light_theme else R.string.cd_switch_to_dark_theme,
                            ),
                            onClick = { viewModel.toggleTheme() },
                        )
                    },
                )
            },
        ) { padding ->
            ShowcaseNavHost(
                navController,
                Modifier
                    .fillMaxSize()
                    .padding(padding),
            )
        }
    }
}
