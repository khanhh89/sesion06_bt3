package com.rikkei.rikkeipay.config;

import com.rikkei.rikkeipay.dto.TransferRequest;
import com.rikkei.rikkeipay.dto.TransferResponse;
import com.rikkei.rikkeipay.service.CoreBankingService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Description;

import java.util.function.Function;

@Configuration
public class BankToolConfig {

    private static final Logger log = LoggerFactory.getLogger(BankToolConfig.class);

    @Bean(name = "bankTransferTool")
    @Description(
        "Thực hiện giao dịch chuyển khoản ngân hàng từ tài khoản người dùng tới tài khoản người nhận. " +
        "Yêu cầu tham số đầu vào TransferRequest gồm: senderAccountId (ID tài khoản nguồn), " +
        "receiverAccountNumber (số tài khoản nhận), bankCode (mã ngân hàng nhận: VCB, TCB, MB, ACB, BIDV, CTG, VPB, TPB, STB, VIB), " +
        "amount (số tiền chuyển > 10,000 VND), và description (nội dung chuyển khoản). " +
        "Trả về TransferResponse gồm transactionId, status (SUCCESS/FAILED) và message."
    )
    public Function<TransferRequest, TransferResponse> bankTransferTool(CoreBankingService coreBankingService) {
        log.info("🤖 [Spring AI Tool Config] Đã đăng ký Bean 'bankTransferTool'");
        return request -> {
            log.info("📥 [Spring AI Tool Call] Triggered 'bankTransferTool' với request: {}", request);
            return coreBankingService.processTransfer(request);
        };
    }
}
