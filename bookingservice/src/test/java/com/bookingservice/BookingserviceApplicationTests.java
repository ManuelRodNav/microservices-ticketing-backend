package com.bookingservice;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.kafka.core.KafkaTemplate;

import com.bookingservice.Entities.Customer;
import com.bookingservice.Client.InventoryServiceClient;
import com.bookingservice.Repository.CustomerRepository;
import com.bookingservice.services.bookingService;
import com.bookingservice.Response.BookingResponse;
import org.mockito.junit.jupiter.MockitoExtension;
import com.bookingservice.BookingRequest;
import com.bookingservice.Response.InventoryResponse;
import org.junit.jupiter.api.Assertions;
import com.bookingservice.Events.BookingEvents;
@ExtendWith(MockitoExtension.class)
class BookingserviceApplicationTests {
@Mock
    private CustomerRepository customerRepositoryTest; 

    @Mock
    private InventoryServiceClient inventoryServiceClientTest; 

    @Mock
    private KafkaTemplate<String, BookingEvents> kafkatemplate; 
    @InjectMocks
    private bookingService bookingServiceTest;
	
	@Test
	void contextLoads() {
	}

	@Test
	void testBookingCreation() {
		BookingRequest bookingRequest = new BookingRequest();
		bookingRequest.setUserid(1L);
		bookingRequest.setEventid(1L);
		bookingRequest.setTicketcount(2);
		Customer customer = new Customer();
		customer.setId(1L);
		customer.setName("Test User");
		InventoryResponse inventoryResponse = new InventoryResponse();
		inventoryResponse.setCapacity(10L);
		inventoryResponse.setPrice_ticket(50.0);

		Mockito.when(customerRepositoryTest.findbyId(1L)).thenReturn(customer);
		Mockito.when(inventoryServiceClientTest.getInventory(1L)).thenReturn(inventoryResponse);

		var result = bookingServiceTest.createBooking(bookingRequest);
		Assertions.assertNotNull(result, "El resultado no debería ser nulo");
		Assertions.assertEquals(1L, result.getUserid(), "El ID del usuario debería ser 1");
		Mockito.verify(customerRepositoryTest, Mockito.times(1)).findbyId(1L);
		Mockito.verify(inventoryServiceClientTest, Mockito.times(1)).getInventory(1L);
		Mockito.verify(kafkatemplate, Mockito.times(1)).send(Mockito.eq("booking"), Mockito.any());
	}
	
}
