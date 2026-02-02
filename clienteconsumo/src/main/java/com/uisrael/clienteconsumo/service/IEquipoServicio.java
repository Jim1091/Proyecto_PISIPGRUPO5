package com.uisrael.clienteconsumo.service;

import java.util.List;

import com.uisrael.clienteconsumo.model.dto.request.EquipoRequestDTO;
import com.uisrael.clienteconsumo.model.dto.response.EquipoResponseDTO;


public interface IEquipoServicio {

	List<EquipoResponseDTO> listarEquipo();
	
	void crearEquipo (EquipoRequestDTO dto);
	
}
