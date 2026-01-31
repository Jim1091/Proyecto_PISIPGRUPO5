package com.uisrael.clienteconsumo.service;

import java.util.List;

import com.uisrael.clienteconsumo.model.dto.ClienteRequestDTO;
import com.uisrael.clienteconsumo.model.dto.ClienteResponseDTO;

public interface IClienteServicio {

	List<ClienteResponseDTO> listarCliente();
	
	void crearCliente(ClienteRequestDTO dto);
	
}
