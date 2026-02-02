package com.uisrael.proyectoapi.infraestructura.repositorios;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.uisrael.proyectoapi.infraestructura.persistencia.jpa.EstadoOrdenJpa;

public interface IEstadoOrdenJpaRepositorio extends JpaRepository<EstadoOrdenJpa, Integer> {

	/*// 1️ Buscar estado por nombre
    @Query("SELECT e FROM EstadoOrdenJpa e WHERE e.nombre = :nombre")
    EstadoOrdenJpa buscarPorNombre(@Param("nombre") String nombre);

    // 2️ Listar estados que tengan órdenes asociadas
    @Query("SELECT DISTINCT e FROM EstadoOrdenJpa e JOIN e.orden o")
    List<EstadoOrdenJpa> listarEstadosConOrdenes();

    // 3️ Buscar estado por ID mayor a un valor (consulta condicional)
    @Query("SELECT e FROM EstadoOrdenJpa e WHERE e.idEstado > :id")
    List<EstadoOrdenJpa> buscarEstadosMayoresA(@Param("id") int id);*/
	
}
