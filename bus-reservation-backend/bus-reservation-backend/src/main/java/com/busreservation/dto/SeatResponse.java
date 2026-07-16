package com.busreservation.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class SeatResponse {
    private Long seatId;
    private String seatNumber;
    private boolean booked;
}
