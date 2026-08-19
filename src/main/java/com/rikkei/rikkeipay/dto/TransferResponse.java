package com.rikkei.rikkeipay.dto;

/**
 * Record DTO đại diện cho kết quả giao dịch từ Core Banking.
 */
public record TransferResponse(
    String transactionId,
    String status,
    String message
) {
    public static TransferResponse success(String transactionId, String message) {
        return new TransferResponse(transactionId, "SUCCESS", message);
    }

    public static TransferResponse failed(String transactionId, String message) {
        return new TransferResponse(transactionId, "FAILED", message);
    }
}
