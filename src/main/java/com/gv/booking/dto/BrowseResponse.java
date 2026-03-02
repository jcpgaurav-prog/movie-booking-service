package com.gv.booking.dto;

import java.time.Instant;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class BrowseResponse {

  private String city;
  private String movieName;
  private String date;
  private List<ShowInfo> shows;

  @Getter
  @Setter
  @AllArgsConstructor
  public static class ShowInfo {
    private String showId;
    private Instant startTime;
    private int basePrice;
  }
}
