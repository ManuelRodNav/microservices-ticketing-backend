package com.orderservice.Service;

import lombok.extern.slf4j.Slf4j;
import com.orderservice.Entity.Order;
import com.orderservice.Repository.orderRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CachePut;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import com.bookingservice.Events.BookingEvents;
import com.orderservice.Client.InventoryClient;

@Service
@Slf4j
public class orderService {
    @Autowired
    private orderRepository orderRepository;
    @Autowired
    private InventoryClient inventoryClient;
@KafkaListener(topics = "booking", groupId = "order-service")
public void orderevent(BookingEvents bookingEvent){
    log.info("Received booking event: {}", bookingEvent);
    //Create order  object for DB
    Order order = createOrder(bookingEvent) ;
    orderRepository.saveAndFlush(order);
    //update inventory
    inventoryClient.updateInventory(bookingEvent.getEventID(), bookingEvent.getTicketcount());
   log.info("Order created and inventory updated for event ID: {}", bookingEvent.getEventID());

    //Create inventory client


}
@CachePut(value = "orders", key = "#bookingEvent.eventID")
public Order createOrder(BookingEvents bookingEvent){
    Order order = new Order();
    order.setCustomerId(bookingEvent.getUserId());
    order.setEventId(bookingEvent.getEventID());
    order.setQuantity(bookingEvent.getTicketcount());
    order.setTotal(bookingEvent.getTotalprice().doubleValue());
    return order;
    }
}
