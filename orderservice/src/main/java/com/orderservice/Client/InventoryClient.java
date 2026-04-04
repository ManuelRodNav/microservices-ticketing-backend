package com.orderservice.Client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class InventoryClient {
    @Value("${inventory.service.url}")
    private String inventoryServiceClienturl;
    public ResponseEntity<Void> updateInventory(Long eventId, Long quantity){
        RestTemplate restTemplate = new RestTemplate();
        String url = inventoryServiceClienturl  + "/event/" +  eventId + "/capacity/" + quantity;
         restTemplate.put(url, null);
         return ResponseEntity.ok().build();
    }

}
