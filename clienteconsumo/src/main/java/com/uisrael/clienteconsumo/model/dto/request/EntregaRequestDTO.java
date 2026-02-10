package com.uisrael.clienteconsumo.model.dto.request;


import lombok.Data;

@Data
public class EntregaRequestDTO {

    private int entregadoPor;
    private int recibidoPor;
    private String notas;
	
}
