package com.gv.booking.domain;

import lombok.Getter;
import lombok.Setter;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import java.time.Instant;

@Entity
@Table(name = "show_tbl")
@Getter
@Setter
public class Show {
    @Id
    private String showId;

    private String city;
    private String movieName;
    private Instant startTime;
    private Integer basePrice;
}
