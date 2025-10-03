package com.devtiro.eventticketplatform.web.controllers;

import com.devtiro.eventticketplatform.domain.entities.Event;
import com.devtiro.eventticketplatform.services.EventService;
import com.devtiro.eventticketplatform.services.dto.CreateEventRequest;
import com.devtiro.eventticketplatform.services.dto.UpdateEventRequest;
import com.devtiro.eventticketplatform.web.BaseController;
import com.devtiro.eventticketplatform.web.dto.*;
import com.devtiro.eventticketplatform.web.mappers.EventMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/events")
@RequiredArgsConstructor
public class EventController extends BaseController {

    private final EventMapper eventMapper;
    private final EventService eventService;

    @PostMapping
    public ResponseEntity<CreateEventResponseDto> createEvent(
            @AuthenticationPrincipal Jwt jwt,
            @Valid @RequestBody CreateEventRequestDto createEventRequestDto) {
        
        // Convert DTO to service request
        CreateEventRequest createEventRequest = eventMapper.fromDto(createEventRequestDto);
        
        // Extract user ID from JWT
        UUID userId = parseUserId(jwt);
        
        // Create the event
        Event createdEvent = eventService.createEvent(userId, createEventRequest);
        
        // Convert response to DTO
        CreateEventResponseDto createEventResponseDto = eventMapper.toDto(createdEvent);
        
        return new ResponseEntity<>(createEventResponseDto, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<Page<ListEventResponseDto>> listEvents(
            @AuthenticationPrincipal Jwt jwt, 
            Pageable pageable) {
        
        UUID userId = parseUserId(jwt);
        Page<Event> events = eventService.listEventsForOrganizer(userId, pageable);
        
        return ResponseEntity.ok(
                events.map(eventMapper::toListEventResponseDto)
        );
    }

    @GetMapping(path = "/{eventId}")
    public ResponseEntity<GetEventDetailsResponseDto> getEvent(
            @AuthenticationPrincipal Jwt jwt,
            @PathVariable UUID eventId) {
        
        // Get the user's ID from the JWT token
        UUID userId = parseUserId(jwt);
        
        // Call the service layer and transform the response
        return eventService.getEventForOrganizer(userId, eventId)
                .map(eventMapper::toGetEventDetailsResponseDto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping(path = "/{eventId}")
    public ResponseEntity<UpdateEventResponseDto> updateEvent(
            @AuthenticationPrincipal Jwt jwt,
            @PathVariable UUID eventId,
            @Valid @RequestBody UpdateEventRequestDto updateEventRequestDto) {
        
        UpdateEventRequest updateEventRequest = eventMapper.fromDto(updateEventRequestDto);
        UUID userId = parseUserId(jwt);
        
        Event updatedEvent = eventService.updateEventForOrganizer(
                userId, eventId, updateEventRequest
        );
        
        UpdateEventResponseDto updateEventResponseDto = eventMapper.toUpdateEventResponseDto(updatedEvent);
        return ResponseEntity.ok(updateEventResponseDto);
    }

    @DeleteMapping(path = "/{eventId}")
    public ResponseEntity<Void> deleteEvent(
            @AuthenticationPrincipal Jwt jwt,
            @PathVariable UUID eventId) {

        UUID userId = parseUserId(jwt);
        eventService.deleteEventForOrganizer(userId, eventId);

        return ResponseEntity.noContent().build();
    }

}