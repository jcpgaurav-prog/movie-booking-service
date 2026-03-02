package com.gv.booking.domain;

import lombok.Getter;
import lombok.Setter;

import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.Table;

@Entity
@Table(name = "seat_inventory")
@Getter
@Setter
public class SeatInventory {
    @EmbeddedId
    private SeatId id;

    private String status; // AVAILABLE | LOCKED | BOOKED
}
