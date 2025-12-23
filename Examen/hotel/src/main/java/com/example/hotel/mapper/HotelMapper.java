package com.example.hotel.mapper;

import com.example.hotel.dto.*;
import com.example.hotel.model.Hotel;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface HotelMapper {
    Hotel toEntity (HotelRequestDTO hotelRequestDTO);
    HotelResponseDTO toResponse (Hotel hotel);
}
