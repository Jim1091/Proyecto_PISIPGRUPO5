package com.uisrael.clienteconsumo.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.uisrael.clienteconsumo.model.dto.request.ReparacionRequestDTO;
import com.uisrael.clienteconsumo.model.dto.response.ReparacionResponseDTO;
import com.uisrael.clienteconsumo.service.IReparacionServicio;

@Service
public class ReparacionServicioImpl implements IReparacionServicio {

    private final WebClient webreparacion;

    public ReparacionServicioImpl(WebClient webreparacion) {
        this.webreparacion = webreparacion;
    }

	@Override
	public List<ReparacionResponseDTO> listarReparacion() {
		return webreparacion.get().uri("/accionReparacion").retrieve().bodyToFlux(ReparacionResponseDTO.class).collectList().block();
	}

	@Override
	public void crearReparacion(ReparacionRequestDTO dto) {
		webreparacion.post().uri("/usuario").bodyValue(dto).retrieve().toBodilessEntity().block();
		
	}
}
   