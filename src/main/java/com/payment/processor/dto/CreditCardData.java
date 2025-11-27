package com.payment.processor.dto;

import java.io.Serializable;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record CreditCardData(
    
    @NotBlank(message = "Número do cartão é obrigatório")
    @Pattern(regexp = "\\d{16}", message = "Número do cartão deve ter 16 dígitos")
    String cardNumber,

    @NotBlank(message = "Nome do titular é obrigatório")
    String cardHolderName,
    
    @NotBlank(message = "Data de validade é obrigatória")
    @Pattern(regexp = "\\d{2}/\\d{2}", message = "Data de validade deve estar no formato MM/AA")
    String expiryDate,
    
    @NotBlank(message = "CVV é obrigatório")
    @Pattern(regexp = "\\d{3,4}", message = "CVV deve ter 3 ou 4 dígitos")
    String cvv,

    @Min(value = 1, message = "Parcelas deve ser no mínimo 1")
    @Max(value = 12, message = "Parcelas deve ser no máximo 12")
    Integer installments

   ) implements Serializable {}
