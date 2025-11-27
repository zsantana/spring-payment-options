package com.payment.processor.strategy;

import com.payment.processor.dto.PaymentRequest;
import com.payment.processor.dto.PaymentResponse;
import com.payment.processor.entities.Payment;
import com.payment.processor.enums.PaymentMethod;
import com.payment.processor.enums.PaymentStatus;
import org.springframework.stereotype.Component;
import java.time.LocalDateTime;
import java.util.UUID;

@Component
public class PixProcessor implements PaymentProcessor {

    private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(PixProcessor.class);
    
    @Override
    public PaymentResponse process(PaymentRequest request, Payment payment) {
        log.info("Processando pagamento PIX: {}", payment.getTransactionId());
        
        // Gerar QR Code e código copia e cola
        String qrCode = generateQrCode(payment);
        String copyPaste = generateCopyPaste(payment);
        
        // PIX começa como PENDING e será confirmado quando o pagamento for realizado
        payment.setStatus(PaymentStatus.PENDING);
        payment.setProcessedAt(LocalDateTime.now());
        
        log.info("PIX gerado com sucesso: {}", payment.getTransactionId());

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
                null, // boletoUrl - não aplicável para PIX
                qrCode,
                copyPaste
        );
    }

    @Override
    public boolean supports(PaymentMethod method) {
        return method == PaymentMethod.PIX;
    }

    private String generateQrCode(Payment payment) {
        String qrCode = "data:image/png;base64,iVBORw0KGgoAAAANS" + UUID.randomUUID().toString();
        return qrCode;
    }

    private String generateCopyPaste(Payment payment) {
        String copyPaste = "00020126580014BR.GOV.BCB.PIX" + payment.getTransactionId();
        return copyPaste;
    }
    
   
}