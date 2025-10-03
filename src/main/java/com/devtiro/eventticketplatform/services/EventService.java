package com.devtiro.eventticketplatform.services;

import com.devtiro.eventticketplatform.domain.entities.Event;
import com.devtiro.eventticketplatform.services.dto.CreateEventRequest;
import com.devtiro.eventticketplatform.services.dto.UpdateEventRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;
import java.util.UUID;

public interface EventService {
    
    Event createEvent(UUID organizerId, CreateEventRequest event);
    
    Page<Event> listEventsForOrganizer(UUID organizerId, Pageable pageable);
    
    Optional<Event> getEventForOrganizer(UUID organizerId, UUID id);
    
    Event updateEventForOrganizer(UUID organizerId, UUID id, UpdateEventRequest event);
    
    void deleteEventForOrganizer(UUID organizerId, UUID eventId);
    
    Page<Event> listPublishedEvents(Pageable pageable);
    
    Page<Event> searchPublishedEvents(String query, Pageable pageable);
    
    Optional<Event> getPublishedEvent(UUID id);
}