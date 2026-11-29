CREATE DATABASE IF NOT EXISTS bus_booking_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE bus_booking_db;

-- IMPORTANT: This removes the legacy single-passenger booking table.
-- Export/backup any old bus_bookings records before running this file.
DROP TABLE IF EXISTS bus_bookings;

CREATE TABLE bus_bookings (
  record_id BIGINT NOT NULL AUTO_INCREMENT,
  booking_id INT NOT NULL,
  pnr VARCHAR(12) NOT NULL,
  passenger_name VARCHAR(100) NOT NULL,
  passenger_age INT NOT NULL,
  bus_number VARCHAR(20) NOT NULL,
  source VARCHAR(50) NOT NULL,
  destination VARCHAR(50) NOT NULL,
  travel_date DATE NOT NULL,
  seat_number INT NOT NULL,
  berth_type CHAR(1) NOT NULL,
  ticket_fare DOUBLE NOT NULL,
  user_email VARCHAR(120),
  PRIMARY KEY (record_id),
  UNIQUE KEY uq_bus_booking_pnr (pnr),
  KEY idx_bus_booking_group (booking_id),
  KEY idx_bus_booking_seat (bus_number, travel_date, berth_type, seat_number),
  CONSTRAINT chk_bus_booking_age CHECK (passenger_age BETWEEN 0 AND 120),
  CONSTRAINT chk_bus_booking_seat CHECK (seat_number BETWEEN 1 AND 15),
  CONSTRAINT chk_bus_booking_berth CHECK (berth_type IN ('L','U'))
);

CREATE TABLE IF NOT EXISTS bus_users (
  id BIGINT NOT NULL AUTO_INCREMENT,
  email VARCHAR(120) NOT NULL,
  full_name VARCHAR(100) NOT NULL,
  password_hash VARCHAR(120) NOT NULL,
  PRIMARY KEY (id),
  UNIQUE KEY uq_bus_users_email (email)
);
