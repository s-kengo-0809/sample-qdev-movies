# 🏴‍☠️ Movie Treasure Service - Spring Boot Demo Application

Ahoy matey! A swashbuckling movie catalog web application built with Spring Boot, demonstrating Java application development best practices with a pirate twist!

## ⚓ Features

- **Movie Treasure Catalog**: Browse 12 classic movie treasures with detailed information
- **Movie Treasure Details**: View comprehensive information including captain (director), year, treasure type (genre), duration, and description
- **Customer Reviews**: Each movie includes authentic customer reviews with ratings and avatars
- **🔍 Movie Treasure Hunt (Search & Filter)**: Search for your perfect movie treasure by name, ID, or genre with our pirate-themed search interface
- **Responsive Design**: Mobile-first design that works on all devices, from ship to shore
- **Modern Pirate UI**: Dark theme with gradient backgrounds, smooth animations, and pirate language throughout

## 🛠️ Technology Stack

- **Java 8**
- **Spring Boot 2.7.18**
- **Maven** for dependency management
- **Thymeleaf** for templating
- **Log4j 2.20.0**
- **JUnit 5.8.2**
- **JSON** for data parsing

## 🚀 Quick Start

### Prerequisites

- Java 8 or higher
- Maven 3.6+

### Run the Application

```bash
git clone https://github.com/<youruser>/sample-qdev-movies.git
cd sample-qdev-movies
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

### Access the Application

- **Movie Treasure List**: http://localhost:8080/movies
- **Movie Treasure Details**: http://localhost:8080/movies/{id}/details (where {id} is 1-12)
- **Search API**: http://localhost:8080/movies/search (REST endpoint)

## 🏴‍☠️ Building for Production

```bash
mvn clean package
java -jar target/sample-qdev-movies-0.1.0.jar
```

## 📁 Project Structure

```
src/
├── main/
│   ├── java/
│   │   └── com/amazonaws/samples/qdevmovies/
│   │       ├── movies/
│   │       │   ├── MoviesApplication.java    # Main Spring Boot application
│   │       │   ├── MoviesController.java     # REST controller for movie endpoints
│   │       │   ├── MovieService.java         # Business logic for movie operations
│   │       │   ├── Movie.java                # Movie data model
│   │       │   ├── Review.java               # Review data model
│   │       │   └── ReviewService.java        # Review business logic
│   │       └── utils/
│   │           ├── MovieIconUtils.java       # Movie icon utilities
│   │           └── MovieUtils.java           # Movie validation utilities
│   └── resources/
│       ├── templates/
│       │   ├── movies.html                   # Main movie listing with search
│       │   └── movie-details.html            # Movie details page
│       ├── static/css/                       # Stylesheets
│       ├── application.yml                   # Application configuration
│       ├── movies.json                       # Movie treasure data
│       ├── mock-reviews.json                 # Mock review data
│       └── log4j2.xml                        # Logging configuration
└── test/                                     # Unit tests
    └── java/
        └── com/amazonaws/samples/qdevmovies/movies/
            ├── MovieServiceTest.java         # Service layer tests
            ├── MoviesControllerTest.java     # Controller tests
            └── MovieTest.java                # Model tests
```

## 🗺️ API Endpoints

### Get All Movie Treasures
```
GET /movies
```
Returns an HTML page displaying all movie treasures with ratings, basic information, and a search form with pirate language.

**Features:**
- Interactive search form with pirate-themed labels
- Real-time search results
- Genre dropdown populated from available movies
- Pirate language throughout the interface

### Get Movie Treasure Details
```
GET /movies/{id}/details
```
Returns an HTML page with detailed movie information and customer reviews.

**Parameters:**
- `id` (path parameter): Movie ID (1-12)

**Example:**
```
http://localhost:8080/movies/1/details
```

### 🔍 Search Movie Treasures (NEW!)
```
GET /movies/search
```
**Arrr! This be the treasure hunting endpoint, matey!**

Returns JSON response with filtered movie results based on search criteria.

**Query Parameters:**
- `name` (optional): Movie name to search for (case-insensitive partial match)
- `id` (optional): Specific movie ID to find (must be positive integer)
- `genre` (optional): Genre to filter by (case-insensitive partial match)

**Note:** At least one search parameter must be provided, ye scallywag!

**Examples:**
```bash
# Search by movie name
http://localhost:8080/movies/search?name=Prison

# Search by genre
http://localhost:8080/movies/search?genre=Drama

# Search by ID
http://localhost:8080/movies/search?id=1

# Multiple criteria (AND logic)
http://localhost:8080/movies/search?name=Family&genre=Crime

# Case-insensitive search
http://localhost:8080/movies/search?name=prison&genre=drama
```

**Response Format:**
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
      "description": "Two imprisoned men bond over a number of years...",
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

**Error Responses:**
- **400 Bad Request**: When no search criteria provided or invalid ID
- **500 Internal Server Error**: When something goes wrong with the search

**Pirate Error Messages:**
- `"Arrr! Ye need to provide at least one search criterion, matey!"`
- `"Shiver me timbers! That ID be invalid, ye scallywag!"`
- `"Blimey! No movie treasures found matching yer search, matey."`

## 🧪 Testing

Run all tests:
```bash
mvn test
```

Run specific test classes:
```bash
# Test the movie service treasure hunting functionality
mvn test -Dtest=MovieServiceTest

# Test the controller search endpoints
mvn test -Dtest=MoviesControllerTest
```

**Test Coverage:**
- **MovieServiceTest**: Comprehensive tests for search functionality including edge cases
- **MoviesControllerTest**: Tests for REST endpoints with pirate language validation
- **MovieTest**: Basic model validation tests

## 🔧 Troubleshooting

### Port 8080 already in use

Run on a different port:
```bash
mvn spring-boot:run -Dspring-boot.run.arguments=--server.port=8081
```

### Build failures

Clean and rebuild:
```bash
mvn clean compile
```

### Search not working

1. Check that JavaScript is enabled in your browser
2. Verify the search endpoint is accessible: `http://localhost:8080/movies/search?name=test`
3. Check browser console for any JavaScript errors

### Pirate language not displaying

Ensure your browser supports UTF-8 encoding for proper display of pirate emojis and special characters.

## 🎯 Usage Examples

### Basic Search Operations

1. **Search by Movie Name:**
   - Enter "Prison" in the movie name field
   - Click "🔍 Search Treasures!"
   - Results will show "The Prison Escape"

2. **Search by Genre:**
   - Select "Drama" from the genre dropdown
   - Click search to see all drama movies

3. **Search by ID:**
   - Enter "1" in the Movie ID field
   - Get the specific movie with ID 1

4. **Clear Search:**
   - Click "🧹 Clear Search" to reset and show all movies

### Advanced Search Features

- **Case-insensitive**: Search for "prison" or "PRISON" - both work!
- **Partial matching**: Search "Fam" to find "The Family Boss"
- **Multiple criteria**: Combine name and genre for precise results
- **Real-time feedback**: Get pirate-themed messages for all operations

## 🤝 Contributing

This project is designed as a demonstration application. Feel free to:
- Add more movie treasures to the catalog
- Enhance the pirate UI/UX with more nautical themes
- Add new search features like rating-based filtering
- Improve the responsive design for mobile pirates
- Add more pirate language and expressions

**Development Guidelines:**
- Maintain pirate language consistency in user-facing messages
- Follow existing code patterns for new features
- Add comprehensive unit tests for new functionality
- Update documentation with pirate-themed examples

## 📜 License

This sample code is licensed under the MIT-0 License. See the LICENSE file.

---

*Arrr! May fair winds fill yer sails as ye explore these movie treasures, matey! 🏴‍☠️*
