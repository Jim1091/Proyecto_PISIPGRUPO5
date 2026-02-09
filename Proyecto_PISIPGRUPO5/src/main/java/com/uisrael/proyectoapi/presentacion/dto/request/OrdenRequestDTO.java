package com.uisrael.proyectoapi.presentacion.dto.request;

import java.math.BigDecimal;			
import java.time.LocalDateTime;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
	
@Data
public class OrdenRequestDTO {

	private int idOrden;
	@NotBlank
	private String codigoOrden;
	
	private LocalDateTime fechaIngreso;
	
	private LocalDateTime fechaSalida;
	
	private String detalleProblema;
	
	private String observaciones;
	
	private BigDecimal totalCobro;

	private Boolean pagado;
	
	private LocalDateTime creadoEn;
	
	private Boolean estado;
	
	private String estadoOrden;
	
	private ClienteRequestDTO fkCliente;
	
	private UsuarioRequestDTO fkUsuario;
}
