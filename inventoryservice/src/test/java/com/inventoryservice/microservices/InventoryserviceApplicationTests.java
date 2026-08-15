package com.inventoryservice.microservices;

import com.inventoryservice.Repository.EventRepository;
import com.inventoryservice.Repository.VenueRepository;
import com.inventoryservice.service.inventoryService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import com.inventoryservice.Entity.Event;
import com.inventoryservice.Entity.Venue;
import java.util.Optional;
import java.util.List;

@ExtendWith(MockitoExtension.class) 
class InventoryserviceApplicationTests {

    @Mock
    private EventRepository eventRepository; 

    @Mock
    private VenueRepository venueRepository;

    @InjectMocks
    private inventoryService inventoryServiceTest; 
    
    @Test
    void getAllEventsTest() {
        
        Mockito.when(eventRepository.findAll()).thenReturn(List.of(new Event()));
        var result = inventoryServiceTest.getAllEvents();
        Assertions.assertEquals(1, result.size(), "La lista debería tener 1 evento");
        Mockito.verify(eventRepository, Mockito.times(1)).findAll();
    }
	@Test
	void getvenueInformationTest() {
		Venue venue = new Venue();
		venue.setId(1L);
		venue.setName("Test Venue");
		venue.setTotal_capacity(100L);
		
		Mockito.when(venueRepository.findById(1L)).thenReturn(Optional.of(venue));
		
		var result = inventoryServiceTest.getvenueInformation(1L);
		
		Assertions.assertEquals("Test Venue", result.getName(), "El nombre del venue debería ser 'Test Venue'");
		Assertions.assertEquals(100, result.getTotalcapacity(), "La capacidad total debería ser 100");
		Mockito.verify(venueRepository, Mockito.times(1)).findById(1L);
	}
    @Test
    void updateCapacitySuccess(){   
        long eventId = 1L;
    int ticketsToBook = 5   ;
    
    Event event = new Event();
    event.setId(eventId);
    event.setTotalcapacity(100);
    Mockito.when(eventRepository.findById(eventId)).thenReturn( Optional.of(event));
    inventoryServiceTest.updateEventCapacity(eventId, ticketsToBook);
    Assertions.assertEquals(95, event.getTotalcapacity(),"la capacidad esta correcta");
        Mockito.verify(eventRepository, Mockito.times(1)).saveAndFlush(event);
    }
     @Test
    void updateCapacityFailed(){   
        long eventId = 99L;
    int ticketsToBook = 5 ;
    
    Event event = new Event();
    event.setId(eventId);
    event.setTotalcapacity(100);
    Mockito.when(eventRepository.findById(eventId)).thenReturn( Optional.empty());
    inventoryServiceTest.updateEventCapacity(eventId, ticketsToBook);
    Mockito.verify(eventRepository,Mockito.never()).saveAndFlush(Mockito.any());
    }
    @Test
    void updateCapacityMoreThanAvailable(){   
        long eventId = 1L;
    int ticketsToBook = 150 ;
    Event event = new Event();
    event.setId(eventId);
    event.setTotalcapacity(100);
    Mockito.when(eventRepository.findById(eventId)).thenReturn( Optional.of(event));
    inventoryServiceTest.updateEventCapacity(eventId, ticketsToBook);
    Assertions.assertEquals(-50, event.getTotalcapacity(),"la capacidad esta correcta");
        Mockito.verify(eventRepository, Mockito.times(1)).saveAndFlush(event);
    }
    
}