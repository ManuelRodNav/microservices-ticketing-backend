package com.inventoryservice.Response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Data
public class VenueInventoryResponse {
    private long id;
    private String name;
    private long totalcapacity;
    
}
