package com.example.hotel.service;

import com.example.hotel.dto.HotelRequestDTO;
import com.example.hotel.dto.HotelResponseDTO;
import com.example.hotel.exception.RoomNotFoundException;
import com.example.hotel.exception.RoomOccupiedException;
import com.example.hotel.mapper.HotelMapper;
import com.example.hotel.model.Hotel;
import com.example.hotel.model.HotelStatus;
import com.example.hotel.repository.HotelRepository;
import org.springframework.stereotype.Service;

@Service
public class HotelService {
    private final HotelRepository hotelRepository;
    private final HotelMapper hotelMapper;

    public HotelService(HotelRepository hotelRepository, HotelMapper hotelMapper) {
        this.hotelRepository = hotelRepository;
        this.hotelMapper = hotelMapper;
    }

    public HotelResponseDTO addRoom(HotelRequestDTO hotelRequestDTO) {
        if (hotelRepository.existsByRoomNumber(hotelRequestDTO.getRoomNumber())) {
            throw new IllegalArgumentException("There is already an item with the same number.");
        }

        Hotel hotel = hotelMapper.toEntity(hotelRequestDTO);
        Hotel savedHotel = hotelRepository.save(hotel);
        return hotelMapper.toResponse(savedHotel);
    }

    public void deleteRoom(long id) {
        Hotel hotel = hotelRepository.findById(id)
                .orElseThrow(() -> new RoomNotFoundException("Room not found."));

        if (hotel.getHotelStatus() != HotelStatus.AVAILABLE) {
            throw new RoomOccupiedException("The room is occupied, it cannot be deleted.");
        }

        hotelRepository.delete(hotel);
    }

}
