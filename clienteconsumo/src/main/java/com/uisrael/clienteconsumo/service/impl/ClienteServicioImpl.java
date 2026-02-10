package com.uisrael.clienteconsumo.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.uisrael.clienteconsumo.model.dto.request.ClienteRequestDTO;
import com.uisrael.clienteconsumo.model.dto.response.ClienteResponseDTO;
import com.uisrael.clienteconsumo.service.IClienteServicio;

@Service
public class ClienteServicioImpl implements IClienteServicio{
	
	private final WebClient webcliente;
	
	public ClienteServicioImpl(WebClient webcliente) {
		
		this.webcliente = webcliente;
	}
	
	//listar
	@Override
	public List<ClienteResponseDTO> listarCliente() {
		return webcliente.get().uri("/clientes").retrieve().bodyToFlux(ClienteResponseDTO.class).collectList().block();
	}
	
	//crear
	@Override
	public void crearCliente(ClienteRequestDTO dto) {
		webcliente.post().uri("/clientes").bodyValue(dto).retrieve().toBodilessEntity().block();
		
	}
	
	//buscar(para editar)
	@Override
	public ClienteResponseDTO buscarPorId(int idCliente) {
		return webcliente.get().uri("/cliente/buscarId").retrieve().bodyToFlux(ClienteResponseDTO.class).blockFirst();
	}

	//eliminar
	@Override
	public void eliminarCliente(int idCliente) {
	    webcliente.delete()
	        .uri("/clientes?idCliente=" + idCliente)
	        .retrieve()
	        .toBodilessEntity()
	        .block();
	}
	
}
