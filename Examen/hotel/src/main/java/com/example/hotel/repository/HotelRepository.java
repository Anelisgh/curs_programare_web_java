package com.example.hotel.repository;

import com.example.hotel.model.Hotel;
import com.example.hotel.model.HotelStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface HotelRepository extends JpaRepository<Hotel, Long> {
    boolean existsByRoomNumber(int roomNumber);
    Optional<Hotel> findByIdAndHotelStatus(long id, HotelStatus hotelStatus);
}

