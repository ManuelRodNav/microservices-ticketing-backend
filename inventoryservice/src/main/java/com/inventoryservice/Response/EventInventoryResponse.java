package com.inventoryservice.Response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.inventoryservice.Entity.Venue;
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EventInventoryResponse {
private String event;
private Long capacity;
private Venue venue;
private double price_ticket;   
}
