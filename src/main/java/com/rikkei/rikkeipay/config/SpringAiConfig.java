package com.rikkei.rikkeipay.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SpringAiConfig {

    private static final Logger log = LoggerFactory.getLogger(SpringAiConfig.class);

    /**
     * Cấu hình và tạo ChatClient Bean tích hợp Function Tool 'bankTransferTool'.
     *
     * @param builder ChatClient.Builder do Spring AI tự động khởi tạo
     * @return ChatClient đã tích hợp AI Tool
     */
    @Bean
    public ChatClient chatClient(ChatClient.Builder builder) {
        log.info("🤖 [Spring AI Config] Khởi tạo ChatClient với defaultFunctions('bankTransferTool')...");
        return builder
                .defaultFunctions("bankTransferTool")
                .build();
    }
}
