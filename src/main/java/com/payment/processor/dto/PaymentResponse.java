package com.payment.processor.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.payment.processor.enums.PaymentMethod;
import com.payment.processor.enums.PaymentStatus;

public record PaymentResponse (
    Long id,
    String transactionId,
    String customerId,
    String merchantId,
    BigDecimal amount,
    PaymentMethod paymentMethod,
    PaymentStatus status,
    String description,
    String errorMessage,
    LocalDateTime createdAt,
    LocalDateTime processedAt,
    // Dados adicionais específicos
    String boletoUrl,
    String pixQrCode,
    String pixCopyPaste
) implements Serializable {}
