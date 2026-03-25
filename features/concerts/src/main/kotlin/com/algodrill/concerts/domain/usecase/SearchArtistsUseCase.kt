package com.algodrill.concerts.domain.usecase

import com.algodrill.concerts.domain.model.SearchSuggestion
import com.algodrill.concerts.domain.repository.ConcertRepository
import javax.inject.Inject

class SearchArtistsUseCase @Inject constructor(
    private val repository: ConcertRepository,
) {
    suspend operator fun invoke(query: String): List<SearchSuggestion.ArtistSuggestion> =
        repository.searchPerformers(query)
}
