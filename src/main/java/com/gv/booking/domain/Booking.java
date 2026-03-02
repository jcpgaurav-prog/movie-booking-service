package com.gv.booking.domain;

import lombok.Getter;
import lombok.Setter;

import javax.persistence.Entity;
import javax.persistence.Id;
import java.time.Instant;

@Entity
@Getter
@Setter
public class Booking {
    @Id
    private String bookingId;

    private String userId;
    private String showId;
    private String status; // PENDING | CONFIRMED
    private Integer amount;
    private Instant createdAt;
}
