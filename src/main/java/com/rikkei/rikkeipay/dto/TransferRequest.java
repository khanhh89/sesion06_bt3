package com.rikkei.rikkeipay.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

/**
 * Record DTO đại diện cho dữ liệu giao dịch chuyển khoản ngân hàng.
 */
public record TransferRequest(

    @NotBlank(message = "ID tài khoản nguồn (senderAccountId) không được để trống")
    String senderAccountId,

    @NotBlank(message = "Số tài khoản người nhận (receiverAccountNumber) không được để trống")
    @Pattern(regexp = "^[0-9]{6,20}$", message = "Số tài khoản người nhận phải chứa từ 6 đến 20 chữ số")
    String receiverAccountNumber,

    @NotBlank(message = "Mã ngân hàng (bankCode) không được để trống")
    @Pattern(
        regexp = "^(VCB|TCB|MB|ACB|BIDV|CTG|VPB|TPB|STB|VIB)$",
        message = "Mã ngân hàng nhận không hợp lệ. Danh sách hỗ trợ: VCB, TCB, MB, ACB, BIDV, CTG, VPB, TPB, STB, VIB"
    )
    String bankCode,

    @NotNull(message = "Số tiền chuyển khoản (amount) không được để trống")
    @DecimalMin(value = "10000.00", inclusive = false, message = "Số tiền chuyển khoản phải lớn hơn 10,000 VND")
    BigDecimal amount,

    @NotBlank(message = "Nội dung chuyển khoản (description) không được để trống")
    @Size(max = 255, message = "Nội dung chuyển khoản không được vượt quá 255 ký tự")
    String description
) {}
