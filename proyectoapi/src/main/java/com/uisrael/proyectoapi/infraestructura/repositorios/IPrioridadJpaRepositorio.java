package com.uisrael.proyectoapi.infraestructura.repositorios;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.uisrael.proyectoapi.infraestructura.persistencia.jpa.PrioridadJpa;

public interface IPrioridadJpaRepositorio extends JpaRepository<PrioridadJpa, Integer> {

	/*// 1️ Buscar prioridad por nombre
    @Query("SELECT p FROM PrioridadJpa p WHERE p.nombre = :nombre")
    PrioridadJpa buscarPorNombre(@Param("nombre") String nombre);

    // 2️ Listar prioridades usadas en órdenes
    @Query("SELECT DISTINCT p FROM PrioridadJpa p JOIN p.orden o")
    List<PrioridadJpa> listarPrioridadesConOrdenes();

    // 3️ Buscar prioridades con órdenes activas
    @Query("SELECT DISTINCT p FROM PrioridadJpa p JOIN p.orden o WHERE o.estado = true")
    List<PrioridadJpa> listarPrioridadesOrdenesActivas();*/
	
}
