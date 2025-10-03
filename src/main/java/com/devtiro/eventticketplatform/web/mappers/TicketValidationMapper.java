package com.devtiro.eventticketplatform.web.mappers;

import com.devtiro.eventticketplatform.domain.entities.TicketValidation;
import com.devtiro.eventticketplatform.web.dto.TicketValidationResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface TicketValidationMapper {
    
    @Mapping(target = "ticketId", source = "ticket.id")
    TicketValidationResponseDto toTicketValidationResponseDto(TicketValidation ticketValidation);
}