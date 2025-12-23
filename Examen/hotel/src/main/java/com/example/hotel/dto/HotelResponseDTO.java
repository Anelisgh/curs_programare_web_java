package com.example.hotel.dto;

import com.example.hotel.model.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class HotelResponseDTO {
    private long id;
    @Positive
    private Integer roomNumber;
    private HotelType hotelType;
    private HotelComfort hotelComfort;
    @Positive
    private Double pricePerNight;
    @Positive
    @Max(4)
    private Integer capacity;
    private HotelStatus hotelStatus;
    @NotNull
    private String description;

    public HotelResponseDTO(){}

    public HotelResponseDTO(long id, Integer roomNumber, HotelType hotelType, HotelComfort hotelComfort, Double pricePerNight, Integer capacity, HotelStatus hotelStatus, String description) {
        this.id = id;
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

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }
}

