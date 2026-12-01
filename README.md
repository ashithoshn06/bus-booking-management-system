<div align="center">

# 🚌 Karnataka Sleeper
### Intercity Sleeper Bus Booking & Management System

**Search your route. Choose your berth. Manage every booking.**

A full-stack web application built to demonstrate an end-to-end sleeper bus reservation experience across major cities in Karnataka — with passenger accounts, berth selection, group tickets, unique PNRs, and an administrator dashboard.

<p>
  <img src="https://img.shields.io/badge/Java-17-orange?logo=openjdk&logoColor=white" alt="Java 17">
  <img src="https://img.shields.io/badge/Spring%20Boot-3.3.5-6DB33F?logo=springboot&logoColor=white" alt="Spring Boot 3.3.5">
  <img src="https://img.shields.io/badge/MySQL-Database-4479A1?logo=mysql&logoColor=white" alt="MySQL">
  <img src="https://img.shields.io/badge/Maven-Build-C71A36?logo=apachemaven&logoColor=white" alt="Maven">
  <img src="https://img.shields.io/badge/Bootstrap-5-7952B3?logo=bootstrap&logoColor=white" alt="Bootstrap 5">
  <img src="https://img.shields.io/badge/License-Not%20specified-lightgrey" alt="License not specified">
</p>

**Tags:** `Bus Booking` · `Java` · `Spring Boot` · `Spring Data JPA` · `Hibernate` · `MySQL` · `REST API` · `Bootstrap` · `Vanilla JavaScript` · `Maven`

[Repository](https://github.com/ashithoshn06/bus-booking-management-system) · [Report an issue](https://github.com/ashithoshn06/bus-booking-management-system/issues)

</div>

---

## 📌 Table of Contents

- [Introduction](#-introduction)
- [About the Project](#-about-the-project)
- [Application Architecture](#-application-architecture)
- [Application Walkthrough](#-application-walkthrough)
- [Core Features](#-core-features)
- [Technology Stack](#-technology-stack)
- [Project Structure](#-project-structure)
- [Database Design](#-database-design)
- [Installation and Setup](#-installation-and-setup)
- [Running the Application](#-running-the-application)
- [API Reference](#-api-reference)
- [Configuration](#-configuration)
- [Important Notes](#-important-notes)
- [Future Improvements](#-future-improvements)

---

## 🚀 Introduction

Booking a sleeper bus should be straightforward for passengers and manageable for administrators. **Karnataka Sleeper** brings both sides of that experience into one web application.

Passengers can explore intercity routes, view coach options, select lower or upper berths, enter individual passenger details, and receive separate e-tickets with unique PNRs. Administrators get a central dashboard to review reservations, search tickets, edit passenger details, and manage cancellations.

The project is developed using **Java 17 and Spring Boot**, with a MySQL database and a responsive browser-based interface. It demonstrates how a layered Java application can connect a user-facing booking workflow to REST APIs, business logic, and persistent storage.

> **Project goal:** Build a practical, understandable example of a full-stack bus reservation system — from route search to ticket management.

## 🧭 About the Project

Karnataka Sleeper models an intercity sleeper-booking workflow for six cities:

- Bengaluru
- Mysuru
- Hubballi
- Mangaluru
- Belagavi
- Shivamogga

The application generates coach options for each directed city pair. With six cities, this creates 30 possible one-way city pairs and two coach options per pair.

Each coach is presented with a 30-berth layout:
- **15 lower berths:** L01–L15
- **15 upper berths:** U01–U15

A passenger can select up to six berths in one booking. Each passenger receives an individual PNR, while all passengers in the same group share one Booking ID.

The frontend is served directly by Spring Boot from the application's static resources. This keeps the project deployment simple: one Spring Boot service serves both the website and its REST API.

## 🏗️ Application Architecture

The application follows a layered architecture. Each layer has a distinct responsibility, keeping request handling, business rules, database access, and user-interface code separate.

```mermaid
flowchart TD
    A["Passenger / Administrator"] --> B["Web Browser"]
    B --> C["HTML · CSS · Bootstrap · JavaScript"]
    C --> D["Spring Boot REST Controllers"]
    D --> E["Service Layer"]
    E --> F["Repository Layer"]
    F --> G["Spring Data JPA / Hibernate"]
    G --> H[("MySQL Database")]

    D --> I["Session-based Authentication"]
    I --> J["BCrypt Password Hashing"]
    E --> K["Booking, PNR & Berth Validation"]
```

### Layer Responsibilities

| Layer | Responsibility |
|---|---|
| Presentation | Renders the passenger and administrator interfaces in the browser |
| Controller | Exposes REST endpoints and handles HTTP requests and responses |
| Service | Applies booking rules, validates berth availability, generates Booking IDs and PNRs |
| Repository | Reads and writes application data using Spring Data JPA |
| Entity | Maps Java objects to database tables |
| Database | Stores passenger accounts and booking records |

### Request Flow

1. A passenger performs an action in the browser.
2. Vanilla JavaScript sends an HTTP request to a Spring Boot REST endpoint.
3. The controller validates the request and checks the session where authentication is required.
4. The service layer applies the booking or account rules.
5. The repository communicates with MySQL through Hibernate/JPA.
6. The API returns a response that the frontend uses to update the interface.

## 🖥️ Application Walkthrough

The following images are stored in the repository's `photos/` directory.

### 1. Main Dashboard

The landing dashboard introduces the booking interface and provides access to the main passenger and administrator actions.

<p align="center">
  <img src="https://raw.githubusercontent.com/ashithoshn06/bus-booking-management-system/main/photos/dashboard.jpg" alt="Karnataka Sleeper main dashboard" width="900">
</p>

### 2. Bus Search

Passengers choose their source city, destination city, and journey date to view the available coach options for that route.

<p align="center">
  <img src="https://raw.githubusercontent.com/ashithoshn06/bus-booking-management-system/main/photos/bus%20search.jpg" alt="Bus search interface" width="900">
</p>

### 3. Passenger Login

Passengers can create an account or sign in to access their profile and booking history.

<p align="center">
  <img src="https://raw.githubusercontent.com/ashithoshn06/bus-booking-management-system/main/photos/login.jpg" alt="Passenger login interface" width="900">
</p>

### 4. Berth Selection

The berth-selection screen separates the lower and upper decks. Available, selected, and occupied berths are shown with different visual states.

<p align="center">
  <img src="https://raw.githubusercontent.com/ashithoshn06/bus-booking-management-system/main/photos/berth%20selection.jpg" alt="Lower and upper berth selection" width="900">
</p>

### 5. Passenger Details

For group bookings, each selected berth has its own passenger name and age fields.

<p align="center">
  <img src="https://raw.githubusercontent.com/ashithoshn06/bus-booking-management-system/main/photos/passenger%20details.jpg" alt="Passenger details form for selected berths" width="900">
</p>

### 6. Payment Step — Interface Preview

The application contains a QR-based payment screen and a confirmation action. **This is a simulated payment flow, not a live or verified UPI transaction.** The image below is retained as a visual reference for a possible future payment integration.

<p align="center">
  <img src="https://raw.githubusercontent.com/ashithoshn06/bus-booking-management-system/main/photos/sample%20payment%20gateway%20for%20future%20integration.jpg" alt="Payment interface reference for future integration" width="900">
</p>

### 7. Ticket Generation

After the booking confirmation action, the application creates ticket records and displays the generated ticket details.

<p align="center">
  <img src="https://raw.githubusercontent.com/ashithoshn06/bus-booking-management-system/main/photos/ticket%20generation.jpg" alt="Generated passenger tickets" width="900">
</p>

### 8. My Bookings

Logged-in passengers can review their own booking history and look up tickets using a PNR or Booking ID.

<p align="center">
  <img src="https://raw.githubusercontent.com/ashithoshn06/bus-booking-management-system/main/photos/my%20booking%20dashboard.jpg" alt="Passenger My Bookings dashboard" width="900">
</p>

### 9. Administrator Login

The administrator interface is protected by a separate login flow.

<p align="center">
  <img src="https://raw.githubusercontent.com/ashithoshn06/bus-booking-management-system/main/photos/admin%20login.jpg" alt="Administrator login screen" width="900">
</p>

### 10. Administrator Dashboard

Administrators can review booking metrics, search records, filter by route/date/passenger, edit tickets, and manage cancellations.

<p align="center">
  <img src="https://raw.githubusercontent.com/ashithoshn06/bus-booking-management-system/main/photos/admin%20dashboard%20has%20all%20controls.jpg" alt="Administrator dashboard with booking management controls" width="900">
</p>

## ✨ Core Features

### Passenger Features

- Passenger registration and login.
- Password hashing using BCrypt.
- Passenger profile and account-owned booking history.
- Search for coach options between supported Karnataka cities.
- View lower and upper sleeper berths.
- Select up to six berths in a group booking.
- Enter a separate name and age for every passenger.
- Create a shared Booking ID for a booking group.
- Generate a unique six-character PNR for each passenger ticket.
- Search tickets by PNR or Booking ID.
- View and print generated tickets.
- Cancel an individual ticket belonging to the logged-in passenger.

### Administrator Features

- Separate administrator login and session.
- Dashboard metrics and booking overview.
- View booking records.
- Search by PNR or Booking ID.
- Filter bookings by route, journey date, or passenger name.
- Edit passenger and journey details.
- Cancel an individual ticket.
- Cancel all tickets belonging to a Booking ID.

### Booking and Berth Rules

- One coach has 30 berths: 15 lower and 15 upper.
- Lower berth labels use the `L` prefix; upper berth labels use the `U` prefix.
- A booking group can contain up to six passengers.
- Each passenger ticket has its own PNR.
- All tickets created in one group share a Booking ID.
- The backend checks berth availability before saving a booking.
- The lowest currently unused positive Booking ID is allocated to a new group.

## 🧰 Technology Stack

| Area | Technology | Usage |
|---|---|---|
| Programming language | Java 17 | Backend application |
| Backend framework | Spring Boot 3.3.5 | Application startup and REST APIs |
| Web layer | Spring Web | HTTP endpoints |
| Persistence | Spring Data JPA | Repository and database access |
| ORM | Hibernate | Object-relational mapping |
| Database | MySQL | Passenger and booking data |
| Validation | Jakarta Bean Validation | Request validation |
| Password hashing | BCrypt via Spring Security Crypto | Passenger password hashes |
| Frontend | HTML5, CSS3 | Page structure and styling |
| Frontend scripting | Vanilla JavaScript | UI interactions and API calls |
| UI framework | Bootstrap 5 | Responsive layout and components |
| Icons | Bootstrap Icons | Interface icons |
| Build tool | Maven | Dependency management and packaging |
| IDE | Eclipse IDE | Development environment |
| Containerization | Docker | Cloud deployment packaging |

## 📁 Project Structure

The main application files are organized as follows:

```text
bus-booking-management-system/
│
├── photos/
│   ├── admin dashboard has all controls.jpg
│   ├── admin login.jpg
│   ├── berth selection.jpg
│   ├── bus search.jpg
│   ├── dashboard.jpg
│   ├── login.jpg
│   ├── my booking dashboard.jpg
│   ├── passenger details.jpg
│   ├── sample payment gateway for future integration.jpg
│   └── ticket generation.jpg
│
├── src/
│   └── main/
│       ├── java/com/example/busbooking/
│       │   ├── controller/
│       │   │   ├── AuthController.java
│       │   │   ├── BusBookingController.java
│       │   │   └── GlobalExceptionHandler.java
│       │   ├── dto/
│       │   │   └── BusBookingDTO.java
│       │   ├── entity/
│       │   │   ├── BusBooking.java
│       │   │   └── BusUser.java
│       │   ├── repository/
│       │   │   ├── BusBookingRepository.java
│       │   │   └── BusUserRepository.java
│       │   ├── service/
│       │   │   ├── BusBookingService.java
│       │   │   ├── BookingNotFoundException.java
│       │   │   └── DuplicateSeatException.java
│       │   └── BusBookingApplication.java
│       │
│       └── resources/
│           ├── static/
│           │   ├── index.html
│           │   └── app.js
│           └── application.properties
│
├── database-setup.sql
├── Dockerfile
├── .dockerignore
├── pom.xml
└── README.md
```

## 🗄️ Database Design

The database setup script creates the `bus_booking_db` database and defines the following tables:

### `bus_users`

Stores passenger account details:
- `id`
- `email`
- `full_name`
- `password_hash`

### `bus_bookings`

Stores one record per passenger ticket:
- `record_id` — unique database record identifier
- `booking_id` — shared identifier for a group booking
- `pnr` — unique passenger ticket reference
- `passenger_name` and `passenger_age`
- `bus_number`
- `source` and `destination`
- `travel_date`
- `seat_number` and `berth_type`
- `ticket_fare`
- `user_email` — account associated with the booking

> ⚠️ **Database setup warning:** `database-setup.sql` contains `DROP TABLE IF EXISTS bus_bookings`. Running it deletes the existing booking records in that table before creating the current schema. Back up the table first if it contains data. Do not run the script against a database whose records you need to retain.

## ⚙️ Installation and Setup

### Prerequisites

Install the following before running the application:

- **Java Development Kit (JDK) 17**
- **Apache Maven**
- **MySQL Server 8.0+** or a compatible MySQL database
- **Git**
- An IDE such as Eclipse (optional)

Verify Java and Maven:

```bash
java -version
mvn -version
```

### 1. Clone the Repository

```bash
git clone https://github.com/ashithoshn06/bus-booking-management-system.git
cd bus-booking-management-system
```

### 2. Create the Database and Tables

Make sure your MySQL server is running.

From the project root, execute the setup script:

**Windows (Command Prompt):**
```bat
mysql -u root -p < database-setup.sql
```

**macOS / Linux:**
```bash
mysql -u root -p < database-setup.sql
```

Enter your MySQL password when prompted. The script creates `bus_booking_db`, selects it, and creates the application tables.

> Review the database warning above before running this script on a database that contains records you want to keep.

### 3. Configure the Database Connection

Open:

`src/main/resources/application.properties`

The project supports these environment variables:

| Variable | Purpose | Local example |
|---|---|---|
| `MYSQL_URL` | JDBC connection URL | `jdbc:mysql://localhost:3306/bus_booking_db?createDatabaseIfNotExist=true&useSSL=false&serverTimezone=Asia/Kolkata` |
| `MYSQL_USERNAME` | MySQL username | `root` |
| `MYSQL_PASSWORD` | MySQL password | Your local MySQL password |
| `ADMIN_USERNAME` | Administrator username | `admin` |
| `ADMIN_PASSWORD` | Administrator password | Set a strong private password |

For a local MySQL installation, the default JDBC URL and username are already defined in `application.properties`. Set `MYSQL_PASSWORD` to the password configured on your MySQL server.

**PowerShell example:**

```powershell
$env:MYSQL_URL = "jdbc:mysql://localhost:3306/bus_booking_db?createDatabaseIfNotExist=true&useSSL=false&serverTimezone=Asia/Kolkata"
$env:MYSQL_USERNAME = "root"
$env:MYSQL_PASSWORD = "your_mysql_password"
$env:ADMIN_USERNAME = "admin"
$env:ADMIN_PASSWORD = "replace_with_a_strong_password"
```

Replace the example password values with your own. Do not commit real passwords or production credentials to GitHub.

### 4. Download Dependencies

From the project root:

```bash
mvn clean install
```

Maven downloads the dependencies declared in `pom.xml` and builds the project.

## ▶️ Running the Application

### Option A — Run with Maven

```bash
mvn spring-boot:run
```

### Option B — Run from Eclipse IDE

1. Open Eclipse.
2. Select **File → Import → Maven → Existing Maven Projects**.
3. Browse to the cloned project folder.
4. Finish the import and allow Maven dependencies to resolve.
5. Make sure MySQL is running and the database configuration is correct.
6. Open `BusBookingApplication.java`.
7. Right-click the file and select **Run As → Java Application** or **Spring Boot App**.

### Option C — Build and Run the JAR

Build the executable JAR:

```bash
mvn clean package
```

Run it:

```bash
java -jar target/bus-booking-0.0.1-SNAPSHOT.jar
```

### Open the Website

Once Spring Boot starts successfully, visit:

```text
http://localhost:8080/
```

The same Spring Boot service serves the frontend and the backend API.

## 🔌 API Reference

Base URL:

```text
http://localhost:8080
```

### Authentication

| Method | Endpoint | Purpose |
|---|---|---|
| POST | `/api/auth/register` | Register a passenger |
| POST | `/api/auth/login` | Passenger login |
| POST | `/api/auth/logout` | Passenger logout |
| GET | `/api/auth/me` | Get the current passenger profile |
| POST | `/api/auth/admin/login` | Administrator login |
| POST | `/api/auth/admin/logout` | Administrator logout |
| GET | `/api/auth/admin/status` | Check administrator session status |

### Booking Operations

| Method | Endpoint | Access / Purpose |
|---|---|---|
| POST | `/api/v1/bus-bookings/group` | Passenger — create a group booking |
| POST | `/api/v1/bus-bookings` | Passenger — create a single-ticket booking |
| GET | `/api/v1/bus-bookings/availability?busNumber=...&travelDate=YYYY-MM-DD` | Check booked berths for a coach and date |
| GET | `/api/v1/bus-bookings/user` | Passenger — list own bookings |
| GET | `/api/v1/bus-bookings/pnr/{pnr}` | Look up a ticket by PNR |
| GET | `/api/v1/bus-bookings/group/{bookingId}` | Look up a booking group |
| GET | `/api/v1/bus-bookings/{recordId}` | Look up a ticket record |
| GET | `/api/v1/bus-bookings` | Admin — list all booking records |
| PUT | `/api/v1/bus-bookings/{recordId}` | Admin — edit a ticket |
| DELETE | `/api/v1/bus-bookings/pnr/{pnr}` | Passenger — cancel own ticket |
| DELETE | `/api/v1/bus-bookings/admin/pnr/{pnr}` | Admin — cancel a ticket |
| DELETE | `/api/v1/bus-bookings/group/{bookingId}` | Admin — cancel a booking group |
| DELETE | `/api/v1/bus-bookings/{recordId}` | Admin — delete a ticket record |

### Administrator Reports

| Method | Endpoint | Purpose |
|---|---|---|
| GET | `/api/v1/bus-bookings/reports/route?source=...&dest=...` | Filter bookings by route |
| GET | `/api/v1/bus-bookings/reports/date?travelDate=YYYY-MM-DD` | Filter bookings by journey date |
| GET | `/api/v1/bus-bookings/reports/passenger?passengerName=...` | Search by passenger name |

Protected endpoints require the corresponding passenger or administrator session.

## 🔐 Configuration and Security

- Passenger passwords are stored as BCrypt hashes, not plain text.
- Passenger and administrator login states are maintained using HTTP sessions.
- The administrator username and password can be configured with `ADMIN_USERNAME` and `ADMIN_PASSWORD`.
- Database credentials can be supplied through `MYSQL_URL`, `MYSQL_USERNAME`, and `MYSQL_PASSWORD`.
- Use private environment variables for deployed services. Never commit real database credentials or production administrator passwords.

## ⚠️ Important Notes

1. **Payment is not live.** The QR payment screen is a simulation. The UPI ID in `app.js` is a placeholder, and the confirmation button does not verify a bank or UPI transaction. A real payment gateway and server-side payment verification must be integrated before accepting payments.
2. **Coach options are application-generated.** The route and coach options are generated by the frontend code; they are not fetched from a live bus operator or transport inventory provider.
3. **Use a persistent database for deployment.** A local MySQL instance is accessible only from your own computer. A hosted deployment needs a separately provisioned cloud MySQL-compatible database and correctly configured environment variables.
4. **Free hosting has limitations.** Free web-service instances may sleep when inactive and can take time to wake up. This project should be treated as a learning or demonstration application, not as a production transport reservation platform.
5. **Review the schema script before use.** The database setup script drops the existing `bus_bookings` table.

## 🛣️ Future Improvements

- Integrate a real payment provider with server-side transaction verification.
- Connect to live bus operator schedules and inventory.
- Add email/SMS ticket notifications.
- Add password reset and account recovery.
- Add stronger production authentication controls, rate limiting, and audit logs.
- Add automated unit, integration, and end-to-end tests.
- Improve deployment monitoring and database backup automation.

---

<div align="center">

### Built as a full-stack Java and Spring Boot project

**Karnataka Sleeper — Intercity Sleeper Bus Booking & Management System**

</div>
