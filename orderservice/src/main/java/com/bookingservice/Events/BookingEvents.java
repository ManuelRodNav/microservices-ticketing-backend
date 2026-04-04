package com.bookingservice.Events;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BookingEvents {
    private long userId;
    private long eventID;
    private long ticketcount;
    private BigDecimal totalprice;
}