package com.rikkei.rikkeipay.dto;

import java.time.LocalDateTime;

/**
 * Record DTO đại diện cho API Response JSON chuẩn trả về từ Banking Agent.
 *
 * @param prompt Câu lệnh ban đầu của người dùng
 * @param response Câu trả lời tự nhiên từ AI Agent sau khi xử lý/gọi Tool
 * @param status Trạng thái xử lý (SUCCESS / ERROR)
 * @param timestamp Thời gian xử lý request
 */
public record AgentChatResponse(
    String prompt,
    String response,
    String status,
    String timestamp
) {
    public static AgentChatResponse success(String prompt, String response) {
        return new AgentChatResponse(prompt, response, "SUCCESS", LocalDateTime.now().toString());
    }

    public static AgentChatResponse error(String prompt, String errorMessage) {
        return new AgentChatResponse(prompt, errorMessage, "ERROR", LocalDateTime.now().toString());
    }
}
