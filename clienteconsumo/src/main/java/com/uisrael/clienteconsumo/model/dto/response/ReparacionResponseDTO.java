package com.uisrael.clienteconsumo.model.dto.response;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class ReparacionResponseDTO {

	private int Orden;
	private int idAccion;
	private int tecnicoId;
	private String descripcion;
	private LocalDateTime fechaAccion;

}
