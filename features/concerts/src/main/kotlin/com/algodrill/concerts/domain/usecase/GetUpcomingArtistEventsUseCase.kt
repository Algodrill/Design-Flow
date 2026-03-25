package com.algodrill.concerts.domain.usecase

import com.algodrill.concerts.domain.model.Concert
import com.algodrill.concerts.domain.repository.ConcertRepository
import javax.inject.Inject

class GetUpcomingArtistEventsUseCase @Inject constructor(
    private val repository: ConcertRepository,
) {
    suspend operator fun invoke(artistName: String): List<Concert> =
        repository.getUpcomingArtistEvents(artistName)
}
