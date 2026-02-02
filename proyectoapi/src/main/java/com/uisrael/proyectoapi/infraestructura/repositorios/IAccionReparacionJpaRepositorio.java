package com.uisrael.proyectoapi.infraestructura.repositorios;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.uisrael.proyectoapi.infraestructura.persistencia.jpa.AccionReparacionJpa;

public interface IAccionReparacionJpaRepositorio extends JpaRepository<AccionReparacionJpa, Integer> {
	
	/*// 1️ Listar acciones por técnico
    @Query("SELECT a FROM AccionReparacionJpa a WHERE a.tecnicoId = ?1")
    List<AccionReparacionJpa> buscarPorTecnico(int tecnicoId);

    // 2️ Listar acciones por orden
    @Query("SELECT a FROM AccionReparacionJpa a WHERE a.fkOrden.idOrden = ?1")
    List<AccionReparacionJpa> buscarPorOrden(int idOrden);

    // 3️ Listar acciones por rango de fechas
    @Query("SELECT a FROM AccionReparacionJpa a WHERE a.fechaAccion BETWEEN ?1 AND ?2")
    List<AccionReparacionJpa> buscarPorRangoFecha(
            LocalDateTime fechaInicio,
            LocalDateTime fechaFin
    );*/
	
}
