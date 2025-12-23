package com.example.hotel.dto;

import com.example.hotel.model.*;
import jakarta.validation.constraints.*;

public class HotelRequestDTO {
    @NotNull
    @Positive
    private Integer roomNumber;
    @NotNull
    private HotelType hotelType;
    @NotNull
    private HotelComfort hotelComfort;
    @NotNull
    @Positive
    private Double pricePerNight;
    @NotNull
    @Positive
    @Max(4)
    private Integer capacity;
    @NotNull
    private HotelStatus hotelStatus;
    private String description;

    public HotelRequestDTO(){}

    public HotelRequestDTO(Integer roomNumber, HotelType hotelType, HotelComfort hotelComfort, Double pricePerNight, Integer capacity, HotelStatus hotelStatus, String description) {
        this.roomNumber = roomNumber;
        this.hotelType = hotelType;
        this.hotelComfort = hotelComfort;
        this.pricePerNight = pricePerNight;
        this.capacity = capacity;
        this.hotelStatus = hotelStatus;
        this.description = description;
    }

    @Positive
    public Integer getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(@Positive Integer roomNumber) {
        this.roomNumber = roomNumber;
    }

    public HotelType getHotelType() {
        return hotelType;
    }

    public void setHotelType(HotelType hotelType) {
        this.hotelType = hotelType;
    }

    public HotelComfort getHotelComfort() {
        return hotelComfort;
    }

    public void setHotelComfort(HotelComfort hotelComfort) {
        this.hotelComfort = hotelComfort;
    }

    public @Positive Double getPricePerNight() {
        return pricePerNight;
    }

    public void setPricePerNight(@Positive Double pricePerNight) {
        this.pricePerNight = pricePerNight;
    }

    public @Positive @Max(4) Integer getCapacity() {
        return capacity;
    }

    public void setCapacity(@Positive @Max(4) Integer capacity) {
        this.capacity = capacity;
    }

    public HotelStatus getHotelStatus() {
        return hotelStatus;
    }

    public void setHotelStatus(HotelStatus hotelStatus) {
        this.hotelStatus = hotelStatus;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    // Getters and setters
}


