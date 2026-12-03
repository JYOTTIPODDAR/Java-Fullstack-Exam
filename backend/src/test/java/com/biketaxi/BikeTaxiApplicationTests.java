package com.biketaxi;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@TestPropertySource(properties = {
        "spring.datasource.url=jdbc:h2:mem:biketaxi-test;DB_CLOSE_DELAY=-1",
        "spring.datasource.driver-class-name=org.h2.Driver",
        "spring.jpa.hibernate.ddl-auto=create-drop"
})
class BikeTaxiApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void completesRideAndCreditsCaptain() throws Exception {
        JsonNode rider = postJson("/api/riders/register", """
                {"fullName":"Test Rider","email":"rider@example.com","phone":"9876543210"}
                """);
        long riderId = rider.get("id").asLong();

        JsonNode captain = postJson("/api/captains/register", """
                {"fullName":"Test Captain","email":"captain@example.com","phone":"9876543211",
                 "vehicleNumber":"UP85AB1234","licenseNumber":"DL123456"}
                """);
        long captainId = captain.get("id").asLong();
        mockMvc.perform(put("/api/admin/captains/{id}/approve", captainId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.approvalStatus").value("APPROVED"));
        mockMvc.perform(put("/api/captains/{id}/availability", captainId)
                        .param("available", "true"))
                .andExpect(status().isOk());

        JsonNode ride = postJson("/api/rides", """
                {"riderId":%d,"pickup":"GLA University","destination":"Mathura Station","distanceKm":5.2}
                """.formatted(riderId));
        long rideId = ride.get("id").asLong();
        String otp = ride.get("otp").asText();
        assertThat(ride.get("estimatedFare").asDouble()).isEqualTo(77.0);

        mockMvc.perform(post("/api/rides/{id}/accept", rideId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"captainId\":" + captainId + "}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("ACCEPTED"));
        mockMvc.perform(post("/api/rides/{id}/start", rideId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"otp\":\"" + otp + "\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("ONGOING"));
        mockMvc.perform(post("/api/rides/{id}/complete", rideId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("COMPLETED"));

        mockMvc.perform(get("/api/captains/{id}/earnings", captainId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.total").value(77.0))
                .andExpect(jsonPath("$.entries.length()").value(1));
    }

    @Test
    void reportsValidationErrorsAsStructuredApiErrors() throws Exception {
        mockMvc.perform(post("/api/fares/estimate")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"pickup":"","destination":"Station","distanceKm":-2}
                                """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.path").value("/api/fares/estimate"));
    }

    private JsonNode postJson(String path, String body) throws Exception {
        MvcResult result = mockMvc.perform(post(path)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isOk())
                .andReturn();
        return objectMapper.readTree(result.getResponse().getContentAsString());
    }
}
