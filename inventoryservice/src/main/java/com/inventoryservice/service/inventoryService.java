package com.inventoryservice.service;
import com.inventoryservice.Repository.EventRepository;
import com.inventoryservice.Repository.VenueRepository;
import com.inventoryservice.Response.EventInventoryResponse;
import com.inventoryservice.Response.VenueInventoryResponse;

import lombok.extern.slf4j.Slf4j;

import java.util.List;
import com.inventoryservice.Entity.Event;
import com.inventoryservice.Entity.Venue;
import com.inventoryservice.ExHandlerInventory.InsufficientStockException;

import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
@Service
@Slf4j
public class inventoryService {
    

    
    
    @Autowired
    private EventRepository eventRepository;
    @Autowired
    private VenueRepository venueRepository;
    @Cacheable(value = "events_list")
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
    @Cacheable(value = "events", key = "#id")
    public EventInventoryResponse getEventById(long id){
        Event ev=  eventRepository.findById(id).orElse(null);

      return  EventInventoryResponse.builder().capacity(ev.getTotalcapacity())
        .event(ev.getName())
        .venue(ev.getVenue())
        .price_ticket(ev.getTicketprice())
        .build();
    }
    @Caching(evict = {
        @CacheEvict(value = "events", key = "#id"),
        @CacheEvict(value = "events_list", allEntries = true)
    })
    public void updateEventCapacity(long id,int ticketbookeds){
        Event ev=  eventRepository.findById(id).orElse(null);
        if(ev!=null && ev.getTotalcapacity()>=ticketbookeds){
            ev.setTotalcapacity(ev.getTotalcapacity()-ticketbookeds);
            eventRepository.saveAndFlush(ev);
        }
        else if (ev != null && ev.getTotalcapacity() < ticketbookeds) {
          throw new InsufficientStockException("No hay suficientes entradas disponibles para reservar",  ev.getTotalcapacity());
        }
        else{
            throw new RuntimeException("Evento no encontrado");
           
        }
    }
    @Caching(evict = {
        @CacheEvict(value = "events", key = "#id"),
        @CacheEvict(value = "events_list", allEntries = true)
    })
    public void DeleteEvent(long id){
        Event ev=  eventRepository.findById(id).orElse(null);
        if(ev!=null){
            eventRepository.delete(ev);
        }
        else{
            throw new RuntimeException("Evento no encontrado");
           
        }
    }
}
