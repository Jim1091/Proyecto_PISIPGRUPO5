package com.uisrael.clienteconsumo.model.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.uisrael.clienteconsumo.model.dto.request.ClienteRequestDTO;
import com.uisrael.clienteconsumo.model.dto.request.UsuarioRequestDTO;

import lombok.Data;

@Data
public class OrdenResponseDTO {

	private int idOrden;
	private String codigoOrden;
	private LocalDateTime fechaIngreso;
	private LocalDateTime fechaSalida;
	private String detalleProblema;
	private String observaciones;
	private BigDecimal totalCobro;
	private boolean pagado;
	private LocalDateTime creadoEn;
	private boolean estado;
	private String estadoOrden;
	
	private ClienteRequestDTO fkCliente;
	private UsuarioRequestDTO fkUsuario;
}
