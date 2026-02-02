package com.uisrael.clienteconsumo.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.uisrael.clienteconsumo.model.dto.request.EntregaRequestDTO;
import com.uisrael.clienteconsumo.model.dto.response.EntregaResponseDTO;
import com.uisrael.clienteconsumo.service.IEntregaServicio;

@Service
public class EntregaServicioImpl implements IEntregaServicio {

    private final WebClient webcliente;

    public EntregaServicioImpl(WebClient webcliente) {
        this.webcliente = webcliente;
    }

    @Override
    public List<EntregaResponseDTO> listarEntrega() {
        return webcliente
                .get()
                .uri("/entrega")
                .retrieve()
                .bodyToFlux(EntregaResponseDTO.class)
                .collectList()
                .block();
    }

    @Override
    public void crearEntrega(EntregaRequestDTO dto) {
        webcliente
                .post()
                .uri("/entrega")
                .bodyValue(dto)
                .retrieve()
                .toBodilessEntity()
                .block();
    }
}
