package com.algodrill.showcase.screen.common

import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import com.algodrill.showcase.navigation.ShowcaseRoute

private val organismList = listOf("TopAppBar", "Scaffold", "PrimaryTabRow", "ConcertList")

@Composable
fun OrganismsScreen(navController: NavController) {
    ShowcaseItemList(
        items = organismList,
        onItemClick = { navController.navigate(ShowcaseRoute.organismDetail(it)) },
    )
}
