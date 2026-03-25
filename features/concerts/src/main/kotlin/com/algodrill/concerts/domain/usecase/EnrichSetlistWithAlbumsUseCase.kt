package com.algodrill.concerts.domain.usecase

import com.algodrill.concerts.domain.model.SetlistSong
import com.algodrill.concerts.domain.repository.ConcertRepository
import javax.inject.Inject

class EnrichSetlistWithAlbumsUseCase @Inject constructor(
    private val repository: ConcertRepository,
) {
    suspend operator fun invoke(artistName: String, songs: List<SetlistSong>): List<SetlistSong> =
        repository.enrichSetlistWithAlbums(artistName, songs)
}
