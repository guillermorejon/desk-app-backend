# Desk App – Backend

REST API for booking office desks (*hot desking*). It manages offices and desks, shows availability on a floor map, and lets users create, confirm and cancel bookings.

The frontend lives in the [desk-app-frontend](https://github.com/guillermorejon/desk-app-frontend) repository.

## Context

Project developed during my internship. This repository holds its final state and is kept closed as a sample of that work.

Only these changes were made to publish it, with no new functionality:

- Renamed the project and the Java package to "Desk App".
- Removed the configuration with credentials and the users' profile photos.
- Fixed the tests: moved the test configuration and aligned the booking-expiry tests with the 3-hour window the code applies.

## Features

- **Offices and desks**: create, edit and delete offices and desks (admin panel).
- **Availability**: free desks by office and date, plus a map view.
- **Bookings**: create, confirm (pending bookings expire) and cancel, with overlap validation.
- **Users**: sign-in with OAuth2/OIDC (Microsoft Entra ID), user and profile photo sync through Microsoft Graph, and user search.
- **Photo indexing** with Apache Lucene and auditing of indexing events.

## Stack

- Java 21 and Spring Boot 3.5 (Web, Data JPA, Security, OAuth2 Client/Resource Server, Validation, WebFlux `WebClient`)
- PostgreSQL (in-memory H2 for tests)
- Apache Lucene
- springdoc-openapi (Swagger UI)
- JUnit 5 and Mockito

## Architecture

Hexagonal architecture (ports and adapters), organised by domain modules (`desk`, `office`, `reservation`, `user`, `shared`):

```
<module>/
├── domain/          # Model and ports
├── application/     # Use cases
└── infrastructure/  # REST controllers, JPA persistence, external adapters
```

## Getting started

Requirements: JDK 21 and a PostgreSQL database.

1. Create `desk-app-backend/src/main/resources/application.properties` (not included in the repository) with:
   - the PostgreSQL connection (`spring.datasource.*`);
   - the OAuth2 registration for the `azure` client (`spring.security.oauth2.client.registration.azure.*` and `spring.security.oauth2.client.provider.azure.*`) with the details of your own app registered in Microsoft Entra ID.
2. Start the application:

```powershell
cd desk-app-backend
.\mvnw.cmd spring-boot:run
```

The API runs at `http://localhost:8080` and expects the frontend at `http://localhost:5173`.

## Tests

```powershell
cd desk-app-backend
.\mvnw.cmd test
```
