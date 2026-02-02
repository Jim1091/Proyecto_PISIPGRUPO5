package com.uisrael.clienteconsumo.service;

import java.util.List;

import com.uisrael.clienteconsumo.model.dto.request.PagoRequestDTO;
import com.uisrael.clienteconsumo.model.dto.response.PagoResponseDTO;

public interface IPagoServicio {

	List<PagoResponseDTO> listarPago();

	void crearPago(PagoRequestDTO dto);
}
