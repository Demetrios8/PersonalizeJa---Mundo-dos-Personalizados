package com.personalizeja.arte.mapper;

import org.springframework.stereotype.Component;

import com.personalizeja.arte.dto.ArteResponse;
import com.personalizeja.arte.entity.Arte;

@Component
public class ArteMapper {

    public ArteResponse paraResponse(Arte a) {
        Long pedidoId = a.getPedido() != null ? a.getPedido().getId() : null;
        return new ArteResponse(a.getId(), a.getProduto().getId(), pedidoId, a.getVersao(),
                a.getArquivoUrl(), a.getStatus(), a.getComentarioCliente(),
                a.getDataEnvio(), a.getDataAprovacao());
    }
}
