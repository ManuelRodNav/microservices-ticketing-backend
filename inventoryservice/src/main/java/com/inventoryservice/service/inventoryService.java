package com.inventoryservice.service;
import com.inventoryservice.Repository.EventRepository;
import com.inventoryservice.Repository.VenueRepository;
import com.inventoryservice.Response.EventInventoryResponse;
import com.inventoryservice.Response.VenueInventoryResponse;

import lombok.extern.slf4j.Slf4j;

import java.util.List;
import com.inventoryservice.Entity.Event;
import com.inventoryservice.Entity.Venue;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
@Service
@Slf4j
public class inventoryService {


    
    public inventoryService(EventRepository eventRepository, VenueRepository venueRepository) {
        this.eventRepository = eventRepository;
        this.venueRepository = venueRepository;
    }
    @Autowired
    private EventRepository eventRepository;
    @Autowired
    private VenueRepository venueRepository;
    public List<EventInventoryResponse> getAllEvents(){
     List<Event> events =   eventRepository.findAll();

     return events.stream().map(ev-> EventInventoryResponse.builder().event(ev.getName()).capacity(ev.getTotalcapacity()).venue(ev.getVenue()).build()).toList();
    }
    public VenueInventoryResponse getvenueInformation(long venueid){
        Venue v = venueRepository.findById(venueid).orElse(null);
        if (v == null) {
            v = new Venue();
            return VenueInventoryResponse.builder().build();
        }
        else{
            return VenueInventoryResponse.builder().name(v.getName()).id(v.getId()).totalcapacity(v.getTotal_capacity()).build();
        }
        
    }
    public EventInventoryResponse getEventById(long id){
        Event ev=  eventRepository.findById(id).orElse(null);

      return  EventInventoryResponse.builder().capacity(ev.getTotalcapacity())
        .event(ev.getName())
        .venue(ev.getVenue())
        .price_ticket(ev.getTicketprice())
        .build();
    }
    public void updateEventCapacity(long id,int ticketbookeds){
        Event ev=  eventRepository.findById(id).orElse(null);
        if(ev!=null){
            ev.setTotalcapacity(ev.getTotalcapacity()-ticketbookeds);
            eventRepository.saveAndFlush(ev);
        }
    }
}
