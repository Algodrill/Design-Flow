# Feature: Concerts

The `:features:concerts` module is the main feature of the application. It allows users to search and explore concerts, artists, and venues through three music APIs.

## Architecture

The module follows **Clean Architecture** with three layers:

```
features/concerts/src/main/kotlin/com/algodrill/concerts/
├── data/                          # Data Layer
│   ├── api/                       # Retrofit interfaces
│   │   ├── SetlistFmApi.kt
│   │   ├── DeezerApi.kt
│   │   └── BandsintownApi.kt
│   ├── model/                     # DTOs (API responses)
│   │   ├── SetlistFmResponse.kt
│   │   ├── DeezerResponse.kt
│   │   └── BandsintownResponse.kt
│   ├── repository/
│   │   └── ConcertRepositoryImpl.kt
│   └── FilterPreferences.kt      # User filter persistence
├── di/                            # Dependency Injection
│   └── ConcertModule.kt          # Hilt module (APIs + Repository binding)
├── domain/                        # Domain Layer (pure Kotlin)
│   ├── model/                     # Business entities
│   │   ├── Concert.kt
│   │   ├── Genre.kt
│   │   ├── LocationFilter.kt
│   │   └── SearchSuggestion.kt
│   ├── repository/
│   │   └── ConcertRepository.kt  # Interface
│   └── usecase/                   # Use cases
│       ├── SearchEventsUseCase.kt
│       ├── SearchArtistsUseCase.kt
│       ├── SearchVenuesUseCase.kt
│       ├── SearchCitiesUseCase.kt
│       ├── GetUpcomingArtistEventsUseCase.kt
│       ├── EnrichSetlistWithAlbumsUseCase.kt
│       └── GetGenresUseCase.kt
└── ui/                            # Presentation Layer
    ├── ConcertNavigation.kt      # NavHost + routes
    ├── ConcertViewModel.kt       # Shared ViewModel
    ├── ConcertListScreen.kt      # Main screen
    ├── ConcertDetailScreen.kt    # Concert detail
    ├── ArtistDetailScreen.kt     # Artist detail
    ├── VenueDetailScreen.kt      # Venue detail
    ├── SeeAllScreen.kt           # Full lists
    └── component/
        └── ShimmerConcertCard.kt # Loading placeholder
```

## APIs

### Setlist.fm

Primary source for concerts (past and upcoming setlists).

| Endpoint | Usage |
|----------|-------|
| `GET /1.0/search/setlists` | Search concerts by city, country, artist, year |
| `GET /1.0/artist/{mbid}/setlists` | Past concerts of an artist |
| `GET /1.0/venue/{venueId}/setlists` | Concerts at a venue |
| `GET /1.0/search/artists` | Artist search (suggestions) |
| `GET /1.0/search/venues` | Venue search (suggestions) |
| `GET /1.0/search/cities` | City search (location filter) |

Authentication: `x-api-key` header added via an OkHttp interceptor.

### Deezer

Data enrichment: artist images, genres, albums.

| Endpoint | Usage |
|----------|-------|
| `GET /search/artist` | Artist image by name |
| `GET /artist/{id}/albums` | Artist genre (via album genre_id) |
| `GET /search/track` | Album cover for setlist songs |

No authentication required.

### Bandsintown

Upcoming events for an artist.

| Endpoint | Usage |
|----------|-------|
| `GET /artists/{name}/events` | Upcoming concerts for an artist |

Authentication: `app_id` parameter in the URL.

## Domain Models

### `Concert`

```kotlin
data class Concert(
    val id: String,
    val artistName: String,
    val date: String,                    // Display format ("15 Mar 2026")
    val datetime: LocalDate?,            // For sorting and filtering
    val venue: String,
    val city: String,
    val region: String,
    val country: String,
    val imageUrl: String?,               // Enriched via Deezer
    val imageLargeUrl: String?,
    val lineup: List<String>,
    val ticketUrl: String?,              // Bandsintown link
    val setlist: List<SetlistSong>,
    val genreId: String?,                // Enriched via Deezer
)
```

### `Genre`

14 predefined genres with a keyword-based detection system:

```kotlin
data class Genre(val id: String, val name: String) {
    companion object {
        val ALL: List<Genre>                           // Pop, Rock, Hip-Hop, ...
        val GENRE_KEYWORDS: Map<Int, String>           // Deezer genre_id → genre id
    }
}
```

### `SearchSuggestion`

Sealed class for search suggestions:

```kotlin
sealed class SearchSuggestion(val displayName: String) {
    data class ArtistSuggestion(val artistName: String, val artistMbid: String, val imageUrl: String?)
    data class VenueSuggestion(val venueName: String, val venueId: String, val city: String, ...)
    data class EventSuggestion(val eventTitle: String, val eventId: String, val imageUrl: String?)
}
```

### `LocationFilter`

```kotlin
data class LocationFilter(
    val city: String = "Lyon",           // Default city
    val country: String = "FR",
    val displayName: String = "Lyon, France",
)
```

## ViewModel and State Management

### `ConcertUiState`

```kotlin
sealed interface ConcertUiState {
    data object Loading : ConcertUiState
    data class Success(
        val concerts: List<Concert>,              // Filtered list displayed
        val allConcerts: List<Concert>,            // Raw API list
        val genres: List<Genre>,
        val selectedGenre: Genre?,
        val searchQuery: String,
        val searchSuggestions: List<SearchSuggestion>,
        val isSearchDropdownVisible: Boolean,
        val isLoadingEvents: Boolean,
        val locationFilter: LocationFilter,
        val locationQuery: String,
        val citySuggestions: List<CitySuggestion>,
        // ... fields for detail screens
    ) : ConcertUiState
    data class Error(val message: String) : ConcertUiState
}
```

### Data Flow

```mermaid
sequenceDiagram
    participant U as User
    participant S as Screen
    participant VM as ViewModel
    participant UC as UseCase
    participant R as Repository
    participant API as APIs

    U->>S: Types "Radiohead"
    S->>VM: onSearchQueryChanged("Radiohead")
    Note over VM: debounce 500ms
    VM->>UC: SearchArtistsUseCase("Radiohead")
    UC->>R: searchPerformers("Radiohead")
    R->>API: SetlistFm + Deezer (parallel)
    API-->>R: Results
    R-->>UC: List<ArtistSuggestion>
    UC-->>VM: suggestions
    VM-->>S: UiState.Success(searchSuggestions = [...])
    S-->>U: Dropdown with suggestions

    U->>S: Selects "Radiohead"
    S->>VM: onArtistSuggestionSelected(mbid, name)
    VM->>UC: SearchEventsUseCase(artistMbid = mbid)
    UC->>R: searchEvents(artistMbid = mbid)
    R->>API: Setlist.fm → setlists
    R->>API: Deezer → images (parallel)
    API-->>R: Enriched concerts
    R-->>VM: List<Concert>
    VM-->>S: UiState.Success(concerts = [...])
    S-->>U: Concert list
```

### Debouncing

The ViewModel uses `MutableSharedFlow` + `debounce()` to avoid excessive API calls:

- **Artist/venue search**: 500ms debounce
- **City search**: 300ms debounce

### Filtering

Genre filtering is applied client-side on `allConcerts` using the `genreId` enriched by Deezer. Location filter and search trigger new API calls.

## Filter Persistence

`FilterPreferences` persists the selected genre and location via DataStore:

```kotlin
@Singleton
class FilterPreferences @Inject constructor(
    private val dataStore: DataStore<Preferences>,
) {
    val locationFilter: Flow<LocationFilter>
    val selectedGenre: Flow<Genre?>
    suspend fun setLocationFilter(filter: LocationFilter)
    suspend fun setSelectedGenre(genre: Genre?)
}
```

The `DataStore<Preferences>` instance is provided by `DataStoreModule` from `:core:datastore`.

## Navigation

`ConcertNavHost` defines 7 routes via the `ConcertRoute` object:

| Route | Screen | Parameters |
|-------|--------|------------|
| `concert_list` | `ConcertListScreen` | — |
| `concert_detail/{concertId}` | `ConcertDetailScreen` | `concertId: String` |
| `artist_detail/{artistMbid}` | `ArtistDetailScreen` | `artistMbid: String` |
| `venue_detail/{venueId}` | `VenueDetailScreen` | `venueId: String` |
| `see_all_artists` | `SeeAllArtistsScreen` | — |
| `see_all_venues` | `SeeAllVenuesScreen` | — |
| `see_all_events` | `SeeAllEventsScreen` | — |

Transitions are handled by `FlowNavTransitions` from `:core:navigation`.

A single `ConcertViewModel` is shared across all screens in the feature via `hiltViewModel()` at the `NavHost` level. Navigation data (selected artist, selected venue) is passed through ViewModel methods (`onNavigateToArtistDetail`, `onNavigateToVenueDetail`).

## Dependency Injection

`ConcertModule` provides:

| Provider | Type | Details |
|----------|------|---------|
| `provideJson()` | `Json` | `ignoreUnknownKeys = true` |
| `provideSetlistFmApi()` | `SetlistFmApi` | OkHttp with header interceptor (API key + Accept) + logging |
| `provideDeezerApi()` | `DeezerApi` | Minimal OkHttp |
| `provideBandsintownApi()` | `BandsintownApi` | Minimal OkHttp |

`ConcertBindsModule` binds `ConcertRepositoryImpl` to the `ConcertRepository` interface via `@Binds`.

## Resilience Strategies

- **Try-catch** in the repository: failed API calls return empty lists or default values.
- **In-memory cache** (`ConcurrentHashMap`) for artist images and genres already resolved via Deezer.
- **Parallel calls** (`async`/`await`) to enrich concerts with Deezer data without blocking.
- **Default values** in all DTOs (fields with `= ""`, `= 0`, `= emptyList()`).
