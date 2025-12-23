package com.example.hotel.service;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.Optional;

import com.example.hotel.dto.HotelRequestDTO;
import com.example.hotel.dto.HotelResponseDTO;
import com.example.hotel.exception.RoomNotFoundException;
import com.example.hotel.exception.RoomOccupiedException;
import com.example.hotel.mapper.HotelMapper;
import com.example.hotel.model.*;
import com.example.hotel.repository.HotelRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class HotelServiceTest {

    @Mock
    private HotelRepository hotelRepository;

    @Mock
    private HotelMapper hotelMapper;

    @InjectMocks
    private HotelService hotelService;

    @Test
    void addRoom_ShouldSaveRoom_WhenRoomNumberIsUnique() {
        // Arrange
        HotelRequestDTO requestDTO = new HotelRequestDTO();
        requestDTO.setRoomNumber(101);
        requestDTO.setHotelType(HotelType.SINGLE);
        requestDTO.setHotelComfort(HotelComfort.STANDARD);
        requestDTO.setPricePerNight(100.0);
        requestDTO.setCapacity(2);
        requestDTO.setHotelStatus(HotelStatus.AVAILABLE);
        requestDTO.setDescription("Nice room");

        Hotel hotel = new Hotel();
        hotel.setId(1L);
        hotel.setRoomNumber(101);
        hotel.setHotelType(HotelType.SINGLE);
        hotel.setHotelComfort(HotelComfort.STANDARD);
        hotel.setPricePerNight(100.0);
        hotel.setCapacity(2);
        hotel.setHotelStatus(HotelStatus.AVAILABLE);
        hotel.setDescription("Nice room");

        HotelResponseDTO responseDTO = new HotelResponseDTO();
        responseDTO.setId(1L);
        responseDTO.setRoomNumber(101);
        responseDTO.setHotelType(HotelType.SINGLE);
        responseDTO.setHotelComfort(HotelComfort.STANDARD);
        responseDTO.setPricePerNight(100.0);
        responseDTO.setCapacity(2);
        responseDTO.setHotelStatus(HotelStatus.AVAILABLE);
        responseDTO.setDescription("Nice room");

        when(hotelRepository.existsByRoomNumber(101)).thenReturn(false);
        when(hotelMapper.toEntity(requestDTO)).thenReturn(hotel);
        when(hotelRepository.save(hotel)).thenReturn(hotel);
        when(hotelMapper.toResponse(hotel)).thenReturn(responseDTO);

        // Act
        HotelResponseDTO result = hotelService.addRoom(requestDTO);

        // Assert
        assertNotNull(result);
        assertEquals(101, result.getRoomNumber());
        verify(hotelRepository, times(1)).save(hotel);
    }

    @Test
    void addRoom_ShouldThrowException_WhenRoomNumberIsDuplicate() {
        // Arrange
        HotelRequestDTO requestDTO = new HotelRequestDTO();
        requestDTO.setRoomNumber(101);

        when(hotelRepository.existsByRoomNumber(101)).thenReturn(true);

        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> hotelService.addRoom(requestDTO));
        assertEquals("There is already an item with the same number.", exception.getMessage());
        verify(hotelRepository, never()).save(any());
    }

    @Test
    void deleteRoom_ShouldDeleteRoom_WhenRoomIsAvailable() {
        // Arrange
        Hotel hotel = new Hotel();
        hotel.setId(1L);
        hotel.setHotelStatus(HotelStatus.AVAILABLE);

        when(hotelRepository.findById(1L)).thenReturn(Optional.of(hotel));

        // Act
        hotelService.deleteRoom(1L);

        // Assert
        verify(hotelRepository, times(1)).delete(hotel);
    }

    @Test
    void deleteRoom_ShouldThrowRoomNotFoundException_WhenRoomDoesNotExist() {
        // Arrange
        when(hotelRepository.findById(1L)).thenReturn(Optional.empty());

        // Act & Assert
        RoomNotFoundException exception = assertThrows(RoomNotFoundException.class,
                () -> hotelService.deleteRoom(1L));
        assertEquals("Room not found.", exception.getMessage());
        verify(hotelRepository, never()).delete(any());
    }

    @Test
    void deleteRoom_ShouldThrowRoomOccupiedException_WhenRoomIsOccupied() {
        // Arrange
        Hotel hotel = new Hotel();
        hotel.setId(1L);
        hotel.setHotelStatus(HotelStatus.OCCUPIED);

        when(hotelRepository.findById(1L)).thenReturn(Optional.of(hotel));

        // Act & Assert
        RoomOccupiedException exception = assertThrows(RoomOccupiedException.class,
                () -> hotelService.deleteRoom(1L));
        assertEquals("The room is occupied, it cannot be deleted.", exception.getMessage());
        verify(hotelRepository, never()).delete(any());
    }
}

