package com.example.movieInfo.repository;

import com.example.movieInfo.model.Watchlist;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface WatchlistRepository extends JpaRepository<Watchlist, Long>{
    List<Watchlist> findByUserId(Long userId);
}
