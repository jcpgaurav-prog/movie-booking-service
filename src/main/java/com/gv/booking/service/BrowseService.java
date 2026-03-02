package com.gv.booking.service;

import com.gv.booking.dto.BrowseResponse;
import com.gv.booking.repo.ShowRepo;
import org.springframework.stereotype.Service;

import java.time.*;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class BrowseService {

    private final ShowRepo showRepo;

    public BrowseService(ShowRepo showRepo) {
        this.showRepo = showRepo;
    }

    public BrowseResponse browse(String city, String movieName, LocalDate date) {
        Instant start = date.atStartOfDay(ZoneOffset.UTC).toInstant();
        Instant end = date.plusDays(1).atStartOfDay(ZoneOffset.UTC).toInstant();

        List<BrowseResponse.ShowInfo> shows = showRepo
                .findByCityIgnoreCaseAndMovieNameIgnoreCaseAndStartTimeBetween(city, movieName, start, end)
                .stream()
                .map(s -> new BrowseResponse.ShowInfo(s.getShowId(), s.getStartTime(), s.getBasePrice()))
                .collect(Collectors.toList());

        return new BrowseResponse(city, movieName, date.toString(), shows);
    }
}
