package com.uisrael.proyectoapi.infraestructura.repositorios;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.uisrael.proyectoapi.infraestructura.persistencia.jpa.OrdenMaterialJpa;

public interface IOrdenMaterialJpaRepositorio extends JpaRepository<OrdenMaterialJpa, Integer> {
	
	/*// 1️ Buscar materiales usados en una orden
    @Query("SELECT om FROM OrdenMaterialJpa om WHERE om.fkOrden.idOrden = :idOrden")
    List<OrdenMaterialJpa> buscarPorOrden(@Param("idOrden") int idOrden);

    // 2️ Buscar por material específico
    @Query("SELECT om FROM OrdenMaterialJpa om WHERE om.fkMaterial.idMaterial = :idMaterial")
    List<OrdenMaterialJpa> buscarPorMaterial(@Param("idMaterial") int idMaterial);

    // 3️ Buscar registros con precio mayor a un valor
    @Query("SELECT om FROM OrdenMaterialJpa om WHERE om.precioUnitario > :precio")
    List<OrdenMaterialJpa> buscarPorPrecioMayor(@Param("precio") BigDecimal precio);*/
	
}
