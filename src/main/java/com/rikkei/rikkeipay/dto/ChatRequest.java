package com.rikkei.rikkeipay.dto;

import jakarta.validation.constraints.NotBlank;

/**
 * Record DTO nhận prompt đầu vào từ người dùng cho REST API Banking Agent.
 *
 * @param prompt Câu lệnh ngôn ngữ tự nhiên từ người dùng
 */
public record ChatRequest(
    @NotBlank(message = "Prompt tin nhắn không được để trống")
    String prompt
) {}
