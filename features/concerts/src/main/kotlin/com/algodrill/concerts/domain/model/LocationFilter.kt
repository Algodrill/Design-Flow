package com.algodrill.concerts.domain.model

data class LocationFilter(
    val city: String = "Lyon",
    val country: String = "FR",
    val displayName: String = "Lyon, France",
)

data class CitySuggestion(
    val cityName: String,
    val state: String,
    val countryCode: String,
    val countryName: String,
) {
    val displayName: String
        get() = "$cityName, $countryName"
}
