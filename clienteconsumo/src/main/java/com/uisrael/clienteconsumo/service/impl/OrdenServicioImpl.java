package com.uisrael.clienteconsumo.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.uisrael.clienteconsumo.model.dto.request.OrdenRequestDTO;
import com.uisrael.clienteconsumo.model.dto.response.OrdenResponseDTO;
import com.uisrael.clienteconsumo.service.IOrdenServicio;

@Service
public class OrdenServicioImpl implements IOrdenServicio{
	private final WebClient weborden;

	
	 OrdenServicioImpl(WebClient weborden) {
		this.weborden = weborden;
	}

	@Override
	public List<OrdenResponseDTO> listarOrden() {
		return weborden.get().uri("/orden").retrieve().bodyToFlux(OrdenResponseDTO.class).collectList().block();
	}

	@Override
	public void crearOrden(OrdenRequestDTO dto) {
		weborden.post().uri("/orden").bodyValue(dto).retrieve().toBodilessEntity().block();
		
	}
}
