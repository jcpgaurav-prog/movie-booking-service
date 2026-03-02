package com.gv.booking.repo;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import com.gv.booking.domain.SeatId;
import com.gv.booking.domain.SeatInventory;

public interface SeatRepo extends JpaRepository<SeatInventory, SeatId> {

    @Modifying
    @Transactional
    @Query("UPDATE SeatInventory s " +
           "SET s.status = 'LOCKED' " +
           "WHERE s.id.showId = :showId " +
           "AND s.id.seatNumber IN :seats " +
           "AND s.status = 'AVAILABLE'")
    int lockSeats(@Param("showId") String showId,
                  @Param("seats") List<String> seats);

    @Modifying
    @Transactional
    @Query("UPDATE SeatInventory s " +
           "SET s.status = 'BOOKED' " +
           "WHERE s.id.showId = :showId " +
           "AND s.id.seatNumber IN :seats " +
           "AND s.status = 'LOCKED'")
    int bookSeats(@Param("showId") String showId,
                  @Param("seats") List<String> seats);
}
