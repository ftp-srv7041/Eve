package com.devtiro.eventticketplatform.web.mappers;

import com.devtiro.eventticketplatform.domain.entities.Event;
import com.devtiro.eventticketplatform.domain.entities.TicketType;
import com.devtiro.eventticketplatform.services.dto.CreateEventRequest;
import com.devtiro.eventticketplatform.services.dto.CreateTicketTypeRequest;
import com.devtiro.eventticketplatform.services.dto.UpdateEventRequest;
import com.devtiro.eventticketplatform.services.dto.UpdateTicketTypeRequest;
import com.devtiro.eventticketplatform.web.dto.CreateEventRequestDto;
import com.devtiro.eventticketplatform.web.dto.CreateEventResponseDto;
import com.devtiro.eventticketplatform.web.dto.CreateTicketTypeRequestDto;
import com.devtiro.eventticketplatform.web.dto.CreateTicketTypeResponseDto;
import com.devtiro.eventticketplatform.web.dto.GetEventDetailsResponseDto;
import com.devtiro.eventticketplatform.web.dto.GetEventDetailsTicketTypesResponseDto;
import com.devtiro.eventticketplatform.web.dto.GetPublishedEventDetailsResponseDto;
import com.devtiro.eventticketplatform.web.dto.GetPublishedEventDetailsTicketTypesResponseDto;
import com.devtiro.eventticketplatform.web.dto.ListEventResponseDto;
import com.devtiro.eventticketplatform.web.dto.ListEventTicketTypeResponseDto;
import com.devtiro.eventticketplatform.web.dto.ListPublishedEventResponseDto;
import com.devtiro.eventticketplatform.web.dto.UpdateEventRequestDto;
import com.devtiro.eventticketplatform.web.dto.UpdateEventResponseDto;
import com.devtiro.eventticketplatform.web.dto.UpdateTicketTypeRequestDto;
import com.devtiro.eventticketplatform.web.dto.UpdateTicketTypeResponseDto;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-10-03T12:17:58+0530",
    comments = "version: 1.6.3, compiler: javac, environment: Java 17.0.15 (Amazon.com Inc.)"
)
@Component
public class EventMapperImpl implements EventMapper {

    @Override
    public CreateTicketTypeRequest fromDto(CreateTicketTypeRequestDto dto) {
        if ( dto == null ) {
            return null;
        }

        CreateTicketTypeRequest createTicketTypeRequest = new CreateTicketTypeRequest();

        createTicketTypeRequest.setName( dto.getName() );
        createTicketTypeRequest.setPrice( dto.getPrice() );
        createTicketTypeRequest.setDescription( dto.getDescription() );
        createTicketTypeRequest.setTotalAvailable( dto.getTotalAvailable() );

        return createTicketTypeRequest;
    }

    @Override
    public CreateEventRequest fromDto(CreateEventRequestDto dto) {
        if ( dto == null ) {
            return null;
        }

        CreateEventRequest createEventRequest = new CreateEventRequest();

        createEventRequest.setName( dto.getName() );
        createEventRequest.setStart( dto.getStart() );
        createEventRequest.setEnd( dto.getEnd() );
        createEventRequest.setVenue( dto.getVenue() );
        createEventRequest.setSalesStart( dto.getSalesStart() );
        createEventRequest.setSalesEnd( dto.getSalesEnd() );
        createEventRequest.setStatus( dto.getStatus() );
        createEventRequest.setTicketTypes( createTicketTypeRequestDtoListToCreateTicketTypeRequestList( dto.getTicketTypes() ) );

        return createEventRequest;
    }

    @Override
    public CreateEventResponseDto toDto(Event event) {
        if ( event == null ) {
            return null;
        }

        CreateEventResponseDto createEventResponseDto = new CreateEventResponseDto();

        createEventResponseDto.setId( event.getId() );
        createEventResponseDto.setName( event.getName() );
        createEventResponseDto.setStart( event.getStart() );
        createEventResponseDto.setEnd( event.getEnd() );
        createEventResponseDto.setVenue( event.getVenue() );
        createEventResponseDto.setSalesStart( event.getSalesStart() );
        createEventResponseDto.setSalesEnd( event.getSalesEnd() );
        createEventResponseDto.setStatus( event.getStatus() );
        createEventResponseDto.setTicketTypes( ticketTypeListToCreateTicketTypeResponseDtoList( event.getTicketTypes() ) );
        createEventResponseDto.setCreatedAt( event.getCreatedAt() );
        createEventResponseDto.setUpdatedAt( event.getUpdatedAt() );

        return createEventResponseDto;
    }

    @Override
    public CreateTicketTypeResponseDto toDto(TicketType ticketType) {
        if ( ticketType == null ) {
            return null;
        }

        CreateTicketTypeResponseDto createTicketTypeResponseDto = new CreateTicketTypeResponseDto();

        createTicketTypeResponseDto.setId( ticketType.getId() );
        createTicketTypeResponseDto.setName( ticketType.getName() );
        createTicketTypeResponseDto.setPrice( ticketType.getPrice() );
        createTicketTypeResponseDto.setDescription( ticketType.getDescription() );
        createTicketTypeResponseDto.setTotalAvailable( ticketType.getTotalAvailable() );
        createTicketTypeResponseDto.setCreatedAt( ticketType.getCreatedAt() );
        createTicketTypeResponseDto.setUpdatedAt( ticketType.getUpdatedAt() );

        return createTicketTypeResponseDto;
    }

    @Override
    public UpdateTicketTypeRequest fromDto(UpdateTicketTypeRequestDto dto) {
        if ( dto == null ) {
            return null;
        }

        UpdateTicketTypeRequest updateTicketTypeRequest = new UpdateTicketTypeRequest();

        updateTicketTypeRequest.setId( dto.getId() );
        updateTicketTypeRequest.setName( dto.getName() );
        updateTicketTypeRequest.setPrice( dto.getPrice() );
        updateTicketTypeRequest.setDescription( dto.getDescription() );
        updateTicketTypeRequest.setTotalAvailable( dto.getTotalAvailable() );

        return updateTicketTypeRequest;
    }

    @Override
    public UpdateEventRequest fromDto(UpdateEventRequestDto dto) {
        if ( dto == null ) {
            return null;
        }

        UpdateEventRequest updateEventRequest = new UpdateEventRequest();

        updateEventRequest.setId( dto.getId() );
        updateEventRequest.setName( dto.getName() );
        updateEventRequest.setStart( dto.getStart() );
        updateEventRequest.setEnd( dto.getEnd() );
        updateEventRequest.setVenue( dto.getVenue() );
        updateEventRequest.setSalesStart( dto.getSalesStart() );
        updateEventRequest.setSalesEnd( dto.getSalesEnd() );
        updateEventRequest.setStatus( dto.getStatus() );
        updateEventRequest.setTicketTypes( updateTicketTypeRequestDtoListToUpdateTicketTypeRequestList( dto.getTicketTypes() ) );

        return updateEventRequest;
    }

    @Override
    public UpdateEventResponseDto toUpdateEventResponseDto(Event event) {
        if ( event == null ) {
            return null;
        }

        UpdateEventResponseDto updateEventResponseDto = new UpdateEventResponseDto();

        updateEventResponseDto.setId( event.getId() );
        updateEventResponseDto.setName( event.getName() );
        updateEventResponseDto.setStart( event.getStart() );
        updateEventResponseDto.setEnd( event.getEnd() );
        updateEventResponseDto.setVenue( event.getVenue() );
        updateEventResponseDto.setSalesStart( event.getSalesStart() );
        updateEventResponseDto.setSalesEnd( event.getSalesEnd() );
        updateEventResponseDto.setStatus( event.getStatus() );
        updateEventResponseDto.setTicketTypes( ticketTypeListToUpdateTicketTypeResponseDtoList( event.getTicketTypes() ) );
        updateEventResponseDto.setCreatedAt( event.getCreatedAt() );
        updateEventResponseDto.setUpdatedAt( event.getUpdatedAt() );

        return updateEventResponseDto;
    }

    @Override
    public UpdateTicketTypeResponseDto toUpdateTicketTypeResponseDto(TicketType ticketType) {
        if ( ticketType == null ) {
            return null;
        }

        UpdateTicketTypeResponseDto updateTicketTypeResponseDto = new UpdateTicketTypeResponseDto();

        updateTicketTypeResponseDto.setId( ticketType.getId() );
        updateTicketTypeResponseDto.setName( ticketType.getName() );
        updateTicketTypeResponseDto.setPrice( ticketType.getPrice() );
        updateTicketTypeResponseDto.setDescription( ticketType.getDescription() );
        updateTicketTypeResponseDto.setTotalAvailable( ticketType.getTotalAvailable() );
        updateTicketTypeResponseDto.setCreatedAt( ticketType.getCreatedAt() );
        updateTicketTypeResponseDto.setUpdatedAt( ticketType.getUpdatedAt() );

        return updateTicketTypeResponseDto;
    }

    @Override
    public ListEventResponseDto toListEventResponseDto(Event event) {
        if ( event == null ) {
            return null;
        }

        ListEventResponseDto listEventResponseDto = new ListEventResponseDto();

        listEventResponseDto.setId( event.getId() );
        listEventResponseDto.setName( event.getName() );
        listEventResponseDto.setStart( event.getStart() );
        listEventResponseDto.setEnd( event.getEnd() );
        listEventResponseDto.setVenue( event.getVenue() );
        listEventResponseDto.setSalesStart( event.getSalesStart() );
        listEventResponseDto.setSalesEnd( event.getSalesEnd() );
        listEventResponseDto.setStatus( event.getStatus() );
        listEventResponseDto.setTicketTypes( ticketTypeListToListEventTicketTypeResponseDtoList( event.getTicketTypes() ) );

        return listEventResponseDto;
    }

    @Override
    public ListEventTicketTypeResponseDto toListEventTicketTypeResponseDto(TicketType ticketType) {
        if ( ticketType == null ) {
            return null;
        }

        ListEventTicketTypeResponseDto listEventTicketTypeResponseDto = new ListEventTicketTypeResponseDto();

        listEventTicketTypeResponseDto.setId( ticketType.getId() );
        listEventTicketTypeResponseDto.setName( ticketType.getName() );
        listEventTicketTypeResponseDto.setPrice( ticketType.getPrice() );
        listEventTicketTypeResponseDto.setDescription( ticketType.getDescription() );
        listEventTicketTypeResponseDto.setTotalAvailable( ticketType.getTotalAvailable() );

        return listEventTicketTypeResponseDto;
    }

    @Override
    public GetEventDetailsResponseDto toGetEventDetailsResponseDto(Event event) {
        if ( event == null ) {
            return null;
        }

        GetEventDetailsResponseDto getEventDetailsResponseDto = new GetEventDetailsResponseDto();

        getEventDetailsResponseDto.setId( event.getId() );
        getEventDetailsResponseDto.setName( event.getName() );
        getEventDetailsResponseDto.setStart( event.getStart() );
        getEventDetailsResponseDto.setEnd( event.getEnd() );
        getEventDetailsResponseDto.setVenue( event.getVenue() );
        getEventDetailsResponseDto.setSalesStart( event.getSalesStart() );
        getEventDetailsResponseDto.setSalesEnd( event.getSalesEnd() );
        getEventDetailsResponseDto.setStatus( event.getStatus() );
        getEventDetailsResponseDto.setTicketTypes( ticketTypeListToGetEventDetailsTicketTypesResponseDtoList( event.getTicketTypes() ) );
        getEventDetailsResponseDto.setCreatedAt( event.getCreatedAt() );
        getEventDetailsResponseDto.setUpdatedAt( event.getUpdatedAt() );

        return getEventDetailsResponseDto;
    }

    @Override
    public GetEventDetailsTicketTypesResponseDto toGetEventDetailsTicketTypesResponseDto(TicketType ticketType) {
        if ( ticketType == null ) {
            return null;
        }

        GetEventDetailsTicketTypesResponseDto getEventDetailsTicketTypesResponseDto = new GetEventDetailsTicketTypesResponseDto();

        getEventDetailsTicketTypesResponseDto.setId( ticketType.getId() );
        getEventDetailsTicketTypesResponseDto.setName( ticketType.getName() );
        getEventDetailsTicketTypesResponseDto.setPrice( ticketType.getPrice() );
        getEventDetailsTicketTypesResponseDto.setDescription( ticketType.getDescription() );
        getEventDetailsTicketTypesResponseDto.setTotalAvailable( ticketType.getTotalAvailable() );
        getEventDetailsTicketTypesResponseDto.setCreatedAt( ticketType.getCreatedAt() );
        getEventDetailsTicketTypesResponseDto.setUpdatedAt( ticketType.getUpdatedAt() );

        return getEventDetailsTicketTypesResponseDto;
    }

    @Override
    public ListPublishedEventResponseDto toListPublishedEventResponseDto(Event event) {
        if ( event == null ) {
            return null;
        }

        ListPublishedEventResponseDto listPublishedEventResponseDto = new ListPublishedEventResponseDto();

        listPublishedEventResponseDto.setId( event.getId() );
        listPublishedEventResponseDto.setName( event.getName() );
        listPublishedEventResponseDto.setStart( event.getStart() );
        listPublishedEventResponseDto.setEnd( event.getEnd() );
        listPublishedEventResponseDto.setVenue( event.getVenue() );

        return listPublishedEventResponseDto;
    }

    @Override
    public GetPublishedEventDetailsResponseDto toGetPublishedEventDetailsResponseDto(Event event) {
        if ( event == null ) {
            return null;
        }

        GetPublishedEventDetailsResponseDto getPublishedEventDetailsResponseDto = new GetPublishedEventDetailsResponseDto();

        getPublishedEventDetailsResponseDto.setId( event.getId() );
        getPublishedEventDetailsResponseDto.setName( event.getName() );
        getPublishedEventDetailsResponseDto.setStart( event.getStart() );
        getPublishedEventDetailsResponseDto.setEnd( event.getEnd() );
        getPublishedEventDetailsResponseDto.setVenue( event.getVenue() );
        getPublishedEventDetailsResponseDto.setTicketTypes( ticketTypeListToGetPublishedEventDetailsTicketTypesResponseDtoList( event.getTicketTypes() ) );

        return getPublishedEventDetailsResponseDto;
    }

    @Override
    public GetPublishedEventDetailsTicketTypesResponseDto toGetPublishedEventDetailsTicketTypesResponseDto(TicketType ticketType) {
        if ( ticketType == null ) {
            return null;
        }

        GetPublishedEventDetailsTicketTypesResponseDto getPublishedEventDetailsTicketTypesResponseDto = new GetPublishedEventDetailsTicketTypesResponseDto();

        getPublishedEventDetailsTicketTypesResponseDto.setId( ticketType.getId() );
        getPublishedEventDetailsTicketTypesResponseDto.setName( ticketType.getName() );
        getPublishedEventDetailsTicketTypesResponseDto.setPrice( ticketType.getPrice() );
        getPublishedEventDetailsTicketTypesResponseDto.setDescription( ticketType.getDescription() );

        return getPublishedEventDetailsTicketTypesResponseDto;
    }

    protected List<CreateTicketTypeRequest> createTicketTypeRequestDtoListToCreateTicketTypeRequestList(List<CreateTicketTypeRequestDto> list) {
        if ( list == null ) {
            return null;
        }

        List<CreateTicketTypeRequest> list1 = new ArrayList<CreateTicketTypeRequest>( list.size() );
        for ( CreateTicketTypeRequestDto createTicketTypeRequestDto : list ) {
            list1.add( fromDto( createTicketTypeRequestDto ) );
        }

        return list1;
    }

    protected List<CreateTicketTypeResponseDto> ticketTypeListToCreateTicketTypeResponseDtoList(List<TicketType> list) {
        if ( list == null ) {
            return null;
        }

        List<CreateTicketTypeResponseDto> list1 = new ArrayList<CreateTicketTypeResponseDto>( list.size() );
        for ( TicketType ticketType : list ) {
            list1.add( toDto( ticketType ) );
        }

        return list1;
    }

    protected List<UpdateTicketTypeRequest> updateTicketTypeRequestDtoListToUpdateTicketTypeRequestList(List<UpdateTicketTypeRequestDto> list) {
        if ( list == null ) {
            return null;
        }

        List<UpdateTicketTypeRequest> list1 = new ArrayList<UpdateTicketTypeRequest>( list.size() );
        for ( UpdateTicketTypeRequestDto updateTicketTypeRequestDto : list ) {
            list1.add( fromDto( updateTicketTypeRequestDto ) );
        }

        return list1;
    }

    protected List<UpdateTicketTypeResponseDto> ticketTypeListToUpdateTicketTypeResponseDtoList(List<TicketType> list) {
        if ( list == null ) {
            return null;
        }

        List<UpdateTicketTypeResponseDto> list1 = new ArrayList<UpdateTicketTypeResponseDto>( list.size() );
        for ( TicketType ticketType : list ) {
            list1.add( toUpdateTicketTypeResponseDto( ticketType ) );
        }

        return list1;
    }

    protected List<ListEventTicketTypeResponseDto> ticketTypeListToListEventTicketTypeResponseDtoList(List<TicketType> list) {
        if ( list == null ) {
            return null;
        }

        List<ListEventTicketTypeResponseDto> list1 = new ArrayList<ListEventTicketTypeResponseDto>( list.size() );
        for ( TicketType ticketType : list ) {
            list1.add( toListEventTicketTypeResponseDto( ticketType ) );
        }

        return list1;
    }

    protected List<GetEventDetailsTicketTypesResponseDto> ticketTypeListToGetEventDetailsTicketTypesResponseDtoList(List<TicketType> list) {
        if ( list == null ) {
            return null;
        }

        List<GetEventDetailsTicketTypesResponseDto> list1 = new ArrayList<GetEventDetailsTicketTypesResponseDto>( list.size() );
        for ( TicketType ticketType : list ) {
            list1.add( toGetEventDetailsTicketTypesResponseDto( ticketType ) );
        }

        return list1;
    }

    protected List<GetPublishedEventDetailsTicketTypesResponseDto> ticketTypeListToGetPublishedEventDetailsTicketTypesResponseDtoList(List<TicketType> list) {
        if ( list == null ) {
            return null;
        }

        List<GetPublishedEventDetailsTicketTypesResponseDto> list1 = new ArrayList<GetPublishedEventDetailsTicketTypesResponseDto>( list.size() );
        for ( TicketType ticketType : list ) {
            list1.add( toGetPublishedEventDetailsTicketTypesResponseDto( ticketType ) );
        }

        return list1;
    }
}
