# BookMyShow – Online Movie Ticket Booking System

## Project Overview
A movie ticket booking application developed using Spring Boot. Customers can browse movies, select shows, reserve seats, book tickets, and cancel bookings.

## Architecture
The project consists of two independent Spring Boot applications:

- **Customer Service:** Manages customer accounts, ticket bookings, booking history, and cancellations.
- **Theater Service:** Manages theaters, movies, shows, seats, and seat availability.

Customer Service communicates with Theater Service using RestTemplate.

## Technologies Used
- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- PostgreSQL
- Redis
- REST APIs
- Maven
- Git and GitHub

## Key Features
- Customer account management
- Movie and show management
- Seat selection and booking
- Temporary seat locking using Redis (2-minute expiry)
- Booking confirmation
- Ticket purchase history
- Ticket status tracking
- Ticket cancellation and seat release
- Show occupancy and seat layout

## Project Structure
```text
BookMyShow/
├── customerservice/
└── theaterservice/
```

## How to Run
1. Configure PostgreSQL credentials using environment variables.
2. Start the Redis server.
3. Run Theater Service on port 8081.
4. Run Customer Service on port 8080.
5. Test APIs using Postman.
