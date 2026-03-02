package com.gv.booking.dto;

import java.time.Instant;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class BookingResponse {

  private String bookingId;
  private String status;
  private int amount;
  private Instant createdAt;
  private List<String> seats;
  private String offerApplied;
}
