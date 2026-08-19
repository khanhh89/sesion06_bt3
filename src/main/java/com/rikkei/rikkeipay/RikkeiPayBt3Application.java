package com.rikkei.rikkeipay;

import com.rikkei.rikkeipay.dto.AgentChatResponse;
import com.rikkei.rikkeipay.dto.ChatRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestTemplate;

@SpringBootApplication
public class RikkeiPayBt3Application {

    private static final Logger log = LoggerFactory.getLogger(RikkeiPayBt3Application.class);

    public static void main(String[] args) {
        SpringApplication.run(RikkeiPayBt3Application.class, args);
    }

    @Bean
    public RestTemplate restTemplate(RestTemplateBuilder builder) {
        return builder.build();
    }

    @Bean
    public CommandLineRunner runApiDemo(RestTemplate restTemplate) {
        return args -> {
            log.info("==========================================================================");
            log.info("   RIKKEIPAY ASSISTANT - BÀI 3: DEMO REST API INTEGRATION & TOOL CALLING  ");
            log.info("==========================================================================");

            String apiUrl = "http://localhost:8080/api/v1/agent/chat";

            // PROMPT THEO YÊU CẦU ĐỀ BÀI
            String userPrompt = "Chuyển 500000 VND từ tài khoản ACC-123 đến tài khoản 98765432109 tại Vietcombank với nội dung trả tiền ăn";

            log.info("\n▶ [GỬI REQUEST ĐẾN REST API] POST {}", apiUrl);
            log.info("📩 Prompt câu lệnh: \"{}\"\n", userPrompt);

            try {
                ChatRequest chatRequest = new ChatRequest(userPrompt);
                AgentChatResponse response = restTemplate.postForObject(apiUrl, chatRequest, AgentChatResponse.class);

                if (response != null) {
                    log.info("==========================================================================");
                    log.info("               MINH CHỨNG PHẢN HỒI THỰC TẾ TỪ REST API JSON              ");
                    log.info("==========================================================================");
                    log.info("STATUS    : {}", response.status());
                    log.info("TIMESTAMP : {}", response.timestamp());
                    log.info("PROMPT    : {}", response.prompt());
                    log.info("RESPONSE  :\n{}", response.response());
                    log.info("==========================================================================");
                }
            } catch (Exception e) {
                log.error("Lỗi khi thực hiện call API demo: {}", e.getMessage());
            }
        };
    }
}
