package com.uisrael.proyectoapi.presentacion.dto.request;

import java.time.LocalDateTime;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
@Data	
public class UsuarioRequestDTO {
	
	@Min(value = 1, message = "idUsuario debe ser mayor a 0")
	private int idUsuario;
	@NotBlank
	private  String usuario;
	@NotBlank
	private  String nombre;
	@NotBlank
	private  String apellido;
	@NotBlank
	private  String rol;
	@NotBlank
	private  String telefono;
	@NotBlank
	private  String correo;
	
	private  LocalDateTime creadoEn;
	
	private  boolean estado; 
	
	private String password;


}
