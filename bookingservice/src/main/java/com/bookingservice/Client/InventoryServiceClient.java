package com.bookingservice.Client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.bookingservice.Response.InventoryResponse;
@Service
public class InventoryServiceClient {

@Value("${inventory.service.url}")
private String inventoryserviceurl;
public InventoryResponse getInventory( long eventId){
    RestTemplate restTemplate = new RestTemplate();
    return restTemplate.getForObject(inventoryserviceurl + "event/" +  eventId  , InventoryResponse.class);
}    
}
