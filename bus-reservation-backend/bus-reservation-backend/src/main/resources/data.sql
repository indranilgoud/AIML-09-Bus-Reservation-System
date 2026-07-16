-- Buses
INSERT INTO buses (bus_number, bus_type, total_seats, operator_name) VALUES
('KA-01-AB-1234', 'AC Sleeper', 30, 'Orange Travels'),
('TS-02-CD-5678', 'Non-AC Seater', 40, 'Kaveri Travels'),
('AP-03-EF-9012', 'AC Seater', 35, 'SRS Travels');

-- Routes
INSERT INTO routes (source, destination, distance_km) VALUES
('Hyderabad', 'Bangalore', 570),
('Hyderabad', 'Chennai', 625),
('Bangalore', 'Chennai', 350);

-- Schedules (adjust travel_date to today/tomorrow so search results show up during your demo)
INSERT INTO schedules (bus_id, route_id, travel_date, departure_time, arrival_time, fare) VALUES
(1, 1, CURRENT_DATE, '20:00:00', '06:00:00', 1200.00),
(2, 1, CURRENT_DATE, '21:30:00', '07:30:00', 800.00),
(3, 2, CURRENT_DATE, '19:00:00', '05:00:00', 1100.00),
(1, 1, CURRENT_DATE + 1, '20:00:00', '06:00:00', 1200.00);

-- Seats for schedule 1 (30 seats matching bus 1's total_seats)
INSERT INTO seats (schedule_id, seat_number, booked) VALUES
(1, 'A1', false), (1, 'A2', false), (1, 'A3', false), (1, 'A4', false), (1, 'A5', false),
(1, 'A6', false), (1, 'A7', false), (1, 'A8', false), (1, 'A9', false), (1, 'A10', true);

-- Seats for schedule 2
INSERT INTO seats (schedule_id, seat_number, booked) VALUES
(2, 'B1', false), (2, 'B2', false), (2, 'B3', false), (2, 'B4', false), (2, 'B5', false),
(2, 'B6', true), (2, 'B7', false), (2, 'B8', false);

-- Seats for schedule 3
INSERT INTO seats (schedule_id, seat_number, booked) VALUES
(3, 'C1', false), (3, 'C2', false), (3, 'C3', false), (3, 'C4', false), (3, 'C5', false);

-- Seats for schedule 4
INSERT INTO seats (schedule_id, seat_number, booked) VALUES
(4, 'A1', false), (4, 'A2', false), (4, 'A3', false), (4, 'A4', false), (4, 'A5', false);
