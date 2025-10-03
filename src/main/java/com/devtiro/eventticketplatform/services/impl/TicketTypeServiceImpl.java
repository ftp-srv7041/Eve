package com.devtiro.eventticketplatform.services.impl;

import com.devtiro.eventticketplatform.domain.entities.Ticket;
import com.devtiro.eventticketplatform.domain.entities.TicketType;
import com.devtiro.eventticketplatform.domain.entities.User;
import com.devtiro.eventticketplatform.domain.enums.TicketStatusEnum;
import com.devtiro.eventticketplatform.exceptions.TicketTypeNotFoundException;
import com.devtiro.eventticketplatform.exceptions.TicketsSoldOutException;
import com.devtiro.eventticketplatform.exceptions.UserNotFoundException;
import com.devtiro.eventticketplatform.repositories.TicketRepository;
import com.devtiro.eventticketplatform.repositories.TicketTypeRepository;
import com.devtiro.eventticketplatform.repositories.UserRepository;
import com.devtiro.eventticketplatform.services.QrCodeService;
import com.devtiro.eventticketplatform.services.TicketTypeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TicketTypeServiceImpl implements TicketTypeService {

    private final UserRepository userRepository;
    private final TicketTypeRepository ticketTypeRepository;
    private final TicketRepository ticketRepository;
    private final QrCodeService qrCodeService;

    @Override
    @Transactional
    public Ticket purchaseTicket(UUID userId, UUID ticketTypeId) {
        // Look up the user
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException(
                        String.format("User with ID %s was not found", userId)
                ));

        // Get ticket type with pessimistic lock to prevent overselling
        TicketType ticketType = ticketTypeRepository.findByIdWithLock(ticketTypeId)
                .orElseThrow(() -> new TicketTypeNotFoundException(
                        String.format("Ticket type with ID %s was not found", ticketTypeId)
                ));

        // Check ticket availability
        int purchasedTickets = ticketRepository.countByTicketTypeId(ticketType.getId());
        Integer totalAvailable = ticketType.getTotalAvailable();
        
        if (totalAvailable != null && purchasedTickets >= totalAvailable) {
            throw new TicketsSoldOutException("No more tickets available for this type");
        }

        // Create new ticket
        Ticket ticket = new Ticket();
        ticket.setStatus(TicketStatusEnum.PURCHASED);
        ticket.setTicketType(ticketType);
        ticket.setPurchaser(user);

        // Save the ticket first
        Ticket savedTicket = ticketRepository.save(ticket);
        
        // Generate QR code for the ticket
        qrCodeService.generateQrCode(savedTicket);

        return ticketRepository.save(savedTicket);
    }
}