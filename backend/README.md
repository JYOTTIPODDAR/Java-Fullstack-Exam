# BikeTaxi Spring Boot Backend

REST API for the BikeTaxi ride-booking and dispatch demo. Requires Java 17 or newer and Maven 3.9+.

## Run locally

```bash
cd backend
mvn spring-boot:run
```

By default the app runs at `http://localhost:8080`, uses a persistent H2 database at `backend/data/biketaxi`, and creates/updates tables automatically. The H2 console is available at `http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:file:./data/biketaxi`, user `sa`, blank password).

Run the integration tests with:

```bash
mvn test
```

## PostgreSQL

Create a database named `biketaxi`, then run:

```bash
SPRING_PROFILES_ACTIVE=postgres \
DB_USERNAME=biketaxi \
DB_PASSWORD=your-local-password \
mvn spring-boot:run
```

The PostgreSQL URL can be overridden with `DB_URL`. Database credentials should be supplied through environment variables, not committed to source control.

## Configuration

| Environment variable | Default | Purpose |
| --- | --- | --- |
| `PORT` | `8080` | HTTP port |
| `DB_URL` | Local H2 file | JDBC URL |
| `DB_USERNAME` | `sa` | Database user |
| `DB_PASSWORD` | empty | Database password |
| `FRONTEND_ORIGIN` | `http://localhost:5173` | Allowed browser origin |
| `FARE_BASE` | `25` | Base fare |
| `FARE_PER_KM` | `10` | Fare per kilometre |
| `FARE_SURGE` | `1.0` | Fare multiplier |

## API overview

All endpoints are prefixed with `/api`.

| Area | Routes |
| --- | --- |
| Riders | `POST /riders/register`, `GET /riders/{id}`, `GET /riders/{id}/rides` |
| Captains | `POST /captains/register`, `GET /captains/{id}`, `GET /captains/available`, `PUT /captains/{id}/availability?available=true`, `PUT /captains/{id}/location`, `GET /captains/{id}/location`, `GET /captains/{id}/offers`, `GET /captains/{id}/rides`, `GET /captains/{id}/earnings` |
| Admin | `GET /admin/captains`, `GET /admin/captains/pending`, `PUT /admin/captains/{id}/approve`, `PUT /admin/captains/{id}/reject`, `GET /admin/summary`, `GET /admin/rides` |
| Fares | `POST /fares/estimate` |
| Rides | `POST /rides`, `GET /rides`, `GET /rides/{id}`, `POST /rides/{id}/accept`, `POST /rides/{id}/start`, `POST /rides/{id}/complete` |

Create rides with `riderId`, `pickup`, `destination`, and `distanceKm`. The backend calculates the estimate, creates a one-time start code, and sends dispatch offers to approved captains who are online. A ride progresses through `REQUESTED` → `ACCEPTED` → `ONGOING` → `COMPLETED`. Completing a ride creates one captain ledger credit.

Validation and business-rule failures return a JSON body containing `timestamp`, `status`, `error`, `message`, and `path`.

## Demo security note

This scaffold intentionally has no user authentication or authorization; admin and ride APIs are for local coursework/demo use only. Do not expose it to the public internet or use real personal/payment data until authentication, authorization, and production database migrations have been added. The existing React screens still contain mock authentication and presentation data.
