package com.example.hms.integration;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest(properties = {
        "spring.datasource.url=jdbc:h2:mem:uc6-integration-tests;DB_CLOSE_DELAY=-1",
        "spring.datasource.username=sa",
        "spring.datasource.password=",
        "spring.datasource.driver-class-name=org.h2.Driver",
        "spring.jpa.hibernate.ddl-auto=create-drop",
        "jwt.secret=MDEyMzQ1Njc4OWFiY2RlZjAxMjM0NTY3ODlhYmNkZWY=",
        "jwt.expiration=3600000"
})
@AutoConfigureMockMvc
class HospitalManagementIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void registrationJwtProtectedCrudValidationAndNotFoundWorkTogether() throws Exception {
        mockMvc.perform(post("/api/auth/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"name":"Integration Patient","email":"integration@example.com","password":"Password123"}
                                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.role").value("PATIENT"));

        MvcResult login = mockMvc.perform(post("/api/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"email":"integration@example.com","password":"Password123"}
                                """))
                .andExpect(status().isOk())
                .andReturn();
        String token = objectMapper.readTree(login.getResponse().getContentAsString())
                .get("token").asText();

        mockMvc.perform(get("/api/patients"))
                .andExpect(status().isUnauthorized());
        mockMvc.perform(get("/api/patients").header("Authorization", "Bearer invalid-token"))
                .andExpect(status().isUnauthorized());

        MvcResult created = mockMvc.perform(post("/api/patients")
                        .header("Authorization", "Bearer " + token)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(patientJson("Integration Patient", "record@example.com")))
                .andExpect(status().isCreated())
                .andReturn();
        JsonNode patient = objectMapper.readTree(created.getResponse().getContentAsString());
        long patientId = patient.get("id").asLong();

        mockMvc.perform(get("/api/patients")
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].email").value("record@example.com"));
        mockMvc.perform(get("/api/patients/{id}", patientId)
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(patientId));
        mockMvc.perform(put("/api/patients/{id}", patientId)
                        .header("Authorization", "Bearer " + token)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(patientJson("Updated Patient", "updated@example.com")))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Updated Patient"));

        mockMvc.perform(post("/api/patients")
                        .header("Authorization", "Bearer " + token)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"name":"Valid Name","email":"invalid","phone":"123","dateOfBirth":"2999-01-01","gender":"Other","address":"Address"}
                                """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.email").exists())
                .andExpect(jsonPath("$.phone").exists());
        mockMvc.perform(get("/api/patients/999999")
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isNotFound());

        mockMvc.perform(delete("/api/patients/{id}", patientId)
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isOk());
    }

    private String patientJson(String name, String email) {
        return """
                {"name":"%s","email":"%s","phone":"1234567890","dateOfBirth":"1990-05-20","gender":"Other","address":"15 Oak Street"}
                """.formatted(name, email);
    }
}
