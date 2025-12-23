package com.example.ticketingApp.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.Positive;
import java.time.LocalDate;

@Entity
@Table(name="ticket")
public class Ticket {
    @Id // cheie primara
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @Column(name = "event_title", nullable = false, length = 200)
    private String eventTitle;
    @Enumerated(EnumType.STRING)
    @Column(name = "type")
    private TicketType ticketType;
    @Column(name = "event_date", nullable = false)
    private LocalDate eventDate;
    @Column(name = "event_venue", nullable = false, length = 200)
    private String eventVenue;
    @Positive
    @Column(name = "price", nullable = false)
    private double price;

    public Ticket() {
    }
    public Ticket(String eventTitle, TicketType ticketType, LocalDate eventDate, String eventVenue, Double price) {
        this.eventTitle = eventTitle;
        this.ticketType = ticketType;
        this.eventDate = eventDate;
        this.eventVenue = eventVenue;
        this.price = price;
    }
    public Ticket(long id, String eventTitle, TicketType ticketType, LocalDate eventDate, String eventVenue, Double price) {
        this.id = id;
        this.eventTitle = eventTitle;
        this.ticketType = ticketType;
        this.eventDate = eventDate;
        this.eventVenue = eventVenue;
        this.price = price;
    }

    public long getId() {
        return id;
    }

    public void setId(long id){
        this.id = id;
    }

    public String getEventTitle() {
        return eventTitle;
    }

    public void setEventTitle(String eventTitle) {
        this.eventTitle = eventTitle;
    }

    public TicketType getTicketType() {
        return ticketType;
    }

    public void setTicketType(TicketType ticketType) {
        this.ticketType = ticketType;
    }

    public LocalDate getEventDate() {
        return eventDate;
    }

    public void setEventDate(LocalDate eventDate) {
        this.eventDate = eventDate;
    }

    public String getEventVenue() {
        return eventVenue;
    }

    public void setEventVenue(String eventVenue) {
        this.eventVenue = eventVenue;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}
