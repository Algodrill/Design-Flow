package com.algodrill.concerts.domain.usecase

import com.algodrill.concerts.domain.model.Concert
import com.algodrill.concerts.domain.repository.ConcertRepository
import javax.inject.Inject

class SearchEventsUseCase @Inject constructor(
    private val repository: ConcertRepository,
) {
    suspend operator fun invoke(
        venueCity: String? = null,
        venueCountry: String? = null,
        artistMbid: String? = null,
        venueId: String? = null,
    ): List<Concert> = repository.searchEvents(
        venueCity = venueCity,
        venueCountry = venueCountry,
        artistMbid = artistMbid,
        venueId = venueId,
    )
}
