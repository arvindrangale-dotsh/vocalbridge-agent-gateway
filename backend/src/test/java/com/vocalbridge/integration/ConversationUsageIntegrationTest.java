package com.vocalbridge.integration;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;

import com.vocalbridge.repo.UsageEventRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class ConversationUsageIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private UsageEventRepository usageEventRepository;

    @Test
    void messageCreatesUsageEvent() throws Exception {

        // 1️⃣ Start conversation
        String sessionId =
                mockMvc.perform(
                                post("/api/conversations/start")
                                        .header("X-API-Key", "6bb4b775-8fbb-4f07-99a2-ae1ce00247df")
                                        .contentType(MediaType.APPLICATION_JSON)
                                        .content("""
                                        {
                                          "agentId": 1,
                                          "customerId": "cust-1"
                                        }
                                        """)
                        )
                        .andReturn()
                        .getResponse()
                        .getContentAsString();

        // 2️⃣ Send message
        mockMvc.perform(
                post("/api/conversations/" + sessionId + "/message")
                        .header("X-API-Key", "6bb4b775-8fbb-4f07-99a2-ae1ce00247df")
                        .header("Idempotency-Key", "msg-1")
                        .contentType(MediaType.TEXT_PLAIN)
                        .content("Check invoice")
        );

        // 3️⃣ Assert usage billed
        assertTrue(usageEventRepository.count() > 0);
    }
}

