package com.payment.processor.strategy;

import com.payment.processor.dto.PaymentRequest;
import com.payment.processor.dto.PaymentResponse;
import com.payment.processor.entities.Payment;

public interface PaymentProcessor {
    
    PaymentResponse process(PaymentRequest request, Payment payment);
    
    boolean supports(com.payment.processor.enums.PaymentMethod method);
}
