package com.busreservation.service;

import com.busreservation.dto.BookingRequest;
import com.busreservation.dto.BookingResponse;
import com.busreservation.entity.*;
import com.busreservation.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BookingService {

    private final BookingRepository bookingRepository;
    private final BookingSeatRepository bookingSeatRepository;
    private final SeatRepository seatRepository;
    private final ScheduleRepository scheduleRepository;
    private final UserRepository userRepository;

    @Transactional
    public BookingResponse createBooking(BookingRequest request) {
        Schedule schedule = scheduleRepository.findById(request.getScheduleId())
                .orElseThrow(() -> new RuntimeException("Schedule not found"));

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        List<Seat> seats = seatRepository.findAllById(request.getSeatIds());

        if (seats.size() != request.getSeatIds().size()) {
            throw new RuntimeException("One or more selected seats do not exist");
        }

        for (Seat seat : seats) {
            if (seat.isBooked()) {
                throw new RuntimeException("Seat " + seat.getSeatNumber() + " is already booked. Please refresh and try again.");
            }
        }

        // Mark seats booked
        for (Seat seat : seats) {
            seat.setBooked(true);
        }
        seatRepository.saveAll(seats);

        // Create booking
        Booking booking = new Booking();
        booking.setUser(user);
        booking.setSchedule(schedule);
        booking.setStatus("CONFIRMED");
        booking.setTotalAmount(schedule.getFare() * seats.size());
        booking = bookingRepository.save(booking);

        // Create junction rows
        for (Seat seat : seats) {
            BookingSeat bs = new BookingSeat();
            bs.setBooking(booking);
            bs.setSeat(seat);
            bookingSeatRepository.save(bs);
        }

        return toResponse(booking, seats.stream().map(Seat::getSeatNumber).collect(Collectors.toList()));
    }

    public List<BookingResponse> getUserBookings(Long userId) {
        List<Booking> bookings = bookingRepository.findByUser_IdOrderByBookingDateDesc(userId);
        return bookings.stream().map(b -> {
            List<String> seatNumbers = bookingSeatRepository.findByBooking_Id(b.getId())
                    .stream().map(bs -> bs.getSeat().getSeatNumber()).collect(Collectors.toList());
            return toResponse(b, seatNumbers);
        }).collect(Collectors.toList());
    }

    @Transactional
    public void cancelBooking(Long bookingId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        if ("CANCELLED".equals(booking.getStatus())) {
            throw new RuntimeException("Booking is already cancelled");
        }

        // Free up the seats
        List<BookingSeat> bookingSeats = bookingSeatRepository.findByBooking_Id(bookingId);
        for (BookingSeat bs : bookingSeats) {
            Seat seat = bs.getSeat();
            seat.setBooked(false);
            seatRepository.save(seat);
        }

        booking.setStatus("CANCELLED");
        bookingRepository.save(booking);
    }

    private BookingResponse toResponse(Booking booking, List<String> seatNumbers) {
        Schedule schedule = booking.getSchedule();
        return new BookingResponse(
                booking.getId(),
                schedule.getBus().getBusNumber(),
                schedule.getRoute().getSource(),
                schedule.getRoute().getDestination(),
                schedule.getTravelDate().toString(),
                seatNumbers,
                booking.getTotalAmount(),
                booking.getStatus(),
                booking.getBookingDate()
        );
    }
}
