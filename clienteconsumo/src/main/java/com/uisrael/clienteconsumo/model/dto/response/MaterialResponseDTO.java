package com.uisrael.clienteconsumo.model.dto.response;

import java.math.BigDecimal;

import com.uisrael.clienteconsumo.model.dto.request.ProveedorRequestDTO;

import lombok.Data;

@Data
public class MaterialResponseDTO {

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
