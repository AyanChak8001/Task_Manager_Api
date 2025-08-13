package com.example.TaskManagerAPI.TaskManagerApi.Controller;

import com.example.TaskManagerAPI.TaskManagerApi.TaskManagerApiApplicationTests;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Map;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

// Full-stack integration-style tests to hit validation, JSON, DB, and exception advice.
@SpringBootTest(classes = TaskManagerApiApplicationTests.class)
@AutoConfigureMockMvc
public class TaskControllerTest {

    @Autowired
    private MockMvc mvc;

    @Autowired
    private ObjectMapper objectMapper;

    // Test Case 1: Create Task -> 201 Created
    @Test
    void createTask_Returns201() throws Exception {
        Map<String, Object> payload = Map.of(
                "title", "Complete Spring Boot Assignment",
                "description", "Build a task management API",
                "status", "PENDING",
                "priority", "HIGH",
                "dueDate", "2024-02-15"
        );
        mvc.perform(post("/api/tasks")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(payload)))
                .andExpect(status().isCreated())
                .andExpect(header().exists("Location"))
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.title").value("Complete Spring Boot Assignment"))
                .andExpect(jsonPath("$.priority").value("HIGH"));
    }

    // Test Case 2: Validation Error -> 400 Bad Request
    @Test
    void createTask_InvalidData_Returns400() throws Exception {
        // invalid enum for status + too-short title + blank description
        String badJson = """
            {
              "title": "Hi",
              "description": "",
              "status": "INVALID_STATUS",
              "priority": "HIGH"
            }
            """;
        mvc.perform(post("/api/tasks")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(badJson))
                .andExpect(status().isBadRequest());
    }

    // Test Case 3: Get Non-existent Task -> 404 Not Found
    @Test
    void getTask_NotFound_Returns404() throws Exception {
        mvc.perform(get("/api/tasks/123"))
                .andExpect(status().isNotFound());
    }
}
