package com.bookingservice.services;

import java.math.BigDecimal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.bookingservice.Events.BookingEvents;
import com.bookingservice.BookingRequest;
import com.bookingservice.Client.InventoryServiceClient;
import com.bookingservice.Entities.Customer;
import com.bookingservice.Events.BookingEvents;
import com.bookingservice.Repository.CustomerRepository;
import com.bookingservice.Response.BookingResponse;
import com.bookingservice.Response.InventoryResponse;

import lombok.extern.slf4j.Slf4j;
@Service
@Slf4j
public class bookingService {
    @Autowired
    private CustomerRepository repository;
    @Autowired
    private InventoryServiceClient inventoryServiceClient;

    @Autowired
    private KafkaTemplate<String,BookingEvents> kafkaTemplate;

    @Cacheable(value = "bookingEvents", key = "#bookingRequest.userid")
    private BookingEvents createBookingEvents(BookingRequest request,Customer customer , InventoryResponse invresponse){
        return  BookingEvents.builder().eventID(request.getEventid()).ticketcount(request.getTicketcount())
        .totalprice( BigDecimal.valueOf(invresponse.getPrice_ticket()*request.getTicketcount())).userId(request.getUserid()).build();

    }
    @Cacheable(value = "booking", key = "#bookingRequest.userid")
    public BookingResponse createBooking(final BookingRequest bookingRequest){
        Customer customer = repository.findbyId(bookingRequest.getUserid());
        if(customer==null){
         throw new RuntimeException("no es posible completar la operacion");
        }
        
            InventoryResponse inventoryResponse =  inventoryServiceClient.getInventory(bookingRequest.getEventid());
            if(inventoryResponse.getCapacity()< bookingRequest.getTicketcount()){
                throw new   RuntimeException("no hay suficiente inventario");
            }

            BookingEvents bookingEvents=createBookingEvents(bookingRequest,customer,inventoryResponse);
            //send booking to order a service on a kafka topic
            kafkaTemplate.send("booking",bookingEvents);
            log.info("booking sent to kafka:" + bookingEvents);
         return   BookingResponse.builder()
         .userid(bookingEvents.getUserId())
            .eventid(bookingEvents.getEventID())
         .ticketcount(bookingEvents.getTicketcount())
         .totalprice(bookingEvents.getTotalprice())
         .build();
        
    }
}
