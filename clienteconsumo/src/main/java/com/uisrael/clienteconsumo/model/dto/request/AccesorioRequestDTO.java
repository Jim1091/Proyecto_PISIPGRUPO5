package com.uisrael.clienteconsumo.model.dto.request;

import lombok.Data;

@Data
public class AccesorioRequestDTO {
	
	private int idAccesorio;
    private String descripcion;
    private boolean incluido;
}
