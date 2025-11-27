package com.payment.processor.dto;

import jakarta.validation.constraints.NotBlank;

public record PixData(
    @NotBlank(message = "Chave PIX é obrigatória")
    String pixKey,

    String pixKeyType // CPF, CNPJ, EMAIL, TELEFONE, ALEATORIA
) {}
