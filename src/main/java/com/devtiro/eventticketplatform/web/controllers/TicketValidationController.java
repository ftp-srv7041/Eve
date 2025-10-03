package com.devtiro.eventticketplatform.web.controllers;

import com.devtiro.eventticketplatform.domain.entities.TicketValidation;
import com.devtiro.eventticketplatform.domain.enums.TicketValidationMethod;
import com.devtiro.eventticketplatform.services.TicketValidationService;
import com.devtiro.eventticketplatform.web.BaseController;
import com.devtiro.eventticketplatform.web.dto.TicketValidationRequestDto;
import com.devtiro.eventticketplatform.web.dto.TicketValidationResponseDto;
import com.devtiro.eventticketplatform.web.mappers.TicketValidationMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/ticket-validations")
@RequiredArgsConstructor
public class TicketValidationController extends BaseController {

    private final TicketValidationService ticketValidationService;
    private final TicketValidationMapper ticketValidationMapper;

    @PostMapping
    public ResponseEntity<TicketValidationResponseDto> validateTicket(
            @Valid @RequestBody TicketValidationRequestDto requestDto
    ) {
        TicketValidation validation;
        if (requestDto.getMethod() == TicketValidationMethod.QR_SCAN) {
            validation = ticketValidationService.validateTicketByQrCode(requestDto.getId());
        } else if (requestDto.getMethod() == TicketValidationMethod.MANUAL) {
            validation = ticketValidationService.validateTicketManually(requestDto.getId());
        } else {
            // Fallback to manual if method is not recognized
            validation = ticketValidationService.validateTicketManually(requestDto.getId());
        }

        TicketValidationResponseDto responseDto = ticketValidationMapper.toTicketValidationResponseDto(validation);
        return ResponseEntity.ok(responseDto);
    }
}
