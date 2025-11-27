package com.payment.processor.factory;

import com.payment.processor.enums.PaymentMethod;
import com.payment.processor.strategy.PaymentProcessor;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
public class PaymentProcessorFactory {
    
    private final List<PaymentProcessor> processors;
    
    public PaymentProcessorFactory(List<PaymentProcessor> processors) {
        this.processors = processors;
    }
    
    public PaymentProcessor getProcessor(PaymentMethod method) {
        return processors.stream()
                .filter(processor -> processor.supports(method))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException(
                        "Método de pagamento não suportado: " + method));
    }
}