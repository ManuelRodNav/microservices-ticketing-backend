package com.bookingservice.Response;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data 
@AllArgsConstructor
@NoArgsConstructor
public class BookingResponse {
  private Long userid;
  private Long eventid;
  private Long ticketcount;
  private BigDecimal totalprice;
}
