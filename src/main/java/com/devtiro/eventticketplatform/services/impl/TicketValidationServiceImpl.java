package com.devtiro.eventticketplatform.services.impl;

import com.devtiro.eventticketplatform.domain.entities.QrCode;
import com.devtiro.eventticketplatform.domain.entities.Ticket;
import com.devtiro.eventticketplatform.domain.entities.TicketValidation;
import com.devtiro.eventticketplatform.domain.enums.QrCodeStatusEnum;
import com.devtiro.eventticketplatform.domain.enums.TicketValidationMethod;
import com.devtiro.eventticketplatform.domain.enums.TicketValidationStatusEnum;
import com.devtiro.eventticketplatform.exceptions.QrCodeNotFoundException;
import com.devtiro.eventticketplatform.exceptions.TicketNotFoundException;
import com.devtiro.eventticketplatform.repositories.QrCodeRepository;
import com.devtiro.eventticketplatform.repositories.TicketRepository;
import com.devtiro.eventticketplatform.repositories.TicketValidationRepository;
import com.devtiro.eventticketplatform.services.TicketValidationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class TicketValidationServiceImpl implements TicketValidationService {

    private final QrCodeRepository qrCodeRepository;
    private final TicketValidationRepository ticketValidationRepository;
    private final TicketRepository ticketRepository;

    @Override
    public TicketValidation validateTicketByQrCode(UUID qrCodeId) {
        QrCode qrCode = qrCodeRepository.findByIdAndStatus(qrCodeId, QrCodeStatusEnum.ACTIVE)
                .orElseThrow(() -> new QrCodeNotFoundException(
                        String.format("QR Code with ID %s was not found", qrCodeId)
                ));

        Ticket ticket = qrCode.getTicket();
        return validateTicket(ticket, TicketValidationMethod.QR_SCAN);
    }

    @Override
    public TicketValidation validateTicketManually(UUID ticketId) {
        Ticket ticket = ticketRepository.findById(ticketId)
                .orElseThrow(() -> new TicketNotFoundException(
                        String.format("Ticket with ID %s was not found", ticketId)
                ));
        
        return validateTicket(ticket, TicketValidationMethod.MANUAL);
    }

    private TicketValidation validateTicket(Ticket ticket, TicketValidationMethod method) {
        TicketValidation ticketValidation = new TicketValidation();
        ticketValidation.setTicket(ticket);
        ticketValidation.setValidationMethod(method);

        // Check if ticket has already been validated successfully
        TicketValidationStatusEnum ticketValidationStatus = ticket.getValidations().stream()
                .filter(v -> TicketValidationStatusEnum.VALID.equals(v.getStatus()))
                .findFirst()
                .map(v -> TicketValidationStatusEnum.INVALID) // If already validated, mark as invalid
                .orElse(TicketValidationStatusEnum.VALID); // First validation, mark as valid

        ticketValidation.setStatus(ticketValidationStatus);

        return ticketValidationRepository.save(ticketValidation);
    }
}