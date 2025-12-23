package com.example.hotel.model;


import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Positive;

@Entity
@Table(name = "hotel")
public class Hotel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @Column(name = "room_number", nullable = false, unique = true)
    private int roomNumber;
    @Enumerated(EnumType.STRING)
    @Column(name = "type", nullable = false)
    private HotelType hotelType;
    @Enumerated(EnumType.STRING)
    @Column(name = "comfort", nullable = false)
    private HotelComfort hotelComfort;
    @Column(name = "price_per_night", nullable = false)
    @Positive
    private Double pricePerNight;
    @Column(name = "capacity", nullable = false)
    @Positive
    @Max(4)
    private Integer capacity;
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private HotelStatus hotelStatus;
    private String description;

    public Hotel(){}

    public Hotel(long id, int roomNumber, HotelType hotelType, HotelComfort hotelComfort, Double pricePerNight, Integer capacity, HotelStatus hotelStatus, String description) {
        this.id = id;
        this.roomNumber = roomNumber;
        this.hotelType = hotelType;
        this.hotelComfort = hotelComfort;
        this.pricePerNight = pricePerNight;
        this.capacity = capacity;
        this.hotelStatus = hotelStatus;
        this.description = description;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(int roomNumber) {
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
}

