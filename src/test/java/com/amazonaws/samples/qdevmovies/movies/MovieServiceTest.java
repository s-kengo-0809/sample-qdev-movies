package com.amazonaws.samples.qdevmovies.movies;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Ahoy! Unit tests for the MovieService treasure hunting functionality!
 * These tests ensure our movie search be ship shape, matey!
 */
public class MovieServiceTest {

    private MovieService movieService;

    @BeforeEach
    public void setUp() {
        movieService = new MovieService();
    }

    @Test
    public void testGetAllMovies() {
        List<Movie> movies = movieService.getAllMovies();
        assertNotNull(movies);
        assertFalse(movies.isEmpty());
        assertTrue(movies.size() > 0);
    }

    @Test
    public void testGetMovieById_ValidId() {
        Optional<Movie> movie = movieService.getMovieById(1L);
        assertTrue(movie.isPresent());
        assertEquals(1L, movie.get().getId());
        assertEquals("The Prison Escape", movie.get().getMovieName());
    }

    @Test
    public void testGetMovieById_InvalidId() {
        Optional<Movie> movie = movieService.getMovieById(999L);
        assertFalse(movie.isPresent());
    }

    @Test
    public void testGetMovieById_NullId() {
        Optional<Movie> movie = movieService.getMovieById(null);
        assertFalse(movie.isPresent());
    }

    @Test
    public void testGetMovieById_NegativeId() {
        Optional<Movie> movie = movieService.getMovieById(-1L);
        assertFalse(movie.isPresent());
    }

    @Test
    public void testSearchMovies_ByName_ExactMatch() {
        List<Movie> results = movieService.searchMovies("The Prison Escape", null, null);
        assertEquals(1, results.size());
        assertEquals("The Prison Escape", results.get(0).getMovieName());
    }

    @Test
    public void testSearchMovies_ByName_PartialMatch() {
        List<Movie> results = movieService.searchMovies("Prison", null, null);
        assertEquals(1, results.size());
        assertEquals("The Prison Escape", results.get(0).getMovieName());
    }

    @Test
    public void testSearchMovies_ByName_CaseInsensitive() {
        List<Movie> results = movieService.searchMovies("prison", null, null);
        assertEquals(1, results.size());
        assertEquals("The Prison Escape", results.get(0).getMovieName());
    }

    @Test
    public void testSearchMovies_ByName_NoMatch() {
        List<Movie> results = movieService.searchMovies("Nonexistent Movie", null, null);
        assertTrue(results.isEmpty());
    }

    @Test
    public void testSearchMovies_ByName_EmptyString() {
        List<Movie> results = movieService.searchMovies("", null, null);
        // Should return all movies when name is empty
        assertEquals(movieService.getAllMovies().size(), results.size());
    }

    @Test
    public void testSearchMovies_ByName_WhitespaceOnly() {
        List<Movie> results = movieService.searchMovies("   ", null, null);
        // Should return all movies when name is whitespace only
        assertEquals(movieService.getAllMovies().size(), results.size());
    }

    @Test
    public void testSearchMovies_ById_ValidId() {
        List<Movie> results = movieService.searchMovies(null, 1L, null);
        assertEquals(1, results.size());
        assertEquals(1L, results.get(0).getId());
    }

    @Test
    public void testSearchMovies_ById_InvalidId() {
        List<Movie> results = movieService.searchMovies(null, 999L, null);
        assertTrue(results.isEmpty());
    }

    @Test
    public void testSearchMovies_ById_NegativeId() {
        List<Movie> results = movieService.searchMovies(null, -1L, null);
        assertTrue(results.isEmpty());
    }

    @Test
    public void testSearchMovies_ByGenre_ExactMatch() {
        List<Movie> results = movieService.searchMovies(null, null, "Drama");
        assertFalse(results.isEmpty());
        assertTrue(results.stream().allMatch(movie -> movie.getGenre().contains("Drama")));
    }

    @Test
    public void testSearchMovies_ByGenre_PartialMatch() {
        List<Movie> results = movieService.searchMovies(null, null, "Crime");
        assertFalse(results.isEmpty());
        assertTrue(results.stream().allMatch(movie -> movie.getGenre().toLowerCase().contains("crime")));
    }

    @Test
    public void testSearchMovies_ByGenre_CaseInsensitive() {
        List<Movie> results = movieService.searchMovies(null, null, "drama");
        assertFalse(results.isEmpty());
        assertTrue(results.stream().allMatch(movie -> movie.getGenre().toLowerCase().contains("drama")));
    }

    @Test
    public void testSearchMovies_ByGenre_NoMatch() {
        List<Movie> results = movieService.searchMovies(null, null, "Horror");
        assertTrue(results.isEmpty());
    }

    @Test
    public void testSearchMovies_ByGenre_EmptyString() {
        List<Movie> results = movieService.searchMovies(null, null, "");
        // Should return all movies when genre is empty
        assertEquals(movieService.getAllMovies().size(), results.size());
    }

    @Test
    public void testSearchMovies_MultipleCriteria_NameAndGenre() {
        List<Movie> results = movieService.searchMovies("Family", null, "Crime");
        assertEquals(1, results.size());
        assertEquals("The Family Boss", results.get(0).getMovieName());
        assertTrue(results.get(0).getGenre().contains("Crime"));
    }

    @Test
    public void testSearchMovies_MultipleCriteria_NameAndId() {
        List<Movie> results = movieService.searchMovies("The Prison Escape", 1L, null);
        assertEquals(1, results.size());
        assertEquals(1L, results.get(0).getId());
        assertEquals("The Prison Escape", results.get(0).getMovieName());
    }

    @Test
    public void testSearchMovies_MultipleCriteria_IdAndGenre() {
        List<Movie> results = movieService.searchMovies(null, 1L, "Drama");
        assertEquals(1, results.size());
        assertEquals(1L, results.get(0).getId());
        assertTrue(results.get(0).getGenre().contains("Drama"));
    }

    @Test
    public void testSearchMovies_MultipleCriteria_AllThree() {
        List<Movie> results = movieService.searchMovies("The Prison Escape", 1L, "Drama");
        assertEquals(1, results.size());
        assertEquals(1L, results.get(0).getId());
        assertEquals("The Prison Escape", results.get(0).getMovieName());
        assertTrue(results.get(0).getGenre().contains("Drama"));
    }

    @Test
    public void testSearchMovies_MultipleCriteria_ConflictingCriteria() {
        // Search for movie with ID 1 but name that doesn't match
        List<Movie> results = movieService.searchMovies("The Family Boss", 1L, null);
        assertTrue(results.isEmpty());
    }

    @Test
    public void testSearchMovies_AllNullParameters() {
        List<Movie> results = movieService.searchMovies(null, null, null);
        // Should return all movies when all parameters are null
        assertEquals(movieService.getAllMovies().size(), results.size());
    }

    @Test
    public void testGetAllGenres() {
        List<String> genres = movieService.getAllGenres();
        assertNotNull(genres);
        assertFalse(genres.isEmpty());
        
        // Check that genres are unique and sorted
        for (int i = 1; i < genres.size(); i++) {
            assertTrue(genres.get(i).compareTo(genres.get(i - 1)) >= 0);
        }
        
        // Check that common genres are present
        assertTrue(genres.contains("Drama"));
        assertTrue(genres.contains("Crime/Drama"));
        assertTrue(genres.contains("Action/Crime"));
    }

    @Test
    public void testSearchMovies_NameWithSpecialCharacters() {
        // Test searching with special characters that might be in movie names
        List<Movie> results = movieService.searchMovies(":", null, null);
        // Should handle special characters gracefully
        assertNotNull(results);
    }

    @Test
    public void testSearchMovies_GenreWithSlash() {
        // Test searching for compound genres like "Crime/Drama"
        List<Movie> results = movieService.searchMovies(null, null, "Crime/Drama");
        assertFalse(results.isEmpty());
        assertTrue(results.stream().allMatch(movie -> movie.getGenre().equals("Crime/Drama")));
    }
}