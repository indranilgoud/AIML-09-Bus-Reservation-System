package com.busreservation.entity;

import jakarta.persistence.*;
import lombok.Data;

// Junction table: resolves the many-to-many between Booking and Seat
// (one booking can have many seats; kept as its own table rather than
// a plain @ManyToMany so we can extend it later - e.g. per-seat price).
@Entity
@Table(name = "booking_seats")
@Data
public class BookingSeat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "booking_id")
    private Booking booking;

    @ManyToOne
    @JoinColumn(name = "seat_id")
    private Seat seat;
}
