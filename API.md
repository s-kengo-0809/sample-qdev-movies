# 🏴‍☠️ Movie Treasure Hunt API Documentation

Ahoy, fellow developers! This document provides detailed technical documentation for the Movie Search and Filtering API with pirate language integration.

## 🗺️ API Overview

The Movie Treasure Hunt API provides RESTful endpoints for searching and filtering movie data with a fun pirate theme. All responses include pirate-themed messages while maintaining professional functionality.

### Base URL
```
http://localhost:8080
```

### Content Type
- **Request**: `application/x-www-form-urlencoded` (query parameters)
- **Response**: `application/json`

## 🔍 Search Endpoint

### `GET /movies/search`

**Description**: Search for movie treasures based on multiple criteria with pirate-themed responses.

**Authentication**: None required

**Rate Limiting**: None implemented

### Query Parameters

| Parameter | Type | Required | Description | Example |
|-----------|------|----------|-------------|---------|
| `name` | String | No* | Movie name (case-insensitive partial match) | `Prison`, `family` |
| `id` | Long | No* | Specific movie ID (positive integer) | `1`, `12` |
| `genre` | String | No* | Genre filter (case-insensitive partial match) | `Drama`, `crime` |

**\*Note**: At least one parameter must be provided.

### Search Logic

- **AND Logic**: Multiple criteria are combined using AND logic (intersection)
- **Case Insensitive**: All text searches are case-insensitive
- **Partial Matching**: Name and genre support partial string matching
- **Exact ID Matching**: ID parameter requires exact match

### Response Format

#### Success Response (200 OK)

```json
{
  "success": true,
  "message": "Ahoy! Found 2 movie treasures matching yer search!",
  "results": [
    {
      "id": 1,
      "movieName": "The Prison Escape",
      "director": "John Director",
      "year": 1994,
      "genre": "Drama",
      "description": "Two imprisoned men bond over a number of years, finding solace and eventual redemption through acts of common decency.",
      "duration": 142,
      "imdbRating": 5.0
    }
  ],
  "totalResults": 1,
  "searchCriteria": {
    "name": "Prison"
  }
}
```

#### Empty Results (200 OK)

```json
{
  "success": true,
  "message": "Blimey! No movie treasures found matching yer search, matey. Try different criteria or check yer spelling!",
  "results": [],
  "totalResults": 0,
  "searchCriteria": {
    "name": "Nonexistent"
  }
}
```

#### Bad Request (400)

```json
{
  "success": false,
  "message": "Arrr! Ye need to provide at least one search criterion, matey! Try searchin' by name, id, or genre.",
  "results": [],
  "totalResults": 0
}
```

#### Invalid ID (400)

```json
{
  "success": false,
  "message": "Shiver me timbers! That ID be invalid, ye scallywag! Use a positive number.",
  "results": [],
  "totalResults": 0
}
```

#### Server Error (500)

```json
{
  "success": false,
  "message": "Arrr! Something went wrong with the search, ye landlubber! Try again later.",
  "results": [],
  "totalResults": 0
}
```

## 📊 Response Schema

### Movie Object

```json
{
  "id": "number",           // Unique movie identifier
  "movieName": "string",    // Movie title
  "director": "string",     // Director name
  "year": "number",         // Release year
  "genre": "string",        // Movie genre(s)
  "description": "string",  // Movie description
  "duration": "number",     // Duration in minutes
  "imdbRating": "number"    // Rating (0.0 to 5.0)
}
```

### Search Response Schema

```json
{
  "success": "boolean",           // Operation success status
  "message": "string",            // Pirate-themed response message
  "results": "Movie[]",           // Array of matching movies
  "totalResults": "number",       // Count of results
  "searchCriteria": "object"      // Echo of search parameters used
}
```

## 🧪 Example Requests

### cURL Examples

```bash
# Search by movie name
curl "http://localhost:8080/movies/search?name=Prison"

# Search by genre
curl "http://localhost:8080/movies/search?genre=Drama"

# Search by ID
curl "http://localhost:8080/movies/search?id=1"

# Multiple criteria
curl "http://localhost:8080/movies/search?name=Family&genre=Crime"

# URL encoded spaces
curl "http://localhost:8080/movies/search?name=The%20Prison"
```

### JavaScript/Fetch Examples

```javascript
// Basic search
fetch('/movies/search?name=Prison')
  .then(response => response.json())
  .then(data => {
    console.log('Found treasures:', data.results);
  });

// Multiple criteria with error handling
async function searchMovies(name, genre) {
  try {
    const params = new URLSearchParams();
    if (name) params.append('name', name);
    if (genre) params.append('genre', genre);
    
    const response = await fetch(`/movies/search?${params}`);
    const data = await response.json();
    
    if (data.success) {
      return data.results;
    } else {
      throw new Error(data.message);
    }
  } catch (error) {
    console.error('Search failed:', error);
    return [];
  }
}
```

### Java Examples

```java
// Using RestTemplate
RestTemplate restTemplate = new RestTemplate();
String url = "http://localhost:8080/movies/search?name=Prison";
ResponseEntity<Map> response = restTemplate.getForEntity(url, Map.class);

// Using WebClient (reactive)
WebClient client = WebClient.create("http://localhost:8080");
Mono<SearchResponse> response = client.get()
    .uri(uriBuilder -> uriBuilder
        .path("/movies/search")
        .queryParam("name", "Prison")
        .build())
    .retrieve()
    .bodyToMono(SearchResponse.class);
```

## 🎯 Search Use Cases

### 1. Autocomplete/Typeahead
```javascript
// Debounced search for autocomplete
let searchTimeout;
function handleSearchInput(query) {
  clearTimeout(searchTimeout);
  searchTimeout = setTimeout(() => {
    if (query.length >= 2) {
      fetch(`/movies/search?name=${encodeURIComponent(query)}`)
        .then(response => response.json())
        .then(data => updateSuggestions(data.results));
    }
  }, 300);
}
```

### 2. Advanced Filtering
```javascript
// Filter by multiple criteria
function advancedSearch(filters) {
  const params = new URLSearchParams();
  
  if (filters.name) params.append('name', filters.name);
  if (filters.genre) params.append('genre', filters.genre);
  if (filters.id) params.append('id', filters.id);
  
  return fetch(`/movies/search?${params}`)
    .then(response => response.json());
}
```

### 3. Genre-based Browsing
```javascript
// Get all movies of a specific genre
function getMoviesByGenre(genre) {
  return fetch(`/movies/search?genre=${encodeURIComponent(genre)}`)
    .then(response => response.json())
    .then(data => data.results);
}
```

## 🚨 Error Handling

### Client-Side Error Handling

```javascript
async function safeMovieSearch(criteria) {
  try {
    const response = await fetch('/movies/search?' + new URLSearchParams(criteria));
    const data = await response.json();
    
    if (!response.ok) {
      throw new Error(`HTTP ${response.status}: ${data.message}`);
    }
    
    if (!data.success) {
      throw new Error(data.message);
    }
    
    return data.results;
  } catch (error) {
    console.error('Search error:', error.message);
    // Show user-friendly error message
    showErrorMessage('Arrr! Search failed, matey. Try again!');
    return [];
  }
}
```

### Common Error Scenarios

1. **No Search Criteria**: User submits empty form
2. **Invalid ID**: User enters negative or non-numeric ID
3. **Network Issues**: Server unavailable or timeout
4. **Server Errors**: Internal application errors

## 🔧 Performance Considerations

### Response Times
- **Typical**: < 50ms for most searches
- **Complex**: < 200ms for multiple criteria
- **Large Results**: < 100ms for full dataset (12 movies)

### Optimization Tips
1. **Client-side caching**: Cache results for repeated searches
2. **Debouncing**: Delay search requests during typing
3. **Pagination**: Not currently implemented but recommended for larger datasets

### Memory Usage
- **In-memory search**: All movies loaded at startup
- **Memory footprint**: ~2KB for movie data
- **Concurrent requests**: No state stored between requests

## 🧪 Testing the API

### Manual Testing

```bash
# Test valid searches
curl "http://localhost:8080/movies/search?name=Prison"
curl "http://localhost:8080/movies/search?genre=Drama"
curl "http://localhost:8080/movies/search?id=1"

# Test error conditions
curl "http://localhost:8080/movies/search"  # No parameters
curl "http://localhost:8080/movies/search?id=-1"  # Invalid ID
curl "http://localhost:8080/movies/search?name="  # Empty name
```

### Automated Testing

The API includes comprehensive unit tests:

- **MovieServiceTest**: Tests search logic and edge cases
- **MoviesControllerTest**: Tests HTTP endpoints and error handling

Run tests:
```bash
mvn test -Dtest=MovieServiceTest
mvn test -Dtest=MoviesControllerTest
```

## 🏴‍☠️ Pirate Language Reference

### Success Messages
- `"Ahoy! Found X movie treasure(s) matching yer search!"`
- `"Blimey! No movie treasures found matching yer search, matey."`

### Error Messages
- `"Arrr! Ye need to provide at least one search criterion, matey!"`
- `"Shiver me timbers! That ID be invalid, ye scallywag!"`
- `"Arrr! Something went wrong with the search, ye landlubber!"`

### UI Labels (HTML Interface)
- Movie Name → "🎬 Movie Name"
- Genre → "🎭 Genre" / "Treasure Type"
- Director → "Captain"
- Search Button → "🔍 Search Treasures!"
- Clear Button → "🧹 Clear Search"

## 📈 Future Enhancements

### Planned Features
1. **Pagination**: Support for large movie collections
2. **Sorting**: Sort results by rating, year, or name
3. **Advanced Filters**: Rating range, year range, duration filters
4. **Fuzzy Search**: Handle typos and similar spellings
5. **Search History**: Remember recent searches

### API Versioning
Currently at version 1.0. Future versions will maintain backward compatibility.

---

*Arrr! This API documentation be as complete as a treasure map, matey! Happy coding! 🏴‍☠️*