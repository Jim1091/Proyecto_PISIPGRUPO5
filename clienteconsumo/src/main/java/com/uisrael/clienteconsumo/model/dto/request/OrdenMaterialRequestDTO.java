package com.uisrael.clienteconsumo.model.dto.request;

import java.math.BigDecimal;

import lombok.Data;

@Data
public class OrdenMaterialRequestDTO {

	private int idOrdenMaterial;
    private int cantidad;
    private BigDecimal costoUnitario;
    private BigDecimal precioUnitario;
	
}
