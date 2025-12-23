package com.example.ticketingApp.mapper;
import com.example.ticketingApp.dto.TicketRequest;
import com.example.ticketingApp.dto.TicketResponse;
import com.example.ticketingApp.model.Ticket;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TicketMapper {
    Ticket toEntity(TicketRequest ticketRequest);
    TicketResponse toResponse(Ticket ticket);
}
