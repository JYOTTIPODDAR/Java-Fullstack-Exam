# RideOn — Bike Taxi Dispatch Platform (Frontend)

React + Vite frontend starter matching the supplied BikeTaxi UI concept.

## Run
```bash
cd frontend
npm install
npm run dev
```
Open the local URL shown by Vite (normally http://localhost:5173).

## Included screens
- Landing page
- Rider / Captain login and signup UI
- Rider booking dashboard with demo fare estimate
- Live ride tracking preview
- Captain dashboard with demo ride requests and online toggle
- OTP start-ride screen
- Admin dashboard with captain approvals and platform metrics
- Ride history and captain earnings

## Important
This is a frontend-only demo. Authentication, fare calculation, captain locations,
ride acceptance, OTP verification, and all records currently use mock UI data.
Connect the APIs in `src/services/api.js` when the Spring Boot backend is ready.
