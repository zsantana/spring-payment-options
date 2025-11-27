package com.payment.processor.strategy;

import com.payment.processor.dto.PaymentRequest;
import com.payment.processor.dto.PaymentResponse;
import com.payment.processor.entities.Payment;
import com.payment.processor.enums.PaymentMethod;
import com.payment.processor.enums.PaymentStatus;
import org.springframework.stereotype.Component;
import java.time.LocalDateTime;
import java.util.Random;

@Component
public class CreditCardProcessor implements PaymentProcessor {

    private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(CreditCardProcessor.class);
    
    private final Random random = new Random();
    
    @Override
    public PaymentResponse process(PaymentRequest request, Payment payment) {
        log.info("Processando pagamento com cartão de crédito: {}", payment.getTransactionId());
        
        // Simulação de validação do cartão
        if (!validateCard(request.creditCardData().cardNumber())) {
            payment.setStatus(PaymentStatus.DECLINED);
            payment.setErrorMessage("Cartão inválido");
            payment.setProcessedAt(LocalDateTime.now());
            
            return buildResponse(payment);
        }
        
        // Simulação de comunicação com adquirente (90% de aprovação)
        boolean approved = random.nextInt(100) < 90;
        
        if (approved) {
            payment.setStatus(PaymentStatus.APPROVED);
            log.info("Pagamento aprovado: {}", payment.getTransactionId());
        } else {
            payment.setStatus(PaymentStatus.DECLINED);
            payment.setErrorMessage("Pagamento recusado pela operadora");
            log.warn("Pagamento recusado: {}", payment.getTransactionId());
        }
        
        payment.setProcessedAt(LocalDateTime.now());
        return buildResponse(payment);
    }
    
    @Override
    public boolean supports(PaymentMethod method) {
        return method == PaymentMethod.CREDIT_CARD || method == PaymentMethod.DEBIT_CARD;
    }
    
    private boolean validateCard(String cardNumber) {
        // Implementação simplificada do algoritmo de Luhn
        return cardNumber != null && cardNumber.length() == 16;
    }
    
    private PaymentResponse buildResponse(Payment payment) {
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
            null, // boletoUrl - não aplicável para cartão
            null, // pixQrCode - não aplicável para cartão
            null  // pixCopyPaste - não aplicável para cartão
        );
    }
}