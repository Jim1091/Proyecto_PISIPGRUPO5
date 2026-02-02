package com.uisrael.clienteconsumo.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.uisrael.clienteconsumo.model.dto.request.EquipoRequestDTO;
import com.uisrael.clienteconsumo.model.dto.response.EquipoResponseDTO;
import com.uisrael.clienteconsumo.service.IEquipoServicio;

@Service
public class EquipoServicioImpl implements IEquipoServicio{

	private final WebClient webequipo;
	
	public EquipoServicioImpl(WebClient webequipo) {
		
		this.webequipo = webequipo;
	}
	
		//listar
		@Override
		public List<EquipoResponseDTO> listarEquipo() {
			return webequipo.get().uri("/equipo").retrieve().bodyToFlux(EquipoResponseDTO.class).collectList().block();
		}
		
		//crear
		@Override
		public void crearEquipo(EquipoRequestDTO dto) {
			webequipo.post().uri("/equipo").bodyValue(dto).retrieve().toBodilessEntity().block();
			
		}
	
}
