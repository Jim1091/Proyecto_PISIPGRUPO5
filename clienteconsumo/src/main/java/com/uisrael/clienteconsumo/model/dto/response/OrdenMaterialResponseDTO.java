package com.uisrael.clienteconsumo.model.dto.response;

import java.math.BigDecimal;

import lombok.Data;

@Data
public class OrdenMaterialResponseDTO {

	private int idOrdenMaterial;
    private int cantidad;
    private BigDecimal costoUnitario;
    private BigDecimal precioUnitario;
	
}
