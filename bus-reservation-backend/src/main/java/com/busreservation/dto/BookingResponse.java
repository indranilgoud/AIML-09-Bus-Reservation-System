package com.busreservation.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
public class BookingResponse {
    private Long bookingId;
    private String busNumber;
    private String source;
    private String destination;
    private String travelDate;
    private List<String> seatNumbers;
    private Double totalAmount;
    private String status;
    private LocalDateTime bookingDate;
}
