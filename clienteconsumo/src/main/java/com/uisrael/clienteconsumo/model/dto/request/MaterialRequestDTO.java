package com.uisrael.clienteconsumo.model.dto.request;

import java.math.BigDecimal;

import lombok.Data;

@Data
public class MaterialRequestDTO {

	private int idMaterial;
	private String codigoMaterial;
	private String nombre;
	private String descripcion;
	private BigDecimal costoCompra;
	private BigDecimal costoVenta;
	private Integer stock; // Puede ser null
	private boolean estado; //true: activo - false: eliminado
	private ProveedorRequestDTO fkProveedor;
	
}
