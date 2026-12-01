package com.personalizeja.arte.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ArtePersonalizadaRequest(
        @NotNull Long pedidoId,
        @NotBlank String arquivoUrl) {
}
