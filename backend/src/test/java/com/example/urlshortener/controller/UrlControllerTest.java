package com.example.urlshortener.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;

@SpringBootTest
@AutoConfigureMockMvc
public class UrlControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void createUrl_shouldReturnShortCode() throws Exception {
        mockMvc.perform(post("/api/urls")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"url\":\"https://open.gov.sg\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.shortCode").exists())
                .andExpect(jsonPath("$.shortUrl").exists());
    }

    @Test
    void createUrl_invalidUrl_shouldReturnBadRequest() throws Exception {
        mockMvc.perform(post("/api/urls")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"url\":\"invalid-url\"}"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void redirect_shouldRedirectToOriginalUrl() throws Exception {

        // 1. Create URL
        String response = mockMvc.perform(post("/api/urls")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"url\":\"https://open.gov.sg\"}"))
                .andReturn()
                .getResponse()
                .getContentAsString();

        // 2. Extract shortCode (simple parsing)
        String shortCode = response.split("\"shortCode\":\"")[1].split("\"")[0];

        // 3. Test redirect
        mockMvc.perform(get("/" + shortCode))
                .andExpect(status().is3xxRedirection())
                .andExpect(header().exists("Location"));
    }

    @Test
    void redirect_unknownShortCode_shouldReturn404() throws Exception {
        mockMvc.perform(get("/doesNotExist"))
                .andExpect(status().isNotFound());
    }
}