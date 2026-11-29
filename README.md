# Karnataka Sleeper Bus Booking System

Web application built with Java 17, Spring Boot, Spring Web, Spring Data JPA, Hibernate, MySQL, HTML, CSS, vanilla JavaScript and Bootstrap 5.

## Features
- Passenger account registration/login (passwords stored using BCrypt hashes)
- Passenger profile/login identity and account-owned booking history
- All directed routes between Bengaluru, Mysuru, Hubballi, Mangaluru, Belagavi and Shivamogga
- Two generated coach schedules for each directed city pair (60 schedules total)
- 30 berths per coach: 15 lower (L01-L15) and 15 upper (U01-U15)
- Multiple passengers per booking, up to 6; passenger name and age captured per berth
- Shared Booking ID for one booking group; unique 6-character PNR per passenger ticket
- Booking IDs are allocated using the lowest currently unused positive integer; a group ID is reusable once all its tickets have been deleted
- QR payment step with a payment confirmation action (simulation; no real payment provider integration or payment verification)
- Passenger search by Booking ID and PNR, viewing/printing tickets, cancelling individual PNR tickets
- Admin login, dashboard metrics, route/date/passenger filtering, Booking ID and PNR search, editing and ticket cancellation
- Backend seat availability validation and HTTP 204 cancellation handling

## Tech stack
- Frontend: HTML5, CSS3, Vanilla JavaScript, Bootstrap 5, Bootstrap Icons
- Backend: Java 17, Spring Boot 3.3.5, Spring Web REST, Spring Data JPA, Bean Validation
- ORM: Hibernate
- Database: MySQL
- Password hashing: BCrypt via Spring Security Crypto (crypto library only; not the Spring Security web authentication framework)
- Build: Maven
- IDE: Eclipse

## Database setup
1. Back up the current database if it has existing booking records.
2. Run `database-setup.sql` in MySQL. **This script drops the existing `bus_bookings` table to replace the old schema**. It cannot safely migrate old booking records into the group-ticket schema.
3. Start MySQL.
4. Open the project as an Existing Maven Project in Eclipse.
5. Run `BusBookingApplication.java`.
6. Visit `http://localhost:8080/`.

`application.properties` uses XAMPP-style defaults (root user, blank password). Override environment variables if needed:
- `MYSQL_URL`
- `MYSQL_USERNAME`
- `MYSQL_PASSWORD`
- `ADMIN_USERNAME` (default `admin`)
- `ADMIN_PASSWORD` (default `ChangeMeAdmin123!`)

Set a new admin password before using this outside a local demonstration environment.


## Payment QR note
The QR payment UI is a simulation. The UPI ID in `app.js` (`karnatakasleeper@upi`) is a placeholder and is not a verified merchant account. The Done button does not verify a bank/UPI transaction. Do not use it to accept real payments until a payment provider and server-side payment verification are integrated.


## API overview
- `POST /api/auth/register`
- `POST /api/auth/login`
- `POST /api/auth/logout`
- `GET /api/auth/me`
- `POST /api/auth/admin/login`
- `POST /api/auth/admin/logout`
- `GET /api/auth/admin/status`
- `POST /api/v1/bus-bookings/group` (authenticated passenger; JSON array of ticket DTOs)
- `GET /api/v1/bus-bookings/availability?busNumber=...&travelDate=YYYY-MM-DD`
- `GET /api/v1/bus-bookings/user`
- `GET /api/v1/bus-bookings/pnr/{pnr}`
- `GET /api/v1/bus-bookings/group/{bookingId}`
- `GET /api/v1/bus-bookings` (admin)
- `PUT /api/v1/bus-bookings/{recordId}` (admin)
- `DELETE /api/v1/bus-bookings/pnr/{pnr}` (passenger cancels own ticket)
- `DELETE /api/v1/bus-bookings/admin/pnr/{pnr}` (admin)
- `DELETE /api/v1/bus-bookings/group/{bookingId}` (admin group cancellation)
- Admin reports: `/reports/route`, `/reports/date`, `/reports/passenger`

## Verification
JavaScript syntax was checked with Node. The HTML IDs referenced by the JavaScript were checked for existence and duplicates. Maven compilation, MySQL integration, and browser end-to-end testing could not be run in this environment because Maven is not installed and a MySQL service is not available. Review the console and test the flows in Eclipse before considering this production-ready.
