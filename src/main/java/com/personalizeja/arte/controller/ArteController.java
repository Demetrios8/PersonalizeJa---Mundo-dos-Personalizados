package com.personalizeja.arte.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.personalizeja.arte.dto.ArtePersonalizadaRequest;
import com.personalizeja.arte.dto.ArteRequest;
import com.personalizeja.arte.dto.ArteResponse;
import com.personalizeja.arte.dto.ComentarioRequest;
import com.personalizeja.arte.mapper.ArteMapper;
import com.personalizeja.arte.service.ArteService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api")
public class ArteController {

    private final ArteService service;
    private final ArteMapper mapper;

    public ArteController(ArteService service, ArteMapper mapper) {
        this.service = service;
        this.mapper = mapper;
    }

    @PostMapping("/produtos/{produtoId}/artes")
    public ResponseEntity<ArteResponse> enviarPadrao(@PathVariable Long produtoId,
                                                     @Valid @RequestBody ArteRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(mapper.paraResponse(service.enviarArtePadrao(produtoId, req.arquivoUrl())));
    }

    @PostMapping("/produtos/{produtoId}/artes/personalizada")
    public ResponseEntity<ArteResponse> enviarPersonalizada(@PathVariable Long produtoId,
                                                            @Valid @RequestBody ArtePersonalizadaRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(mapper.paraResponse(
                        service.enviarArtePersonalizada(produtoId, req.pedidoId(), req.arquivoUrl())));
    }

    @GetMapping("/produtos/{produtoId}/artes")
    public List<ArteResponse> listarPorProduto(@PathVariable Long produtoId) {
        return service.listarPorProduto(produtoId).stream().map(mapper::paraResponse).toList();
    }

    @GetMapping("/artes/{id}")
    public ArteResponse buscar(@PathVariable Long id) {
        return mapper.paraResponse(service.buscarPorId(id));
    }

    @PatchMapping("/artes/{id}/analise")
    public ArteResponse iniciarAnalise(@PathVariable Long id) {
        return mapper.paraResponse(service.iniciarAnalise(id));
    }

    @PatchMapping("/artes/{id}/aprovar")
    public ArteResponse aprovar(@PathVariable Long id) {
        return mapper.paraResponse(service.aprovar(id));
    }

    @PatchMapping("/artes/{id}/reprovar")
    public ArteResponse reprovar(@PathVariable Long id, @Valid @RequestBody ComentarioRequest req) {
        return mapper.paraResponse(service.reprovar(id, req.comentario()));
    }

    @PatchMapping("/artes/{id}/revisao")
    public ArteResponse solicitarRevisao(@PathVariable Long id, @Valid @RequestBody ComentarioRequest req) {
        return mapper.paraResponse(service.solicitarRevisao(id, req.comentario()));
    }
}
