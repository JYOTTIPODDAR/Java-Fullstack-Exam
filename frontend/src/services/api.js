import axios from "axios";

// Replace the base URL using .env when the Spring Boot backend is ready.
const api = axios.create({
  baseURL: import.meta.env.VITE_API_BASE_URL || "http://localhost:8080/api",
  headers: { "Content-Type": "application/json" }
});
export default api;