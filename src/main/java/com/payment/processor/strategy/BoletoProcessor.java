package com.payment.processor.strategy;

import com.payment.processor.dto.PaymentRequest;
import com.payment.processor.dto.PaymentResponse;
import com.payment.processor.entities.Payment;
import com.payment.processor.enums.PaymentMethod;
import com.payment.processor.enums.PaymentStatus;
import org.springframework.stereotype.Component;
import java.time.LocalDateTime;

@Component
public class BoletoProcessor implements PaymentProcessor {

    private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(BoletoProcessor.class);
    
    @Override
    public PaymentResponse process(PaymentRequest request, Payment payment) {
        log.info("Processando boleto: {}", payment.getTransactionId());
        
        // Gerar boleto
        String boletoUrl = generateBoleto(payment);
        
        // Boleto sempre começa como PENDING
        payment.setStatus(PaymentStatus.PENDING);
        payment.setProcessedAt(LocalDateTime.now());
        
        log.info("Boleto gerado com sucesso: {}", payment.getTransactionId());

        return new PaymentResponse(
                payment.getId(),
                payment.getTransactionId(),
                payment.getCustomerId(),
                payment.getMerchantId(),
                payment.getAmount(),
                payment.getPaymentMethod(),
                payment.getStatus(),
                payment.getDescription(),
                payment.getErrorMessage(),
                payment.getCreatedAt(),
                payment.getProcessedAt(),
                boletoUrl,
                null, // pixQrCode - não aplicável para Boleto
                null  // pixCopyPaste - não aplicável para Boleto
        );
    }

    @Override
    public boolean supports(PaymentMethod method) {
        return method == PaymentMethod.BOLETO;
    }

    private String generateBoleto(Payment payment) {
        String boletoUrl = "https://payments.example.com/boleto/" + payment.getTransactionId() + ".pdf";
        return boletoUrl;
    }
    
}
