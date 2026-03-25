package com.algodrill.concerts.domain.usecase

import com.algodrill.concerts.domain.model.CitySuggestion
import com.algodrill.concerts.domain.repository.ConcertRepository
import javax.inject.Inject

class SearchCitiesUseCase @Inject constructor(
    private val repository: ConcertRepository,
) {
    suspend operator fun invoke(query: String): List<CitySuggestion> =
        repository.searchCities(query)
}
