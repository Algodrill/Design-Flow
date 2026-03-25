package com.algodrill.showcase.screen.common

import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import com.algodrill.showcase.navigation.ShowcaseRoute

private val moleculeList = listOf("CheckboxTextView", "RadioButtonTextView", "SearchBar", "ConcertCard")

@Composable
fun MoleculesScreen(navController: NavController) {
    ShowcaseItemList(
        items = moleculeList,
        onItemClick = { navController.navigate(ShowcaseRoute.moleculeDetail(it)) },
    )
}
