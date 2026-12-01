package com.personalizeja.arte.dto;

import java.time.LocalDateTime;

import com.personalizeja.arte.enums.StatusAprovacao;

public record ArteResponse(
        Long id,
        Long produtoId,
        Long pedidoId,
        Integer versao,
        String arquivoUrl,
        StatusAprovacao status,
        String comentarioCliente,
        LocalDateTime dataEnvio,
        LocalDateTime dataAprovacao) {
}