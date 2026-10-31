package com.klef.ms.sdp;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

@SpringBootTest
@AutoConfigureMockMvc
public class ProfileServiceIntegrationTest {

@Autowired
private MockMvc mockMvc;
@Autowired
private ObjectMapper objectMapper;
@Autowired
private DiscoveryClient discoveryClient;
// =========================================================
// COMMON METHOD: LOGIN AND GET JWT TOKEN
// =========================================================
private String getJWTToken() throws Exception {
    String email = "hema@gmail.com";
    String password = "YOUR_PROFILE_PASSWORD";
    String loginRequest =
            "{"
            + "\"email\":\"" + email + "\","
            + "\"password\":\"" + password + "\""
            + "}";
    MvcResult result = mockMvc.perform(
                post("/profile/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content(loginRequest)
            )
            .andExpect(status().isOk())
            .andReturn();
    String response = result.getResponse().getContentAsString();
    JsonNode jsonNode = objectMapper.readTree(response);
    JsonNode tokenNode = jsonNode.get("token");
    assertNotNull(tokenNode, "JWT token was not generated");
    String token = tokenNode.asText();
    assertFalse(token.isBlank(), "JWT token is empty");
    return token;
}
// =========================================================
// TEST CASE 1: VALID PROFILE WORKFLOW
// =========================================================
@Test
void testValidProfileWorkflow() throws Exception {
    System.out.println("\n==========================================");
    System.out.println("TEST CASE 1: VALID PROFILE WORKFLOW");
    System.out.println("==========================================");
    String token = getJWTToken();
    MvcResult result = mockMvc.perform(
                get("/profile/display")
                .param("id", "1")
                .header("Authorization", "Bearer " + token)
            )
            .andExpect(status().isOk())
            .andReturn();
    String response = result.getResponse().getContentAsString();
    System.out.println("Endpoint: /profile/display?id=1");
    System.out.println("Status: " + result.getResponse().getStatus());
    System.out.println("Response: " + response);
    assertNotNull(response);
    assertFalse(response.isBlank());
    JsonNode profile = objectMapper.readTree(response);
    assertEquals(1L, profile.get("id").asLong());
    assertEquals("hema", profile.get("fullName").asText());
    assertEquals("hema@gmail.com", profile.get("email").asText());
    System.out.println("TC-1 PASSED: Profile retrieved successfully");
}
// =========================================================
// TEST CASE 2: INVALID JWT
// =========================================================
@Test
void testInvalidJWT() throws Exception {
    System.out.println("\n==========================================");
    System.out.println("TEST CASE 2: INVALID JWT");
    System.out.println("==========================================");
    MvcResult result = mockMvc.perform(
                get("/profile/display")
                .param("id", "1")
                .header("Authorization", "Bearer invalid-jwt-token")
            )
            .andReturn();
    int statusCode = result.getResponse().getStatus();
    System.out.println("Status: " + statusCode);
    System.out.println("Response: " + result.getResponse().getContentAsString());
    assertEquals(401, statusCode);
    System.out.println("TC-2 PASSED: Invalid JWT rejected");
}
// =========================================================
// TEST CASE 3: NO JWT TOKEN
// =========================================================
@Test
void testNoJWTToken() throws Exception {
    System.out.println("\n==========================================");
    System.out.println("TEST CASE 3: NO JWT TOKEN");
    System.out.println("==========================================");
    MvcResult result = mockMvc.perform(
                get("/profile/display")
                .param("id", "1")
            )
            .andReturn();
    int statusCode = result.getResponse().getStatus();
    System.out.println("Status: " + statusCode);
    System.out.println("Response: " + result.getResponse().getContentAsString());
    assertEquals(401, statusCode);
    System.out.println("TC-3 PASSED: Request without JWT rejected");
}
// =========================================================
// TEST CASE 4: EUREKA SERVICE DISCOVERY
// =========================================================
@Test
void testProfileServiceDiscovery() {
    System.out.println("\n==========================================");
    System.out.println("TEST CASE 4: PROFILE SERVICE DISCOVERY");
    System.out.println("==========================================");
    List<ServiceInstance> instances =
            discoveryClient.getInstances("ProfileService");
    System.out.println("Registered ProfileService instances:");
    for (ServiceInstance instance : instances) {
        System.out.println("Instance: " + instance.getInstanceId());
        System.out.println("Host: " + instance.getHost());
        System.out.println("Port: " + instance.getPort());
        System.out.println("URI: " + instance.getUri());
    }
    assertTrue(
            instances.size() >= 1,
            "At least one ProfileService instance must be registered in Eureka"
    );
    System.out.println("TC-4 PASSED: Profile Service discovered");
}
// =========================================================
// TEST CASE 5: PROFILE API RESPONSE VALIDATION
// =========================================================
@Test
void testProfileResponseFields() throws Exception {
    System.out.println("\n==========================================");
    System.out.println("TEST CASE 5: PROFILE RESPONSE VALIDATION");
    System.out.println("==========================================");
    String token = getJWTToken();
    MvcResult result = mockMvc.perform(
                get("/profile/display")
                .param("id", "1")
                .header("Authorization", "Bearer " + token)
            )
            .andExpect(status().isOk())
            .andReturn();
    JsonNode profile = objectMapper.readTree(
            result.getResponse().getContentAsString()
    );
    assertTrue(profile.hasNonNull("id"));
    assertTrue(profile.hasNonNull("fullName"));
    assertTrue(profile.hasNonNull("email"));
    assertTrue(profile.hasNonNull("skills"));
    assertTrue(profile.hasNonNull("experience"));
    assertTrue(profile.hasNonNull("role"));
    System.out.println("Profile ID: " + profile.get("id").asLong());
    System.out.println("Name: " + profile.get("fullName").asText());
    System.out.println("Email: " + profile.get("email").asText());
    System.out.println("Skills: " + profile.get("skills").asText());
    System.out.println("Experience: " + profile.get("experience").asText());
    System.out.println("Role: " + profile.get("role").asText());
    System.out.println("TC-5 PASSED: Profile response fields validated");
}
// =========================================================
// TEST CASE 6: PUBLIC TEST API
//
// Change /profile/test if your controller uses another path.
// =========================================================
@Test
void testPublicTestAPI() throws Exception {
    System.out.println("\n==========================================");
    System.out.println("TEST CASE 6: PUBLIC TEST API");
    System.out.println("==========================================");
    mockMvc.perform(get("/profile/test"))
            .andExpect(status().isOk());
    System.out.println("TC-6 PASSED: Public test API returned HTTP 200");
}

}