# Campus Workshop Booking System

CPRO 2221 Final Capstone Project, Phase 2.

A Spring Boot web app where students browse and book campus workshops, and administrators manage workshops and view registrations.

## Requirements

- Java 27
- MySQL 9
- Maven (the included `mvnw` wrapper works)

## Setup

1. Create the database and user in MySQL:

   ```sql
   CREATE DATABASE workshop_booking;
   CREATE USER 'workshop-user'@'localhost' IDENTIFIED BY 'choose-a-password';
   GRANT ALL PRIVILEGES ON workshop_booking.* TO 'workshop-user'@'localhost';
   ```

2. Copy `application-local.properties.example` to `application-local.properties` in the project root and fill in your MySQL username and password. This file is ignored by Git.

3. Start the app:

   ```
   ./mvnw spring-boot:run
   ```

   Or run `WorkshopBookingApplication` from IntelliJ (working directory: project root).

4. Open http://localhost:8080

Flyway creates the tables and seed data (migrations V1 to V6) on first start.

## Demo logins

All demo accounts use the password `Password123`.

| Role | Email |
|---|---|
| Student | jane.student@rdpolytech.ca |
| Student | john.student@rdpolytech.ca |
| Admin | monkey.me@rdpolytech.ca |
| Admin | faulty.wizard@rdpolytech.ca |

## Seed data

| Workshop | Start | Capacity | Bookings | Used for |
|---|---|---|---|---|
| Introduction to Web Development | Mar 10, 2027 | 20 | 0 | Upcoming, free seats, deletable |
| Python for Beginners | Mar 24, 2027 | 15 | 0 | Upcoming, free seats, deletable |
| Digital Photography Basics | Apr 7, 2027 | 12 | 1 (John) | Upcoming booking to cancel |
| Creative Writing Workshop | Apr 21, 2027 | 18 | 1 (John) | Upcoming booking to cancel |
| Time Management Skills | Nov 25, 2026 | 25 | 2 | Past, booking cannot be cancelled |
| Public Speaking Fundamentals | Dec 2, 2026 | 20 | 1 (Jane) | Past with a free seat, booking refused |
| Study Skills Seminar | May 19, 2027 | 2 | 2 | Full, capacity cannot drop to 1 |

## Project structure

```
src/main/java/org/workshop_booking/
  api/workshops/   REST API from Phase 1 (/api/workshops)
  app_user/        Accounts, sign-up
  booking/         Bookings, cancellation, my bookings
  workshop/        Workshops, student pages, admin pages
  error/           Exceptions and error handling
src/main/resources/
  db/migration/    Flyway migrations V1 to V6
  templates/       Thymeleaf pages
  static/css/      Stylesheet
```

## Contributions

### Austin Dion

- Added Thymeleaf and moved the Phase 1 REST controller to `/api/workshops`
- Set up the template folder structure
- Shared layout fragment: header, navigation, flash messages, footer
- Home page
- Sign-up page with field errors and retained values
- Workshop list page (seats left, Full label)
- Workshop details page (Book a seat, Already booked, Full, Registration closed)
- My bookings page with Cancel
- Admin workshop list with Edit, Registrations and Delete
- Shared create/edit workshop form
- Registrations page
- Custom 403 and 404 pages
- Stylesheet
- `HomeController`, `SignupController`, `WorkshopPageController`, `BookingController`, `AdminWorkshopController`
- `SignupForm` and `WorkshopForm` with validation
- View models: `WorkshopView`, `BookingView`, `RegistrationView`
- Changed placeholder seed data in V6 to meet requirements (fictional accounts, working demo password, full workshop, test bookings)
- Changed V3 start times and the V5 booking table (`student_id`, unique student/workshop pair) to meet requirements
- Changed `startTime` and `bookedAt` to `LocalDateTime` and renamed `Booking.appUser` to `student` to meet requirements
- Moved database credentials out of Git into `application-local.properties`

### Wyatt Stackhouse

- Phase 1 REST API: `Workshop` entity, repository, service and controller
- Flyway migrations V1 to V6
- `AppUser` entity, `Role` enum, `AppUserRepository`, `AppUserService`
- `Booking` entity and `BookingRepository`
- Booking rules: started, duplicate and full checks
- Cancellation rules: ownership and start-time checks
- Workshop admin rules: future start time, capacity vs. bookings, delete protection
- Exception classes and `GlobalExceptionHandler`
- Service tests for the booking and admin rules
