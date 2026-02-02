package com.uisrael.clienteconsumo.model.dto.request;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class UsuarioRequestDTO {

	private String usuario;
	private String nombre;
	private String apellido;
	private String rol;
	private String telefono;
	private String correo;
	
}
