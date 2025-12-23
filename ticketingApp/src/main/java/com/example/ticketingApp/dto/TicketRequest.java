package com.example.ticketingApp.dto;
import com.example.ticketingApp.model.TicketType;
import jakarta.validation.constraints.*;
import java.time.LocalDate;

public class TicketRequest {
    @NotNull
    @Size(max=200)
    private String eventTitle;
    @NotNull
    private TicketType type;
    @NotNull
    @FutureOrPresent
    private LocalDate eventDate;
    @NotNull
    @Size(max=200)
    private String eventVenue;
    @NotNull
    @Positive
    private double price;

    public TicketRequest(String eventTitle, TicketType type, LocalDate eventDate, String eventVenue, double price){
        this.eventTitle = eventTitle;
        this.type = type;
        this.eventDate = eventDate;
        this.eventVenue = eventVenue;
        this.price = price;
    }


    public String getEventTitle() {
        return eventTitle;
    }

    public void setEventTitle(String eventTitle) {
        this.eventTitle = eventTitle;
    }

    public TicketType getType() {
        return type;
    }

    public void setType(TicketType type) {
        this.type = type;
    }

    public String getEventVenue() {
        return eventVenue;
    }

    public void setEventVenue(String eventVenue) {
        this.eventVenue = eventVenue;
    }

    public LocalDate getEventDate() {
        return eventDate;
    }

    public void setEventDate(LocalDate eventDate) {
        this.eventDate = eventDate;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}
