package com.algodrill.concerts.data

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import com.algodrill.concerts.domain.model.Genre
import com.algodrill.concerts.domain.model.LocationFilter
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class FilterPreferences @Inject constructor(
    private val dataStore: DataStore<Preferences>,
) {

    private companion object {
        val LOCATION_CITY = stringPreferencesKey("filter_location_city")
        val LOCATION_COUNTRY = stringPreferencesKey("filter_location_country")
        val LOCATION_DISPLAY_NAME = stringPreferencesKey("filter_location_display_name")
        val GENRE_ID = stringPreferencesKey("filter_genre_id")
        val GENRE_NAME = stringPreferencesKey("filter_genre_name")
    }

    val locationFilter: Flow<LocationFilter> = dataStore.data.map { prefs ->
        LocationFilter(
            city = prefs[LOCATION_CITY] ?: "Lyon",
            country = prefs[LOCATION_COUNTRY] ?: "FR",
            displayName = prefs[LOCATION_DISPLAY_NAME] ?: "Lyon, France",
        )
    }

    val selectedGenre: Flow<Genre?> = dataStore.data.map { prefs ->
        val id = prefs[GENRE_ID]
        val name = prefs[GENRE_NAME]
        if (id != null && name != null) Genre(id, name) else null
    }

    suspend fun setLocationFilter(filter: LocationFilter) {
        dataStore.edit { prefs ->
            prefs[LOCATION_CITY] = filter.city
            prefs[LOCATION_COUNTRY] = filter.country
            prefs[LOCATION_DISPLAY_NAME] = filter.displayName
        }
    }

    suspend fun setSelectedGenre(genre: Genre?) {
        dataStore.edit { prefs ->
            if (genre != null) {
                prefs[GENRE_ID] = genre.id
                prefs[GENRE_NAME] = genre.name
            } else {
                prefs.remove(GENRE_ID)
                prefs.remove(GENRE_NAME)
            }
        }
    }
}
