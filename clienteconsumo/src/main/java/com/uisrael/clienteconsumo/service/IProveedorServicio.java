package com.uisrael.clienteconsumo.service;

import java.util.List;

import com.uisrael.clienteconsumo.model.dto.request.ProveedorRequestDTO;
import com.uisrael.clienteconsumo.model.dto.response.ProveedorResponseDTO;

public interface IProveedorServicio {
	
	List<ProveedorResponseDTO> listarUsuario();

	void crearUsuario(ProveedorRequestDTO dto);
}
