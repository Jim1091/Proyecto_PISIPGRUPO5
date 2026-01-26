package com.uisrael.proyectoapi.infraestructura.repositorios;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.uisrael.proyectoapi.dominio.entidades.Accesorio;
import com.uisrael.proyectoapi.infraestructura.persistencia.jpa.AccesorioJpa;

public interface IAccesorioJpaRepositorio extends JpaRepository<AccesorioJpa, Integer> {

	// 1️ Listar todos los accesorios
    @Query("SELECT a FROM Accesorio a")
    List<Accesorio> listar();

    // 2️ Buscar por descripción
    @Query("SELECT a FROM Accesorio a WHERE a.descripcion = ?1")
    List<Accesorio> buscarPorDescripcion(String descripcion);

    // 3️ Buscar por incluido (true / false)
    @Query("SELECT a FROM Accesorio a WHERE a.incluido = ?1")
    List<Accesorio> buscarPorIncluido(boolean incluido);
	
}
