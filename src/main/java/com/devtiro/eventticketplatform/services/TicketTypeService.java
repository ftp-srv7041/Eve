package com.devtiro.eventticketplatform.services;

import com.devtiro.eventticketplatform.domain.entities.Ticket;

import java.util.UUID;

public interface TicketTypeService {
    
    Ticket purchaseTicket(UUID userId, UUID ticketTypeId);
}