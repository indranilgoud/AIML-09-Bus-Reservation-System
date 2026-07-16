package com.busreservation.dto;

import lombok.Data;

import java.util.List;

@Data
public class BookingRequest {
    private Long userId;
    private Long scheduleId;
    private List<Long> seatIds;
}
