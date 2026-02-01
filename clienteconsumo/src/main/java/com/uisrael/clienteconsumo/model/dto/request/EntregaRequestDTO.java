package com.uisrael.clienteconsumo.model.dto.request;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class EntregaRequestDTO {

	private int idEntrega;
    private int entregadoPor;
    private int recibidoPor;
    private LocalDateTime fechaEntrega;
    private String notas;
	
}
