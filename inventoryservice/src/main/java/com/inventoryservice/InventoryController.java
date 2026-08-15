 package com.inventoryservice;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.inventoryservice.Response.EventInventoryResponse;
import com.inventoryservice.Response.VenueInventoryResponse;
import com.inventoryservice.service.inventoryService;

import io.swagger.v3.oas.annotations.Operation;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/inv")
public class InventoryController {
    

    @Autowired
    public inventoryService inventoryService;
@Operation(summary = "Get all events in the inventory", description = "Returns a list of all events with their inventory details")
@GetMapping("/events")
public ResponseEntity<List<EventInventoryResponse>> inventoryGetAllEvents(){
return  new ResponseEntity(inventoryService.getAllEvents(), HttpStatus.OK);
}
@Operation(summary = "Get events by venue ID", description = "Returns a enue response id ")   
@GetMapping("/events/venue/{venueid}")
public ResponseEntity<VenueInventoryResponse> geteventbyId(@PathVariable("venueid") long venueid) {
    return new ResponseEntity<VenueInventoryResponse>(inventoryService.getvenueInformation(venueid), HttpStatus.OK);
}
@Operation(summary = "Get event by event ID", description = "Return a  event response by event id")
@GetMapping("/events/event/{eventid}") 
public ResponseEntity<EventInventoryResponse> geteventbyid(@PathVariable("eventid") long eventid) {
    return new ResponseEntity<EventInventoryResponse>(inventoryService.getEventById(eventid), HttpStatus.OK);
    } 
    
@PutMapping("/events/event/{eventid}/capacity/{ticketbooked}")
public ResponseEntity<EventInventoryResponse> putMethodName(@PathVariable("eventid") long id, @PathVariable("ticketbooked") int ticketbooked) {
    try {
        inventoryService.updateEventCapacity(id, ticketbooked);
        return ResponseEntity.ok().body(inventoryService.getEventById(id));
    } catch (Exception e) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
    }
}
}