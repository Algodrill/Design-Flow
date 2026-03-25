package com.algodrill.showcase.screen.common

import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import com.algodrill.showcase.navigation.ShowcaseRoute

private val sections = listOf(
    "Tokens" to ShowcaseRoute.TOKENS,
    "Atoms" to ShowcaseRoute.ATOMS,
    "Molecules" to ShowcaseRoute.MOLECULES,
    "Organisms" to ShowcaseRoute.ORGANISMS,
)

@Composable
fun HomeScreen(navController: NavController) {
    ShowcaseItemList(
        items = sections.map { it.first },
        onItemClick = { title ->
            val route = sections.first { it.first == title }.second
            navController.navigate(route)
        },
    )
}
