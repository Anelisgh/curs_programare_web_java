package com.example.ticketingApp.service;

import com.example.ticketingApp.dto.TicketRequest;
import com.example.ticketingApp.dto.TicketResponse;
import com.example.ticketingApp.exception.TicketAlreadyExistsException;
import com.example.ticketingApp.mapper.TicketMapper;
import com.example.ticketingApp.model.Ticket;
import com.example.ticketingApp.model.TicketType;
import com.example.ticketingApp.repository.TicketRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class TicketService {
    private final TicketRepository ticketRepository;
    private final TicketMapper ticketMapper;

    public TicketService(TicketRepository ticketRepository, TicketMapper ticketMapper) {
        this.ticketRepository = ticketRepository;
        this.ticketMapper = ticketMapper;
    }

    public TicketResponse create(TicketRequest ticketRequest) {
        Ticket ticket = ticketMapper.toEntity(ticketRequest);
        if (ticket.getTicketType() == TicketType.SPORT_COMPETITION &&
                ticketRepository.existsByTicketTypeAndEventDateAndEventVenue(
                        ticket.getTicketType(),
                        ticket.getEventDate(),
                        ticket.getEventVenue())) {
            throw new TicketAlreadyExistsException("There is already a sport competition on the same date and venue");
        }

        Ticket savedTicket = ticketRepository.save(ticket);
        return ticketMapper.toResponse(savedTicket);
    }

    public List<TicketResponse> getTickets(LocalDate eventDate, String eventVenue) {
        List<Ticket> tickets;

        if (eventVenue != null && !eventVenue.isEmpty()) {
            tickets = ticketRepository.findByEventDateAndEventVenue(eventDate, eventVenue);
        } else if (eventDate != null) {
            tickets = ticketRepository.findByEventDate(eventDate);
        } else {
            tickets = ticketRepository.findAll();
        }

        return tickets.stream()
                .map(ticketMapper::toResponse)
                .collect(Collectors.toList());
    }

    public List<TicketResponse> getAllTickets() {
        List<Ticket> tickets = ticketRepository.findAll();
        return tickets.stream()
                .map(ticketMapper::toResponse)
                .collect(Collectors.toList());
    }
}
