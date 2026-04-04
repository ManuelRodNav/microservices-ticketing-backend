package com.bookingservice.Events;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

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
