package com.payment.processor.service;

import com.payment.processor.dto.PaymentRequest;
import com.payment.processor.dto.PaymentResponse;
import com.payment.processor.entities.Payment;
import com.payment.processor.enums.PaymentStatus;
import com.payment.processor.factory.PaymentProcessorFactory;
import com.payment.processor.repository.PaymentRepository;
import com.payment.processor.strategy.PaymentProcessor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class PaymentService {

    private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(PaymentService.class);
    
    private final PaymentRepository paymentRepository;
    private final PaymentProcessorFactory processorFactory;

    public PaymentService(PaymentRepository paymentRepository,
                          PaymentProcessorFactory processorFactory) {
        this.paymentRepository = paymentRepository;
        this.processorFactory = processorFactory;
    }
    
    @Transactional
    public PaymentResponse processPayment(PaymentRequest request) {
        log.info("Iniciando processamento de pagamento para cliente: {}", request.customerId());
        
        // Criar entidade de pagamento
        Payment payment = new Payment();
        payment.setTransactionId(UUID.randomUUID().toString());
        payment.setCustomerId(request.customerId());
        payment.setMerchantId(request.merchantId());
        payment.setAmount(request.amount());
        payment.setPaymentMethod(request.paymentMethod());
        payment.setDescription(request.description());
        payment.setStatus(PaymentStatus.PROCESSING);

        // Salvar no banco
        payment = paymentRepository.save(payment);
        
        try {
            // Obter o processador adequado e processar
            PaymentProcessor processor = processorFactory.getProcessor(request.paymentMethod());
            PaymentResponse response = processor.process(request, payment);
            
            // Atualizar no banco
            paymentRepository.save(payment);
            
            log.info("Pagamento processado com sucesso: {} - Status: {}", 
                    payment.getTransactionId(), payment.getStatus());
            
            return response;
            
        } catch (Exception e) {
            log.error("Erro ao processar pagamento: {}", payment.getTransactionId(), e);
            payment.setStatus(PaymentStatus.DECLINED);
            payment.setErrorMessage("Erro ao processar pagamento: " + e.getMessage());
            paymentRepository.save(payment);
            
            throw new RuntimeException("Erro ao processar pagamento", e);
        }
    }
    
    public PaymentResponse getPaymentByTransactionId(String transactionId) {
        Payment payment = paymentRepository.findByTransactionId(transactionId)
                .orElseThrow(() -> new RuntimeException("Pagamento não encontrado"));
        
        return convertToResponse(payment);
    }
    
    public List<PaymentResponse> getPaymentsByCustomer(String customerId) {
        return paymentRepository.findByCustomerId(customerId).stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }
    
    public List<PaymentResponse> getPaymentsByMerchant(String merchantId) {
        return paymentRepository.findByMerchantId(merchantId).stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }
    
    @Transactional
    public PaymentResponse cancelPayment(String transactionId) {
        Payment payment = paymentRepository.findByTransactionId(transactionId)
                .orElseThrow(() -> new RuntimeException("Pagamento não encontrado"));
        
        if (payment.getStatus() != PaymentStatus.PENDING && 
            payment.getStatus() != PaymentStatus.APPROVED) {
            throw new RuntimeException("Pagamento não pode ser cancelado no status atual");
        }
        
        payment.setStatus(PaymentStatus.CANCELLED);
        paymentRepository.save(payment);
        
        log.info("Pagamento cancelado: {}", transactionId);
        
        return convertToResponse(payment);
    }
    
    private PaymentResponse convertToResponse(Payment payment) {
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
                null, // boletoUrl
                null, // pixQrCode
                null  // pixCopyPaste
        );
    }
}
