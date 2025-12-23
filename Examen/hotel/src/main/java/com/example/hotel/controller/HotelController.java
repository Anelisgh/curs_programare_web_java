package com.example.hotel.controller;


import com.example.hotel.dto.HotelRequestDTO;
import com.example.hotel.dto.HotelResponseDTO;
import com.example.hotel.exception.RoomNotFoundException;
import com.example.hotel.exception.RoomOccupiedException;
import com.example.hotel.mapper.HotelMapper;
import com.example.hotel.service.HotelService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/hotels")
@Validated
public class HotelController {
    private final HotelService hotelService;

    public HotelController(HotelService hotelService){
        this.hotelService = hotelService;
    }

    @PostMapping("/rooms")
    public ResponseEntity<?> addRoom(@Valid @RequestBody HotelRequestDTO hotelRequestDTO) {
        try {
            HotelResponseDTO hotelResponseDTO = hotelService.addRoom(hotelRequestDTO);
            return new ResponseEntity<>(hotelResponseDTO, HttpStatus.CREATED);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    @DeleteMapping("/rooms/{id}")
    public ResponseEntity<String> deleteRoom(@PathVariable long id) {
        try {
            hotelService.deleteRoom(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (RoomOccupiedException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.CONFLICT);
        } catch (RoomNotFoundException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

}

