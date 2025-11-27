package com.payment.processor.dto;

import java.io.Serializable;
import java.math.BigDecimal;

import com.payment.processor.enums.PaymentMethod;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record PaymentRequest(
    @NotBlank(message = "Customer ID é obrigatório")
    String customerId,
    
    @NotBlank(message = "Merchant ID é obrigatório")
    String merchantId,
    
    @NotNull(message = "Valor é obrigatório")
    @DecimalMin(value = "0.01", message = "Valor deve ser maior que zero")
    BigDecimal amount,
    
    @NotNull(message = "Método de pagamento é obrigatório")
    PaymentMethod paymentMethod,
    
    @Size(max = 500, message = "Descrição não pode exceder 500 caracteres")
    String description,
    
    // Dados específicos por método de pagamento
     CreditCardData creditCardData,
     PixData pixData,
     BoletoData boletoData
     ) implements Serializable {}
