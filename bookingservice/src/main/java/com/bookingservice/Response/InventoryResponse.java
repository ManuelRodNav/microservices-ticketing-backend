package com.bookingservice.Response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class InventoryResponse {
    private String event;
private Long capacity;
private VenueResponse venue;
private double price_ticket;  
}
