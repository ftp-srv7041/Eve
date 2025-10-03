package com.devtiro.eventticketplatform.repositories;

import com.devtiro.eventticketplatform.domain.entities.QrCode;
import com.devtiro.eventticketplatform.domain.enums.QrCodeStatusEnum;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface QrCodeRepository extends JpaRepository<QrCode, UUID> {
    
    Optional<QrCode> findByIdAndStatus(UUID id, QrCodeStatusEnum status);
    
    Optional<QrCode> findByTicketIdAndTicketPurchaserId(UUID ticketId, UUID ticketPurchaserId);
}