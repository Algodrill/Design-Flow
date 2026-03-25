package com.algodrill.concerts.domain.usecase

import com.algodrill.concerts.domain.model.Genre
import javax.inject.Inject

class GetGenresUseCase @Inject constructor() {
    operator fun invoke(): List<Genre> = Genre.ALL
}
