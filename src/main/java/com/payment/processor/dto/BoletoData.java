package com.payment.processor.dto;

import java.io.Serializable;
import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;

public record BoletoData(
    @NotBlank(message = "Nome do pagador é obrigatório")
    String payerName,

    @NotBlank(message = "CPF/CNPJ é obrigatório")
    String payerDocument,
    LocalDate dueDate
) implements Serializable {}
