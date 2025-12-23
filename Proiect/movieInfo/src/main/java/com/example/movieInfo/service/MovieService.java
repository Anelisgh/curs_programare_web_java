package com.example.movieInfo.service;

import com.example.movieInfo.dto.MovieRequest;
import com.example.movieInfo.dto.MovieResponse;
import com.example.movieInfo.dto.MovieUserDetails;
import com.example.movieInfo.exception.ResourceNotFoundException;
import com.example.movieInfo.mapper.MovieDetailsMapper;
import com.example.movieInfo.mapper.MovieMapper;
import com.example.movieInfo.model.Actor;
import com.example.movieInfo.model.Genre;
import com.example.movieInfo.model.Movie;
import com.example.movieInfo.model.User;
import com.example.movieInfo.repository.ActorRepository;
import com.example.movieInfo.repository.MovieRepository;
import com.example.movieInfo.repository.WatchedMovieRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class MovieService {
    @Autowired
    private MovieRepository movieRepository;
    @Autowired
    private ActorRepository actorRepository;
    @Autowired
    private MovieMapper movieMapper;
    @Autowired
    private WatchedMovieRepository watchedMovieRepository;
    @Autowired
    private MovieDetailsMapper movieDetailsMapper;

    public Movie findById(Long id) {
        return movieRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Movie not found with ID: " + id));
    }

    public MovieResponse getMovieResponse(Long id) {
        Movie movie = movieRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Movie not found with ID: " + id));
        return movieMapper.toResponse(movie);
    }

    public Movie addMovie(MovieRequest movieRequest) {
        Movie movie = movieMapper.toEntity(movieRequest);
        return movieRepository.save(movie);
    }

    public List<MovieResponse> searchByTitle(String title) {
        List<Movie> movies = movieRepository.findByTitleContainingIgnoreCase(title);
        if (movies.isEmpty()) {
            throw new ResourceNotFoundException("No movies found with title containing: " + title);
        }
        return movies.stream()
                .map(movieMapper::toResponse)
                .collect(Collectors.toList());
    }

    public List<MovieResponse> searchByDirector(String director) {
        List<Movie> movies = movieRepository.findByDirectorNameContainingIgnoreCase(director);
        return movies.stream()
                .map(movieMapper::toResponse)
                .collect(Collectors.toList());
    }

    public List<MovieResponse> searchByGenre(String genre) {
        Genre genreEnum = Genre.valueOf(genre.toUpperCase());
        List<Movie> movies = movieRepository.findByGenre(genreEnum);
        return movies.stream()
                .map(movieMapper::toResponse)
                .collect(Collectors.toList());
    }

    public List<MovieResponse> searchByActors(String actorNames) {
        String[] actorArray = actorNames.split(",");
        Set<Actor> actors = new HashSet<>();

        for (String actorName : actorArray) {
            Actor actor = actorRepository.findByName(actorName.trim());
            if (actor != null) {
                actors.add(actor);
            }
        }
        List<Movie> movies = movieRepository.findByActorsIn(actors);
        return movies.stream()
                .map(movieMapper::toResponse)
                .collect(Collectors.toList());
    }

    public List<MovieResponse> getAllMoviesSortedByReleaseYear() {
        List<Movie> movies = movieRepository.findAll();
        return movies.stream()
                .sorted((m1, m2) -> m1.getReleaseYear().compareTo(m2.getReleaseYear()))
                .map(movieMapper::toResponse)
                .collect(Collectors.toList());
    }

    public boolean isMovieWatchedByUser(Movie movie, User user) {
        return watchedMovieRepository.findByUserAndMovie(user, movie).isPresent();
    }

    public List<MovieUserDetails> getMovies(User user) {
        List<Movie> movies = movieRepository.findAll();
        return movies.stream()
                .map(movie -> {
                    MovieUserDetails dto = movieDetailsMapper.toDetailsDTO(movie);
                    dto.setWatched(mapWatchedStatus(movie, user));
                    return dto;
                })
                .collect(Collectors.toList());
    }

    public List<MovieResponse> getAllMovies() {
        List<Movie> movies = movieRepository.findAll();
        return movies.stream()
                .map(movieMapper::toResponse)
                .collect(Collectors.toList());
    }

    private boolean mapWatchedStatus(Movie movie, User user) {
        return watchedMovieRepository.findByUserAndMovie(user, movie).isPresent();
    }
}
