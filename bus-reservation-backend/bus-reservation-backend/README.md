# Bus Reservation Backend — Setup

## 1. Prerequisites
- Java 17+
- Maven (or use your IDE's built-in Maven)
- MySQL running locally

## 2. Configure database password
Open `src/main/resources/application.properties` and replace:
```
spring.datasource.password=YOUR_MYSQL_PASSWORD
```
with your actual MySQL root password. You do NOT need to manually create the database —
`createDatabaseIfNotExist=true` in the URL handles that.

## 3. Run it
**From IntelliJ/Eclipse:** Import as a Maven project, then run `BusReservationBackendApplication.java`.

**From terminal:**
```bash
mvn spring-boot:run
```

The app starts on `http://localhost:8080`.

## 4. Important behavior to know
`ddl-auto=create-drop` means tables are dropped and recreated (with fresh seed data from
`data.sql`) **every time you restart the app**. This is intentional for a 2-day project — it
means every run starts clean, so you'll never see duplicate seed rows piling up. The tradeoff:
any bookings you make will be wiped when you restart the backend. That's fine for demo/dev;
just don't restart mid-demo.

## 5. Test with Postman before touching React
1. `POST /api/auth/register` — body: `{"name":"Test User","email":"test@test.com","password":"pass123","phone":"9999999999"}`
2. `POST /api/auth/login` — body: `{"email":"test@test.com","password":"pass123"}` → note the `userId` returned
3. `GET /api/schedules/search?source=Hyderabad&destination=Bangalore&date=2026-07-11` (use today's date — seed data uses `CURRENT_DATE`)
4. `GET /api/schedules/1/seats` → note a few `seatId`s that have `"booked": false`
5. `POST /api/bookings` — body: `{"userId":1,"scheduleId":1,"seatIds":[1,2]}`
6. `GET /api/bookings/user/1` → see your booking
7. `DELETE /api/bookings/1` → cancels it, frees the seats

If all 7 steps work, your backend is done. Move to React.

## 6. CORS
Already configured for `http://localhost:3000` (default Create React App port) in
`config/CorsConfig.java`. If you run React on a different port, update that file.

## 7. Known limitations (mention these if asked in viva — they show you understand the tradeoffs)
- No JWT/session auth — `userId` is just passed from the frontend after login. Fine for a
  student project demo, not production-ready.
- No seat-locking for concurrent bookings — two users could theoretically both grab the same
  seat in the same instant. The `@Transactional` + booked-check in `BookingService` prevents
  the worst case (double-booking commits) but doesn't handle true race conditions without
  pessimistic locking.
- Payment is not integrated — booking is "confirmed" immediately without a payment step.
