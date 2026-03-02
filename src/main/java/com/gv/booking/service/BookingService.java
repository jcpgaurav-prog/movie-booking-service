package com.gv.booking.service;

import com.gv.booking.domain.Booking;
import com.gv.booking.domain.Show;
import com.gv.booking.dto.BookingResponse;
import com.gv.booking.dto.CreateBookingRequest;
import com.gv.booking.repo.BookingRepo;
import com.gv.booking.repo.SeatRepo;
import com.gv.booking.repo.ShowRepo;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Service
public class BookingService {

    private final ShowRepo showRepo;
    private final SeatRepo seatRepo;
    private final BookingRepo bookingRepo;
    private final OfferService offerService;

    public BookingService(ShowRepo showRepo, SeatRepo seatRepo, BookingRepo bookingRepo, OfferService offerService) {
        this.showRepo = showRepo;
        this.seatRepo = seatRepo;
        this.bookingRepo = bookingRepo;
        this.offerService = offerService;
    }

    @Transactional
    public BookingResponse create(CreateBookingRequest req) {
        Show show = showRepo.findById(req.getShowId()).orElseThrow(() -> new RuntimeException("Show not found"));

        int updated = seatRepo.lockSeats(req.getShowId(), req.getSeatNumbers());
        if (updated != req.getSeatNumbers().size()) {
            throw new RuntimeException("Some seats are not available");
        }

        int baseAmount = show.getBasePrice() * req.getSeatNumbers().size();
        OfferService.OfferResult offer = offerService.bestOffer(show, req.getSeatNumbers().size());
        int finalAmount = Math.max(0, baseAmount - offer.getDiscount());

        String bookingId = "b-" + UUID.randomUUID();

        Booking b = new Booking();
        b.setBookingId(bookingId);
        b.setUserId(req.getUserId());
        b.setShowId(req.getShowId());
        b.setStatus("PENDING");
        b.setAmount(finalAmount);
        b.setCreatedAt(Instant.now());
        bookingRepo.save(b);

        return new BookingResponse(bookingId, b.getStatus(), finalAmount, b.getCreatedAt(), req.getSeatNumbers(), offer.getOfferName());
    }

    @Transactional
    public BookingResponse confirm(String bookingId, List<String> seats) {
        Booking b = bookingRepo.findById(bookingId).orElseThrow(() -> new RuntimeException("Booking not found"));
        if (!"PENDING".equals(b.getStatus())) throw new RuntimeException("Invalid booking state");

        seatRepo.bookSeats(b.getShowId(), seats);
        b.setStatus("CONFIRMED");
        bookingRepo.save(b);

        return new BookingResponse(b.getBookingId(), b.getStatus(), b.getAmount(), b.getCreatedAt(), seats, "AS_QUOTED");
    }
}
