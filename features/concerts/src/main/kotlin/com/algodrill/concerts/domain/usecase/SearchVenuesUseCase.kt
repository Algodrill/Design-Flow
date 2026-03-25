package com.algodrill.concerts.domain.usecase

import com.algodrill.concerts.domain.model.SearchSuggestion
import com.algodrill.concerts.domain.repository.ConcertRepository
import javax.inject.Inject

class SearchVenuesUseCase @Inject constructor(
    private val repository: ConcertRepository,
) {
    suspend operator fun invoke(query: String): List<SearchSuggestion.VenueSuggestion> =
        repository.searchVenues(query)
}
