package com.uisrael.proyectoapi.aplicacion.casosuso.entradas;

import java.util.List;

import com.uisrael.proyectoapi.dominio.entidades.Equipo;

public interface IEquipoCasoUso {
	
	Equipo crear(Equipo equipo);
	
	Equipo obtenerPorId(int idEquipo);
	
	List<Equipo> listarTodos();
	
	void eliminar(int idEquipo);

}
