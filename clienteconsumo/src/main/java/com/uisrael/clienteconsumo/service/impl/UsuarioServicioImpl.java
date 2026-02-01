package com.uisrael.clienteconsumo.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.uisrael.clienteconsumo.model.dto.request.UsuarioRequestDTO;
import com.uisrael.clienteconsumo.model.dto.response.UsuarioResponseDTO;
import com.uisrael.clienteconsumo.service.IUsuarioServicio;


@Service
public class UsuarioServicioImpl implements IUsuarioServicio{
	private final WebClient webcliente;

	public UsuarioServicioImpl(WebClient webcliente) {
		this.webcliente = webcliente;
	}

	@Override
	public List<UsuarioResponseDTO> listarUsuario() {
		return webcliente.get().uri("/usuario").retrieve().bodyToFlux(UsuarioResponseDTO.class).collectList().block();
	}

	@Override
	public void crearUsuario(UsuarioRequestDTO dto) {
		webcliente.post().uri("/usuario").bodyValue(dto).retrieve().toBodilessEntity().block();
		
	}
	
	
	
}
