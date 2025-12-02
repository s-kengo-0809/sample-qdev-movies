package com.amazonaws.samples.qdevmovies.movies;

import com.amazonaws.samples.qdevmovies.utils.MovieIconUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Controller
public class MoviesController {
    private static final Logger logger = LogManager.getLogger(MoviesController.class);

    @Autowired
    private MovieService movieService;

    @Autowired
    private ReviewService reviewService;

    @GetMapping("/movies")
    public String getMovies(org.springframework.ui.Model model) {
        logger.info("Ahoy! Fetching all movie treasures for display");
        model.addAttribute("movies", movieService.getAllMovies());
        model.addAttribute("genres", movieService.getAllGenres());
        return "movies";
    }

    @GetMapping("/movies/search")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> searchMovies(
            @RequestParam(value = "name", required = false) String name,
            @RequestParam(value = "id", required = false) Long id,
            @RequestParam(value = "genre", required = false) String genre) {
        
        logger.info("Ahoy matey! Searching for movie treasures with criteria - name: {}, id: {}, genre: {}", name, id, genre);
        
        Map<String, Object> response = new HashMap<>();
        
        try {
            // Validate that at least one search parameter is provided
            if ((name == null || name.trim().isEmpty()) && 
                (id == null) && 
                (genre == null || genre.trim().isEmpty())) {
                
                response.put("success", false);
                response.put("message", "Arrr! Ye need to provide at least one search criterion, matey! Try searchin' by name, id, or genre.");
                response.put("results", movieService.getAllMovies());
                response.put("totalResults", movieService.getAllMovies().size());
                return ResponseEntity.badRequest().body(response);
            }
            
            // Validate ID parameter if provided
            if (id != null && id <= 0) {
                response.put("success", false);
                response.put("message", "Shiver me timbers! That ID be invalid, ye scallywag! Use a positive number.");
                response.put("results", List.of());
                response.put("totalResults", 0);
                return ResponseEntity.badRequest().body(response);
            }
            
            List<Movie> searchResults = movieService.searchMovies(name, id, genre);
            
            response.put("success", true);
            response.put("results", searchResults);
            response.put("totalResults", searchResults.size());
            
            if (searchResults.isEmpty()) {
                response.put("message", "Blimey! No movie treasures found matching yer search, matey. Try different criteria or check yer spelling!");
            } else {
                response.put("message", String.format("Ahoy! Found %d movie treasure%s matching yer search!", 
                    searchResults.size(), searchResults.size() == 1 ? "" : "s"));
            }
            
            // Add search criteria to response for reference
            Map<String, Object> searchCriteria = new HashMap<>();
            if (name != null && !name.trim().isEmpty()) searchCriteria.put("name", name.trim());
            if (id != null) searchCriteria.put("id", id);
            if (genre != null && !genre.trim().isEmpty()) searchCriteria.put("genre", genre.trim());
            response.put("searchCriteria", searchCriteria);
            
            return ResponseEntity.ok(response);
            
        } catch (Exception e) {
            logger.error("Batten down the hatches! Error occurred during movie search: {}", e.getMessage(), e);
            response.put("success", false);
            response.put("message", "Arrr! Something went wrong with the search, ye landlubber! Try again later.");
            response.put("results", List.of());
            response.put("totalResults", 0);
            return ResponseEntity.internalServerError().body(response);
        }
    }

    @GetMapping("/movies/{id}/details")
    public String getMovieDetails(@PathVariable("id") Long movieId, org.springframework.ui.Model model) {
        logger.info("Fetching details for movie ID: {}", movieId);
        
        Optional<Movie> movieOpt = movieService.getMovieById(movieId);
        if (!movieOpt.isPresent()) {
            logger.warn("Movie with ID {} not found", movieId);
            model.addAttribute("title", "Movie Not Found");
            model.addAttribute("message", "Movie with ID " + movieId + " was not found.");
            return "error";
        }
        
        Movie movie = movieOpt.get();
        model.addAttribute("movie", movie);
        model.addAttribute("movieIcon", MovieIconUtils.getMovieIcon(movie.getMovieName()));
        model.addAttribute("allReviews", reviewService.getReviewsForMovie(movie.getId()));
        
        return "movie-details";
    }
}