package com.uisrael.clienteconsumo.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.uisrael.clienteconsumo.model.dto.request.DiagnosticoRequestDTO;
import com.uisrael.clienteconsumo.model.dto.response.DiagnosticoResponseDTO;
import com.uisrael.clienteconsumo.service.IDiagnosticoServicio;
@Service
public class DiagnosticoServicioImpl implements IDiagnosticoServicio{
    private final WebClient webdiagnostico;

	public DiagnosticoServicioImpl(WebClient webdiagnostico) {
		this.webdiagnostico = webdiagnostico;
	}

	@Override
	public List<DiagnosticoResponseDTO> listarDiagnostico() {
		return webdiagnostico.get().uri("/ordenInterna").retrieve().bodyToFlux(DiagnosticoResponseDTO.class).collectList().block();
	}

	@Override
	public void crearEntrega(DiagnosticoRequestDTO dto) {
		webdiagnostico.post().uri("/ordenInterna").bodyValue(dto).retrieve().toBodilessEntity().block();
		
	}
    
    
}
