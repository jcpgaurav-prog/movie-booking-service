package com.gv.booking.repo;

import com.gv.booking.domain.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingRepo extends JpaRepository<Booking, String> {}
