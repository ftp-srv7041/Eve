package com.devtiro.eventticketplatform.web.mappers;

import com.devtiro.eventticketplatform.domain.entities.Ticket;
import com.devtiro.eventticketplatform.domain.entities.TicketValidation;
import com.devtiro.eventticketplatform.web.dto.TicketValidationResponseDto;
import java.util.UUID;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-10-03T12:17:57+0530",
    comments = "version: 1.6.3, compiler: javac, environment: Java 17.0.15 (Amazon.com Inc.)"
)
@Component
public class TicketValidationMapperImpl implements TicketValidationMapper {

    @Override
    public TicketValidationResponseDto toTicketValidationResponseDto(TicketValidation ticketValidation) {
        if ( ticketValidation == null ) {
            return null;
        }

        TicketValidationResponseDto ticketValidationResponseDto = new TicketValidationResponseDto();

        ticketValidationResponseDto.setTicketId( ticketValidationTicketId( ticketValidation ) );
        ticketValidationResponseDto.setStatus( ticketValidation.getStatus() );

        return ticketValidationResponseDto;
    }

    private UUID ticketValidationTicketId(TicketValidation ticketValidation) {
        Ticket ticket = ticketValidation.getTicket();
        if ( ticket == null ) {
            return null;
        }
        return ticket.getId();
    }
}
