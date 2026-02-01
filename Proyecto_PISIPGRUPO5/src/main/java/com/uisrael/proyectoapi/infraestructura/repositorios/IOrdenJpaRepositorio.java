package com.uisrael.proyectoapi.infraestructura.repositorios;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.uisrael.proyectoapi.infraestructura.persistencia.jpa.OrdenJpa;

public interface IOrdenJpaRepositorio extends JpaRepository<OrdenJpa, Integer>{

	/*// 1️ Buscar órdenes activas
    @Query("SELECT o FROM OrdenJpa o WHERE o.estado = true")
    List<OrdenJpa> listarOrdenesActivas();

    // 2️ Buscar órdenes pagadas
    @Query("SELECT o FROM OrdenJpa o WHERE o.pagado = true")
    List<OrdenJpa> listarOrdenesPagadas();

    // 3️ Buscar órdenes por cliente
    @Query("SELECT o FROM OrdenJpa o WHERE o.fkCliente.idCliente = :idCliente")
    List<OrdenJpa> buscarPorCliente(@Param("idCliente") int idCliente);*/
	
}
