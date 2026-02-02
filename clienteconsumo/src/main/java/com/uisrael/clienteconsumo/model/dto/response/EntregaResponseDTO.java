package com.uisrael.clienteconsumo.model.dto.response;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class EntregaResponseDTO {

	private int Orden;
	private int idEntrega;
    private int entregadoPor;
    private int recibidoPor;
    private LocalDateTime fechaEntrega;
    private String notas;
	
}
