package com.devtiro.eventticketplatform.services;

import com.devtiro.eventticketplatform.domain.entities.QrCode;
import com.devtiro.eventticketplatform.domain.entities.Ticket;

import java.util.UUID;

public interface QrCodeService {
    
    QrCode generateQrCode(Ticket ticket);
    
    byte[] getQrCodeImageForUserAndTicket(UUID userId, UUID ticketId);
}