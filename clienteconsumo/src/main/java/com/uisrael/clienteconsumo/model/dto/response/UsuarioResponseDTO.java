package com.uisrael.clienteconsumo.model.dto.response;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class UsuarioResponseDTO {

	private int idUsuario;
	private String usuario; // Se coloca el nombre de Usuario para el ingreso. Debe ser único.
	private String nombre;
	private String apellido;
	private String rol;
	private String telefono;
	private String correo;
	private LocalDateTime creadoEn;
	private boolean estado; //true: activo - false: eliminado
	
}
