package com.rikkei.rikkeipay.service;

import com.rikkei.rikkeipay.dto.TransferRequest;
import com.rikkei.rikkeipay.dto.TransferResponse;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Service xử lý giao dịch ngân hàng Core Banking giả lập.
 */
@Service
public class CoreBankingService {

    private static final Logger log = LoggerFactory.getLogger(CoreBankingService.class);

    private final Map<String, BigDecimal> accountBalances = new ConcurrentHashMap<>();
    private final Validator validator;

    public CoreBankingService(Validator validator) {
        this.validator = validator;
        accountBalances.put("ACC-123", new BigDecimal("10000000.00")); // 10 Triệu VND
        accountBalances.put("ACC-1001", new BigDecimal("10000000.00"));
        accountBalances.put("DEFAULT",  new BigDecimal("5000000.00"));
    }

    public BigDecimal getBalance(String accountId) {
        return accountBalances.getOrDefault(accountId, accountBalances.get("DEFAULT"));
    }

    public TransferResponse processTransfer(TransferRequest request) {
        log.info("🏦 [CoreBankingService] Nhận yêu cầu giao dịch chuyển khoản cho senderAccountId='{}'",
                request != null ? request.senderAccountId() : "NULL");

        if (request == null) {
            return TransferResponse.failed(UUID.randomUUID().toString(), "Yêu cầu chuyển khoản null");
        }

        // 1. Validation check
        Set<ConstraintViolation<TransferRequest>> violations = validator.validate(request);
        if (!violations.isEmpty()) {
            StringBuilder sb = new StringBuilder("Lỗi ràng buộc dữ liệu: ");
            for (ConstraintViolation<TransferRequest> v : violations) {
                sb.append("[").append(v.getPropertyPath()).append(": ").append(v.getMessage()).append("]; ");
            }
            log.warn("⚠️ [CoreBankingService] Vi phạm validation: {}", sb);
            return TransferResponse.failed(UUID.randomUUID().toString(), sb.toString());
        }

        // 2. Check balance
        String senderId = request.senderAccountId();
        BigDecimal currentBalance = getBalance(senderId);
        BigDecimal transferAmount = request.amount();

        log.info("💰 Số dư hiện tại của tài khoản [{}]: {} VND | Số tiền yêu cầu chuyển: {} VND",
                senderId, currentBalance, transferAmount);

        if (currentBalance.compareTo(transferAmount) < 0) {
            String errorMsg = String.format(
                    "Số dư tài khoản [%s] không đủ! Số dư hiện tại: %,.2f VND, Cần: %,.2f VND",
                    senderId, currentBalance, transferAmount
            );
            log.error("❌ [CoreBankingService] {}", errorMsg);
            return TransferResponse.failed(UUID.randomUUID().toString(), errorMsg);
        }

        // 3. Deduct balance & return SUCCESS
        BigDecimal newBalance = currentBalance.subtract(transferAmount);
        accountBalances.put(senderId, newBalance);
        String txId = "TXN-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();

        log.info("✅ [CoreBankingService] Giao dịch thành công! Mã giao dịch: {}, Số dư còn lại: %,.2f VND",
                txId, newBalance);

        String successMsg = String.format(
                "Chuyển khoản thành công %,.2f VND từ tài khoản %s tới STK %s ngân hàng %s với nội dung: '%s'. Mã giao dịch: %s. Số dư còn lại: %,.2f VND",
                transferAmount, senderId, request.receiverAccountNumber(), request.bankCode(), request.description(), txId, newBalance
        );

        return TransferResponse.success(txId, successMsg);
    }
}
