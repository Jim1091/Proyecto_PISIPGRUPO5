package com.uisrael.clienteconsumo.service;

import java.util.List;

import com.uisrael.clienteconsumo.model.dto.request.ReparacionRequestDTO;
import com.uisrael.clienteconsumo.model.dto.response.ReparacionResponseDTO;

public interface IReparacionServicio {
	List<ReparacionResponseDTO> listarReparacion();

	void crearReparacion(ReparacionRequestDTO dto);
}
