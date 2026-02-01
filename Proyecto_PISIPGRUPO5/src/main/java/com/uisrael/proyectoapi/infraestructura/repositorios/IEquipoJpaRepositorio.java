package com.uisrael.proyectoapi.infraestructura.repositorios;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.uisrael.proyectoapi.infraestructura.persistencia.jpa.EquipoJpa;

public interface IEquipoJpaRepositorio extends JpaRepository<EquipoJpa, Integer> {

	/*// 1️ Buscar equipos por tipo
    @Query("SELECT e FROM EquipoJpa e WHERE e.tipo = :tipo")
    List<EquipoJpa> buscarPorTipo(@Param("tipo") String tipo);

    // 2️ Buscar equipos por marca
    @Query("SELECT e FROM EquipoJpa e WHERE e.marca = :marca")
    List<EquipoJpa> buscarPorMarca(@Param("marca") String marca);

    // 3️ Buscar equipos asociados a una orden específica
    @Query("SELECT e FROM EquipoJpa e WHERE e.fkOrden.idOrden = :idOrden")
    List<EquipoJpa> buscarPorOrden(@Param("idOrden") int idOrden);*/
	
}
