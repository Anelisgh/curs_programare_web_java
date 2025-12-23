package com.example.ticketingApp.service;

import com.example.ticketingApp.dto.TicketRequest;
import com.example.ticketingApp.dto.TicketResponse;
import com.example.ticketingApp.exception.TicketAlreadyExistsException;
import com.example.ticketingApp.mapper.TicketMapper;
import com.example.ticketingApp.model.Ticket;
import com.example.ticketingApp.model.TicketType;
import com.example.ticketingApp.repository.TicketRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

class TicketServiceTest {

    @Mock
    private TicketRepository ticketRepository;

    @Mock
    private TicketMapper ticketMapper;

    @InjectMocks
    private TicketService ticketService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testCreate_Success() {
        TicketRequest ticketRequest = new TicketRequest("Event", TicketType.CONCERT, LocalDate.of(2024, 12, 25), "Venue", 100.0);
        Ticket ticket = new Ticket("Event", TicketType.CONCERT, LocalDate.of(2024, 12, 25), "Venue", 100.0);

        when(ticketMapper.toEntity(any(TicketRequest.class))).thenReturn(ticket);
        when(ticketMapper.toResponse(any(Ticket.class))).thenReturn(new TicketResponse("Event", TicketType.CONCERT, LocalDate.of(2024, 12, 25), "Venue", 100.0));
        when(ticketRepository.save(any(Ticket.class))).thenReturn(ticket);

        TicketResponse response = ticketService.create(ticketRequest);

        assertNotNull(response);
        assertEquals("Event", response.getEventTitle());
    }

    @Test
    void testCreate_DuplicateSportCompetition() {
        TicketRequest ticketRequest = new TicketRequest("Event", TicketType.SPORT_COMPETITION, LocalDate.of(2024, 12, 25), "Venue", 100.0);
        Ticket ticket = new Ticket("Event", TicketType.SPORT_COMPETITION, LocalDate.of(2024, 12, 25), "Venue", 100.0);

        when(ticketMapper.toEntity(any(TicketRequest.class))).thenReturn(ticket);
        when(ticketRepository.existsByTicketTypeAndEventDateAndEventVenue(any(TicketType.class), any(LocalDate.class), anyString())).thenReturn(true);

        Exception exception = assertThrows(TicketAlreadyExistsException.class, () -> {
            ticketService.create(ticketRequest);
        });

        String expectedMessage = "There is already a sport competition on the same date and venue";
        String actualMessage = exception.getMessage();

        assertTrue(actualMessage.contains(expectedMessage));
    }

    @Test
    void testGetTickets_WithFilters() {
        List<Ticket> tickets = new ArrayList<>();
        tickets.add(new Ticket("Event", TicketType.CONCERT, LocalDate.of(2024, 12, 25), "Venue", 100.0));
        when(ticketRepository.findByEventDateAndEventVenue(any(LocalDate.class), anyString())).thenReturn(tickets);
        when(ticketMapper.toResponse(any(Ticket.class))).thenReturn(new TicketResponse("Event", TicketType.CONCERT, LocalDate.of(2024, 12, 25), "Venue", 100.0));

        List<TicketResponse> ticketResponses = ticketService.getTickets(LocalDate.of(2024, 12, 25), "Venue");

        assertNotNull(ticketResponses);
        assertEquals(1, ticketResponses.size());
        assertEquals("Event", ticketResponses.get(0).getEventTitle());
    }

    @Test
    void testGetTickets_WithoutFilters() {
        List<Ticket> tickets = new ArrayList<>();
        tickets.add(new Ticket("Event", TicketType.CONCERT, LocalDate.of(2024, 12, 25), "Venue", 100.0));
        when(ticketRepository.findAll()).thenReturn(tickets);
        when(ticketMapper.toResponse(any(Ticket.class))).thenReturn(new TicketResponse("Event", TicketType.CONCERT, LocalDate.of(2024, 12, 25), "Venue", 100.0));

        List<TicketResponse> ticketResponses = ticketService.getTickets(null, null);

        assertNotNull(ticketResponses);
        assertEquals(1, ticketResponses.size());
        assertEquals("Event", ticketResponses.get(0).getEventTitle());
    }

    @Test
    void testGetAllTickets() {
        List<Ticket> tickets = new ArrayList<>();
        tickets.add(new Ticket("Event", TicketType.CONCERT, LocalDate.of(2024, 12, 25), "Venue", 100.0));
        tickets.add(new Ticket("Another Event", TicketType.SPORT_COMPETITION, LocalDate.of(2024, 12, 30), "Another Venue", 150.0));
        when(ticketRepository.findAll()).thenReturn(tickets);
        when(ticketMapper.toResponse(any(Ticket.class)))
                .thenAnswer(invocation -> {
                    Ticket t = invocation.getArgument(0);
                    return new TicketResponse(t.getEventTitle(), t.getTicketType(), t.getEventDate(), t.getEventVenue(), t.getPrice());
                });

        List<TicketResponse> ticketResponses = ticketService.getAllTickets();

        assertNotNull(ticketResponses);
        assertEquals(2, ticketResponses.size());
        assertEquals("Event", ticketResponses.get(0).getEventTitle());
        assertEquals("Another Event", ticketResponses.get(1).getEventTitle());
    }
}
