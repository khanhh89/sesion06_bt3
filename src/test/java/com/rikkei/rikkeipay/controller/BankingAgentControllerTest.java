package com.rikkei.rikkeipay.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.rikkei.rikkeipay.dto.ChatRequest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@DisplayName("Kiểm thử BankingAgentController REST API Endpoint")
class BankingAgentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    @DisplayName("Should return 200 OK and valid AgentChatResponse for POST /api/v1/agent/chat")
    void testPostChatEndpoint() throws Exception {
        ChatRequest request = new ChatRequest("Chuyển 500000 VND từ tài khoản ACC-123 đến tài khoản 98765432109 tại Vietcombank với nội dung trả tiền ăn");

        mockMvc.perform(post("/api/v1/agent/chat")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("SUCCESS"))
                .andExpect(jsonPath("$.prompt").value(request.prompt()))
                .andExpect(jsonPath("$.response").exists());
    }

    @Test
    @DisplayName("Should return 200 OK and valid AgentChatResponse for GET /api/v1/agent/chat")
    void testGetChatEndpoint() throws Exception {
        String prompt = "Chuyển 1000000 VND tới tài khoản 0123456789 tại TCB";

        mockMvc.perform(get("/api/v1/agent/chat")
                        .param("prompt", prompt))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("SUCCESS"))
                .andExpect(jsonPath("$.prompt").value(prompt))
                .andExpect(jsonPath("$.response").exists());
    }
}
