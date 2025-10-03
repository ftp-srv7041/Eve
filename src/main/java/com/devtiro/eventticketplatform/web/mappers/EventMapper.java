package com.devtiro.eventticketplatform.web.mappers;

import com.devtiro.eventticketplatform.domain.entities.Event;
import com.devtiro.eventticketplatform.domain.entities.TicketType;
import com.devtiro.eventticketplatform.services.dto.CreateEventRequest;
import com.devtiro.eventticketplatform.services.dto.CreateTicketTypeRequest;
import com.devtiro.eventticketplatform.services.dto.UpdateEventRequest;
import com.devtiro.eventticketplatform.services.dto.UpdateTicketTypeRequest;
import com.devtiro.eventticketplatform.web.dto.*;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface EventMapper {
    
    // Create Event mappings
    CreateTicketTypeRequest fromDto(CreateTicketTypeRequestDto dto);
    CreateEventRequest fromDto(CreateEventRequestDto dto);
    CreateEventResponseDto toDto(Event event);
    CreateTicketTypeResponseDto toDto(TicketType ticketType);
    
    // Update Event mappings
    UpdateTicketTypeRequest fromDto(UpdateTicketTypeRequestDto dto);
    UpdateEventRequest fromDto(UpdateEventRequestDto dto);
    UpdateEventResponseDto toUpdateEventResponseDto(Event event);
    UpdateTicketTypeResponseDto toUpdateTicketTypeResponseDto(TicketType ticketType);
    
    // List Event mappings
    ListEventResponseDto toListEventResponseDto(Event event);
    ListEventTicketTypeResponseDto toListEventTicketTypeResponseDto(TicketType ticketType);
    
    // Get Event Details mappings
    GetEventDetailsResponseDto toGetEventDetailsResponseDto(Event event);
    GetEventDetailsTicketTypesResponseDto toGetEventDetailsTicketTypesResponseDto(TicketType ticketType);
    
    // Published Event mappings
    ListPublishedEventResponseDto toListPublishedEventResponseDto(Event event);
    GetPublishedEventDetailsResponseDto toGetPublishedEventDetailsResponseDto(Event event);
    GetPublishedEventDetailsTicketTypesResponseDto toGetPublishedEventDetailsTicketTypesResponseDto(TicketType ticketType);
}