package com.uisrael.clienteconsumo.model.dto.request;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class OrdenInternaRequestDTO {

	 	private int idOrdenInterna;
	    private int tecnicoId;
	    private int estadoId;
	    private String diagnostico;
	    private String observaciones;
	    private int creadoPor;
	    private LocalDateTime creadoEn;
	
}
