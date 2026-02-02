package com.uisrael.proyectoapi.infraestructura.repositorios;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.uisrael.proyectoapi.infraestructura.persistencia.jpa.OrdenInternaJpa;

public interface IOrdenInternaJpaRepositorio extends JpaRepository<OrdenInternaJpa, Integer> {

	/*// 1️ Buscar órdenes internas por técnico
    @Query("SELECT o FROM OrdenInternaJpa o WHERE o.tecnicoId = :tecnicoId")
    List<OrdenInternaJpa> buscarPorTecnico(@Param("tecnicoId") int tecnicoId);

    // 2️ Buscar órdenes internas por estado
    @Query("SELECT o FROM OrdenInternaJpa o WHERE o.estadoId = :estadoId")
    List<OrdenInternaJpa> buscarPorEstado(@Param("estadoId") int estadoId);

    // 3️ Buscar órdenes internas asociadas a una orden
    @Query("SELECT o FROM OrdenInternaJpa o WHERE o.fkOrden.idOrden = :idOrden")
    List<OrdenInternaJpa> buscarPorOrden(@Param("idOrden") int idOrden);*/
	
}
