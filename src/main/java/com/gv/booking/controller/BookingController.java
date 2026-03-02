package com.gv.booking.controller;

import com.gv.booking.dto.BookingResponse;
import com.gv.booking.dto.CreateBookingRequest;
import com.gv.booking.service.BookingService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/v1/bookings")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @PostMapping
    public ResponseEntity<BookingResponse> create(@Valid @RequestBody CreateBookingRequest req) {
        return ResponseEntity.ok(bookingService.create(req));
    }

    @PostMapping("/{bookingId}/confirm")
    public ResponseEntity<BookingResponse> confirm(@PathVariable String bookingId,
                                                   @RequestBody List<String> seats) {
        return ResponseEntity.ok(bookingService.confirm(bookingId, seats));
    }
}
