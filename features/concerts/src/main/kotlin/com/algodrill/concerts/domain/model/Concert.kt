package com.algodrill.concerts.domain.model

import java.time.LocalDate

data class Concert(
    val id: String,
    val artistName: String,
    val date: String,
    val datetime: LocalDate?,
    val venue: String,
    val city: String,
    val region: String,
    val country: String,
    val imageUrl: String?,
    val imageLargeUrl: String?,
    val lineup: List<String>,
    val ticketUrl: String?,
    val setlist: List<SetlistSong> = emptyList(),
    val genreId: String? = null,
)

data class SetlistSong(
    val name: String,
    val isTape: Boolean = false,
    val coverArtist: String? = null,
    val info: String = "",
    val albumName: String? = null,
)
