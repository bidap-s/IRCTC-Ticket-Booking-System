# IRCTC-Style Train Ticket Booking System

A console-based train ticket reservation system built in core Java, modeled loosely on IRCTC. Users can sign up, log in, search trains between stations, view live seat availability, book a seat, and cancel a booking — all backed by JSON-file persistence instead of a database.

## Features

- **User Signup & Login** — secure password storage using BCrypt hashing (no plain-text passwords stored)
- **Train Search** — find trains running between a given source and destination, respecting station order
- **Seat Availability** — view a live seat map before booking
- **Seat Booking** — reserve a specific seat by row and column; generates a ticket tied to your account
- **Fetch Bookings** — view all tickets booked under your account
- **Cancel Booking** — cancel a ticket using its ticket ID

## Tech Stack

- **Java 17**
- **Jackson (`jackson-databind`)** — JSON serialization/deserialization for data persistence
- **jBCrypt** — password hashing
- **Maven** — build and dependency management
- **JUnit 5** — unit testing

## Project Structure

```
src/main/java/com/example/ticketbooking/
├── entities/     # Data models: User, Train, Ticket
├── services/     # Business logic: UserBookingService, TrainService
├── util/         # Helpers: UserServiceUtil (password hashing)
├── localDB/      # JSON "database" files: user.json, trains.json
└── IrctcTicketBookingApplication.java   # Console entry point
```

The project follows a simple layered architecture — **entities** hold data, **services** contain business logic, and the JSON files act as a lightweight persistence layer in place of a real database.

## Getting Started

### Prerequisites
- JDK 17+
- Maven (or use the included `mvnw` wrapper)

### Running the project

1. Clone or download this repository
2. Open the folder in IntelliJ IDEA (or your IDE of choice) as a Maven project
3. Let Maven download the dependencies
4. Run `IrctcTicketBookingApplication.java`

### Usage

On launch, you'll see a menu:

```
Choose option
1. Sign up
2. Login
3. Fetch Bookings
4. Search Trains
5. Book a Seat
6. Cancel my Booking
7. Exit the App
```

Typical flow: **Sign up → Login → Search Trains → Book a Seat → Fetch Bookings**

## Known Limitations & Possible Improvements

- Data is stored in local JSON files rather than a relational database (a natural next step: migrate to Spring Boot + Spring Data JPA + MySQL/PostgreSQL)
- No REST API layer — this is a console application
- No concurrency handling for simultaneous seat bookings
- Seats are modeled as a simple `0`/`1` grid rather than a dedicated `Seat` entity

## Author

Built as a personal Java learning project to practice OOP, Collections, Streams, file I/O, and JSON serialization.
