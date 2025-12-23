package com.example.ticketingApp.controller;

import com.example.ticketingApp.dto.TicketRequest;
import com.example.ticketingApp.dto.TicketResponse;
import com.example.ticketingApp.service.TicketService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/tickets")
@Validated
public class TicketController {

    private final TicketService ticketService;

    public TicketController(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    @PostMapping
    public ResponseEntity<TicketResponse> addTicket(@RequestBody @Valid TicketRequest ticketRequest) {
        TicketResponse response = ticketService.create(ticketRequest);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<List<TicketResponse>> getTickets(
            @RequestParam(required = false) LocalDate eventDate,
            @RequestParam(required = false) String eventVenue) {
        List<TicketResponse> tickets = ticketService.getTickets(eventDate, eventVenue);
        return ResponseEntity.ok(tickets);
    }

}
