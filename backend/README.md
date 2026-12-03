# Bike Taxi Dispatch Platform — Backend Structure

This ZIP contains the initial Maven/Spring Boot backend package structure only.
It is a scaffold, not a runnable Spring Boot application yet.

## Suggested package ownership
- Member 1: `ride/`, `dispatch/`, `ledger/`
- Member 2: `rider/`, `fare/`
- Member 3: `captain/`, `location/`, `admin/`, `simulator/`
- Team lead: shared `config/`, `common/`, application entry point, `pom.xml`, and `application.properties`
- Member 4: `frontend/` (separate React project)

## Important
1. Create the Spring Boot project using Spring Initializr (Maven, Java, Spring Web, Spring Data JPA, PostgreSQL Driver, Validation).
2. Put this structure under `backend/src/main/java/com/biketaxi/` and `backend/src/main/resources/`.
3. Add `BikeTaxiApplication.java` directly inside `com/biketaxi/`.
4. Keep one person responsible for shared configuration files to avoid merge conflicts.
5. Agree on entity fields, ID types, API paths, and DTO formats before parallel coding.
6. Do not create separate `pom.xml` files for each member's module.

## Expected final layout
`backend/src/main/java/com/biketaxi/` should contain the package folders shown in this ZIP.
