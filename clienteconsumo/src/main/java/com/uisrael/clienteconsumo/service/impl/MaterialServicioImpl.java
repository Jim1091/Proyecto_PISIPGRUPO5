package com.uisrael.clienteconsumo.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.uisrael.clienteconsumo.model.dto.request.MaterialRequestDTO;
import com.uisrael.clienteconsumo.model.dto.response.MaterialResponseDTO;
import com.uisrael.clienteconsumo.service.IMaterialServicio;

@Service
public class MaterialServicioImpl implements IMaterialServicio{

private final WebClient webmaterial;
	
	public MaterialServicioImpl(WebClient webmaterial) {
		
		this.webmaterial = webmaterial;
	}
	
	//listar
	@Override
	public List<MaterialResponseDTO> listarMaterial() {
		return webmaterial.get().uri("/materiales").retrieve().bodyToFlux(MaterialResponseDTO.class).collectList().block();
	}
	
	//crear
	@Override
	public void crearMaterial(MaterialRequestDTO dto) {
		webmaterial.post().uri("/materiales").bodyValue(dto).retrieve().toBodilessEntity().block();
		
	}
	
}
