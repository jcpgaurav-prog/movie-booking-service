package com.gv.booking.service;

import java.time.LocalTime;
import java.time.ZoneOffset;

import org.springframework.stereotype.Service;

import com.gv.booking.domain.Show;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Service
public class OfferService {

  @Getter
  @Setter
  @AllArgsConstructor
  public static class OfferResult {
    private int discount;
    private String offerName;
  }

  public OfferResult bestOffer(Show show, int ticketCount) {
    int baseAmount = show.getBasePrice() * ticketCount;

    int thirdTicketDiscount = 0;
    if (ticketCount >= 3) {
      thirdTicketDiscount = show.getBasePrice() / 2;
    }

    int afternoonDiscount = 0;
    LocalTime t = show.getStartTime().atZone(ZoneOffset.UTC).toLocalTime();
    boolean afternoon = !t.isBefore(LocalTime.NOON) && t.isBefore(LocalTime.of(17, 0));
    if (afternoon) {
      afternoonDiscount = (int) (baseAmount * 0.20);
    }

    if (afternoonDiscount > thirdTicketDiscount) {
      return new OfferResult(afternoonDiscount, "AFTERNOON_20_PERCENT");
    }
    if (thirdTicketDiscount > 0) {
      return new OfferResult(thirdTicketDiscount, "THIRD_TICKET_50_PERCENT");
    }
    return new OfferResult(0, "NO_OFFER");
  }
}
