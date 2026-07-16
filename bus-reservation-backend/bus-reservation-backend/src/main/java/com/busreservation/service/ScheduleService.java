package com.busreservation.service;

import com.busreservation.dto.ScheduleResponse;
import com.busreservation.dto.SeatResponse;
import com.busreservation.entity.Schedule;
import com.busreservation.entity.Seat;
import com.busreservation.repository.ScheduleRepository;
import com.busreservation.repository.SeatRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ScheduleService {

    private final ScheduleRepository scheduleRepository;
    private final SeatRepository seatRepository;

    public List<ScheduleResponse> search(String source, String destination, LocalDate travelDate) {
        List<Schedule> schedules = scheduleRepository
                .findByRoute_SourceIgnoreCaseAndRoute_DestinationIgnoreCaseAndTravelDate(source, destination, travelDate);

        return schedules.stream().map(s -> {
            long availableSeats = seatRepository.findBySchedule_Id(s.getId())
                    .stream().filter(seat -> !seat.isBooked()).count();

            return new ScheduleResponse(
                    s.getId(),
                    s.getBus().getBusNumber(),
                    s.getBus().getBusType(),
                    s.getBus().getOperatorName(),
                    s.getRoute().getSource(),
                    s.getRoute().getDestination(),
                    s.getTravelDate(),
                    s.getDepartureTime(),
                    s.getArrivalTime(),
                    s.getFare(),
                    availableSeats
            );
        }).collect(Collectors.toList());
    }

    public List<SeatResponse> getSeats(Long scheduleId) {
        List<Seat> seats = seatRepository.findBySchedule_Id(scheduleId);
        return seats.stream()
                .map(seat -> new SeatResponse(seat.getId(), seat.getSeatNumber(), seat.isBooked()))
                .collect(Collectors.toList());
    }
}
