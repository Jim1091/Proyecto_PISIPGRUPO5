package com.uisrael.clienteconsumo.service;

import java.util.List;

import com.uisrael.clienteconsumo.model.dto.request.OrdenRequestDTO;
import com.uisrael.clienteconsumo.model.dto.response.OrdenResponseDTO;

public interface IOrdenServicio {
	List<OrdenResponseDTO> listarOrden();

	void crearOrden(OrdenRequestDTO dto);
}
