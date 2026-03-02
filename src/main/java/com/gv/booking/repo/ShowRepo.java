package com.gv.booking.repo;

import com.gv.booking.domain.Show;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.Instant;
import java.util.List;

public interface ShowRepo extends JpaRepository<Show, String> {
    List<Show> findByCityIgnoreCaseAndMovieNameIgnoreCaseAndStartTimeBetween(
            String city, String movieName, Instant start, Instant end
    );
}
