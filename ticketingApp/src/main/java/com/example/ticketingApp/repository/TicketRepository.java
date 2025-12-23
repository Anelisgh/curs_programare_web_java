package com.example.ticketingApp.repository;

import com.example.ticketingApp.model.Ticket;
import com.example.ticketingApp.model.TicketType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.*;
import java.util.*;

@Repository
public interface TicketRepository extends JpaRepository<Ticket, Long> {
    List<Ticket> findByEventDate(LocalDate eventDate);
    List<Ticket> findByEventDateAndEventVenue(
            LocalDate eventDate,
            String eventVenue);
    boolean existsByTicketTypeAndEventDateAndEventVenue(
            TicketType ticketType,
            LocalDate eventDate,
            String eventVenue);
}
