package com.algodrill.concerts.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.algodrill.navigation.FlowNavTransitions

object ConcertRoute {
    const val LIST = "concert_list"
    const val DETAIL = "concert_detail/{concertId}"
    const val ARTIST_DETAIL = "artist_detail/{artistMbid}"
    const val VENUE_DETAIL = "venue_detail/{venueId}"
    const val SEE_ALL_ARTISTS = "see_all_artists"
    const val SEE_ALL_VENUES = "see_all_venues"
    const val SEE_ALL_EVENTS = "see_all_events"

    fun detail(concertId: String) = "concert_detail/$concertId"
    fun artistDetail(artistMbid: String) = "artist_detail/$artistMbid"
    fun venueDetail(venueId: String) = "venue_detail/$venueId"
}

@Composable
fun ConcertNavHost(
    onSettingsClick: () -> Unit = {},
    modifier: Modifier = Modifier,
) {
    val navController = rememberNavController()
    val viewModel: ConcertViewModel = hiltViewModel()
    NavHost(
        navController = navController,
        startDestination = ConcertRoute.LIST,
        modifier = modifier,
        enterTransition = { FlowNavTransitions.enterTransition },
        exitTransition = { FlowNavTransitions.exitTransition },
        popEnterTransition = { FlowNavTransitions.popEnterTransition },
        popExitTransition = { FlowNavTransitions.popExitTransition },
    ) {
        composable(ConcertRoute.LIST) {
            ConcertListScreen(
                onSettingsClick = onSettingsClick,
                onConcertClick = { concertId -> navController.navigate(ConcertRoute.detail(concertId)) },
                onArtistClick = { mbid, name, imageUrl ->
                    viewModel.onNavigateToArtistDetail(mbid, name, imageUrl)
                    navController.navigate(ConcertRoute.artistDetail(mbid))
                },
                onVenueClick = { venueId, name, city, lat, lng ->
                    viewModel.onNavigateToVenueDetail(venueId, name, city, lat, lng)
                    navController.navigate(ConcertRoute.venueDetail(venueId))
                },
                onEventClick = { eventId -> navController.navigate(ConcertRoute.detail(eventId)) },
                onSeeAllArtists = { navController.navigate(ConcertRoute.SEE_ALL_ARTISTS) },
                onSeeAllVenues = { navController.navigate(ConcertRoute.SEE_ALL_VENUES) },
                onSeeAllEvents = { navController.navigate(ConcertRoute.SEE_ALL_EVENTS) },
                viewModel = viewModel,
            )
        }
        composable(ConcertRoute.DETAIL) { backStackEntry ->
            val concertId = backStackEntry.arguments?.getString("concertId") ?: return@composable
            ConcertDetailScreen(
                concertId = concertId,
                onBack = { navController.popBackStack() },
                viewModel = viewModel,
            )
        }
        composable(ConcertRoute.ARTIST_DETAIL) {
            ArtistDetailScreen(
                onBack = { navController.popBackStack() },
                onConcertClick = { concertId -> navController.navigate(ConcertRoute.detail(concertId)) },
                viewModel = viewModel,
            )
        }
        composable(ConcertRoute.VENUE_DETAIL) {
            VenueDetailScreen(
                onBack = { navController.popBackStack() },
                onConcertClick = { concertId -> navController.navigate(ConcertRoute.detail(concertId)) },
                viewModel = viewModel,
            )
        }
        composable(ConcertRoute.SEE_ALL_ARTISTS) {
            SeeAllArtistsScreen(
                onBack = { navController.popBackStack() },
                onArtistClick = { mbid, name, imageUrl ->
                    viewModel.onNavigateToArtistDetail(mbid, name, imageUrl)
                    navController.navigate(ConcertRoute.artistDetail(mbid))
                },
                viewModel = viewModel,
            )
        }
        composable(ConcertRoute.SEE_ALL_VENUES) {
            SeeAllVenuesScreen(
                onBack = { navController.popBackStack() },
                onVenueClick = { venueId, name, city, lat, lng ->
                    viewModel.onNavigateToVenueDetail(venueId, name, city, lat, lng)
                    navController.navigate(ConcertRoute.venueDetail(venueId))
                },
                viewModel = viewModel,
            )
        }
        composable(ConcertRoute.SEE_ALL_EVENTS) {
            SeeAllEventsScreen(
                onBack = { navController.popBackStack() },
                onEventClick = { eventId -> navController.navigate(ConcertRoute.detail(eventId)) },
                viewModel = viewModel,
            )
        }
    }
}
