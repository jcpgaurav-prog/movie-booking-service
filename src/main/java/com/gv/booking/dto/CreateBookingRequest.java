package com.gv.booking.dto;

import java.util.List;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateBookingRequest {

  @NotBlank private String userId;

  @NotBlank private String showId;

  @NotEmpty private List<String> seatNumbers;
}
