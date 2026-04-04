package com.bookingservice.Controller;

import org.springframework.web.bind.annotation.RestController;

import com.bookingservice.BookingRequest;
import com.bookingservice.Response.BookingResponse;
import com.bookingservice.services.bookingService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;


@RestController
@RequestMapping("/booking")
public class BookingController {
    public bookingService bookingService;

    public BookingController(bookingService bs){
        bookingService= bs;
    }
    @PostMapping(consumes = "application/json" , produces = "application/json" , path = "")
    public BookingResponse createBooking(@RequestBody BookingRequest bookingRequest) {
        
        
        return bookingService.createBooking(bookingRequest);
    }
    
}
