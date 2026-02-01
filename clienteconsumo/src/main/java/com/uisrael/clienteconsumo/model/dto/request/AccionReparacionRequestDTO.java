package com.uisrael.clienteconsumo.model.dto.request;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class AccionReparacionRequestDTO {

	private int idAccion;
    private int tecnicoId;
    private String descripcion;
    private LocalDateTime fechaAccion;
	
}
