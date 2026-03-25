package com.algodrill.concerts.domain.model

data class Genre(val id: String, val name: String) {

    companion object {
        val ALL = listOf(
            Genre("pop", "Pop"),
            Genre("rock", "Rock"),
            Genre("hip-hop", "Hip-Hop"),
            Genre("rnb", "R&B"),
            Genre("electronic", "Electronic"),
            Genre("jazz", "Jazz"),
            Genre("classical", "Classical"),
            Genre("country", "Country"),
            Genre("metal", "Metal"),
            Genre("indie", "Indie"),
            Genre("latin", "Latin"),
            Genre("reggae", "Reggae"),
            Genre("blues", "Blues"),
            Genre("folk", "Folk"),
        )

        val GENRE_KEYWORDS: Map<String, List<String>> = mapOf(
            "pop" to listOf("pop", "synth-pop", "electropop", "k-pop", "j-pop"),
            "rock" to listOf("rock", "punk", "grunge", "alternative", "garage", "post-punk"),
            "hip-hop" to listOf("hip-hop", "hip hop", "rap", "trap", "grime", "drill"),
            "rnb" to listOf("r&b", "rnb", "soul", "neo-soul", "motown"),
            "electronic" to listOf("electronic", "edm", "techno", "house", "trance", "dubstep", "drum and bass", "dnb"),
            "jazz" to listOf("jazz", "bebop", "swing", "fusion", "smooth jazz"),
            "classical" to listOf("classical", "orchestra", "symphony", "opera", "chamber"),
            "country" to listOf("country", "bluegrass", "americana", "nashville"),
            "metal" to listOf("metal", "heavy metal", "death metal", "black metal", "thrash", "doom", "metalcore"),
            "indie" to listOf("indie", "lo-fi", "shoegaze", "dream pop", "bedroom pop"),
            "latin" to listOf("latin", "reggaeton", "salsa", "bachata", "cumbia", "bossa nova"),
            "reggae" to listOf("reggae", "ska", "dub", "dancehall", "roots"),
            "blues" to listOf("blues", "delta blues", "chicago blues", "rhythm and blues"),
            "folk" to listOf("folk", "acoustic", "singer-songwriter", "celtic", "bluegrass"),
        )
    }
}
