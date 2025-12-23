package com.example.movieInfo.service;

import com.example.movieInfo.dto.WatchlistRequest;
import com.example.movieInfo.dto.WatchlistResponse;
import com.example.movieInfo.exception.ResourceNotFoundException;
import com.example.movieInfo.mapper.WatchlistMapper;
import com.example.movieInfo.model.Movie;
import com.example.movieInfo.model.User;
import com.example.movieInfo.model.Watchlist;
import com.example.movieInfo.repository.MovieRepository;
import com.example.movieInfo.repository.UserRepository;
import com.example.movieInfo.repository.WatchlistRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Set;
import java.util.stream.Collectors;

@Service
public class WatchlistService {
    @Autowired
    private WatchlistRepository watchlistRepository;
    @Autowired
    private MovieRepository movieRepository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private WatchlistMapper watchlistMapper;

    public WatchlistResponse createWatchlist(WatchlistRequest watchlistRequest) {
        User user = userRepository.findById(watchlistRequest.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + watchlistRequest.getUserId()));
        Set<Movie> movies = watchlistRequest.getMovieIds().stream()
                .map(movieId -> movieRepository.findById(movieId)
                        .orElseThrow(() -> new ResourceNotFoundException("Movie not found with id: " + movieId)))
                .collect(Collectors.toSet());
        Watchlist watchlist = new Watchlist(watchlistRequest.getName(), user, movies);
        Watchlist savedWatchlist = watchlistRepository.save(watchlist);
        return watchlistMapper.toResponseDTO(savedWatchlist);
    }

    public WatchlistResponse getWatchlistById(Long id) {
        Watchlist watchlist = watchlistRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Watchlist not found with id: " + id));
        return watchlistMapper.toResponseDTO(watchlist);
    }

    public WatchlistResponse updateWatchlist(Long id, WatchlistRequest watchlistRequest) {
        Watchlist existingWatchlist = watchlistRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Watchlist not found with id: " + id));
        existingWatchlist.setName(watchlistRequest.getName());
        User user = userRepository.findById(watchlistRequest.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + watchlistRequest.getUserId()));
        existingWatchlist.setUser(user);
        Set<Movie> movies = watchlistRequest.getMovieIds().stream()
                .map(movieId -> movieRepository.findById(movieId)
                        .orElseThrow(() -> new ResourceNotFoundException("Movie not found with id: " + movieId)))
                .collect(Collectors.toSet());
        existingWatchlist.setMovies(movies);
        Watchlist updatedWatchlist = watchlistRepository.save(existingWatchlist);
        return watchlistMapper.toResponseDTO(updatedWatchlist);
    }

    public void deleteWatchlist(Long id) {
        Watchlist watchlist = watchlistRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Watchlist not found with id: " + id));
        watchlistRepository.delete(watchlist);
    }
}
