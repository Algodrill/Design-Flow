package com.algodrill.showcase.navhost

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.algodrill.showcase.navigation.ShowcaseRoute
import com.algodrill.showcase.screen.common.AtomDetailScreen
import com.algodrill.showcase.screen.common.AtomsScreen
import com.algodrill.showcase.screen.common.HomeScreen
import com.algodrill.showcase.screen.common.MoleculeDetailScreen
import com.algodrill.showcase.screen.common.MoleculesScreen
import com.algodrill.showcase.screen.common.OrganismDetailScreen
import com.algodrill.showcase.screen.common.OrganismsScreen
import com.algodrill.showcase.screen.common.TokenDetailScreen
import com.algodrill.showcase.screen.common.TokensScreen

@Composable
fun ShowcaseNavHost(navController: NavHostController, modifier: Modifier = Modifier) {
    NavHost(navController, startDestination = ShowcaseRoute.HOME, modifier = modifier) {
        composable(ShowcaseRoute.HOME) { HomeScreen(navController) }

        composable(ShowcaseRoute.TOKENS) { TokensScreen(navController) }
        composable(ShowcaseRoute.TOKEN_DETAIL) { backStackEntry ->
            TokenDetailScreen(backStackEntry.arguments?.getString("name") ?: "")
        }

        composable(ShowcaseRoute.ATOMS) { AtomsScreen(navController) }
        composable(ShowcaseRoute.ATOM_DETAIL) { backStackEntry ->
            AtomDetailScreen(backStackEntry.arguments?.getString("name") ?: "")
        }

        composable(ShowcaseRoute.MOLECULES) { MoleculesScreen(navController) }
        composable(ShowcaseRoute.MOLECULE_DETAIL) { backStackEntry ->
            MoleculeDetailScreen(backStackEntry.arguments?.getString("name") ?: "")
        }

        composable(ShowcaseRoute.ORGANISMS) { OrganismsScreen(navController) }
        composable(ShowcaseRoute.ORGANISM_DETAIL) { backStackEntry ->
            OrganismDetailScreen(backStackEntry.arguments?.getString("name") ?: "")
        }
    }
}
