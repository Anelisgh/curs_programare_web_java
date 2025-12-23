package com.example.movieInfo.controller;

import com.example.movieInfo.dto.MovieRequest;
import com.example.movieInfo.dto.MovieResponse;
import com.example.movieInfo.dto.MovieUserDetails;
import com.example.movieInfo.model.Movie;
import com.example.movieInfo.model.User;
import com.example.movieInfo.service.MovieService;
import com.example.movieInfo.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/movies")
public class MovieController {
    @Autowired
    private MovieService movieService;
    @Autowired
    private UserService userService;

    @PostMapping("/add")
    public ResponseEntity<MovieResponse> addMovie(@RequestBody @Valid MovieRequest movieRequest) {
        Movie movie = movieService.addMovie(movieRequest);
        MovieResponse response = movieService.getMovieResponse(movie.getId());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/search")
    public ResponseEntity<List<MovieResponse>> searchMovies(@RequestParam(required = false) String title,
                                                            @RequestParam(required = false) String director,
                                                            @RequestParam(required = false) String genre,
                                                            @RequestParam(required = false) String actor) {
        if (title != null) {
            return ResponseEntity.ok(movieService.searchByTitle(title));
        } else if (director != null) {
            return ResponseEntity.ok(movieService.searchByDirector(director));
        } else if (genre != null) {
            return ResponseEntity.ok(movieService.searchByGenre(genre));
        } else if (actor != null) {
            return ResponseEntity.ok(movieService.searchByActors(actor));
        }
        return ResponseEntity.badRequest().build();
    }

    @GetMapping("/sorted-by-year")
    public ResponseEntity<List<MovieResponse>> getAllMoviesSortedByReleaseYear() {
        List<MovieResponse> response = movieService.getAllMoviesSortedByReleaseYear();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/get_details")
    public ResponseEntity<List<MovieUserDetails>> getMovies(@RequestParam Long userId) {
        User user = userService.findById(userId);
        List<MovieUserDetails> response = movieService.getMovies(user);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/all")
    public ResponseEntity<List<MovieResponse>> getAllMovies() {
        List<MovieResponse> response = movieService.getAllMovies();
        return ResponseEntity.ok(response);
    }
}
