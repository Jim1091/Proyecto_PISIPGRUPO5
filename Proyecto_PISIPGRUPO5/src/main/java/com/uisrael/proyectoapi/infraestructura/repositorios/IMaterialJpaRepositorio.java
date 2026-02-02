package com.uisrael.proyectoapi.infraestructura.repositorios;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.uisrael.proyectoapi.infraestructura.persistencia.jpa.MaterialJpa;

public interface IMaterialJpaRepositorio extends JpaRepository<MaterialJpa, Integer>{

	/*// 1️ Buscar materiales activos
    @Query("SELECT m FROM MaterialJpa m WHERE m.estado = true")
    List<MaterialJpa> listarMaterialesActivos();

    // 2️ Buscar materiales con stock menor a un valor
    @Query("SELECT m FROM MaterialJpa m WHERE m.stock < :stock")
    List<MaterialJpa> buscarPorStockMenor(@Param("stock") int stock);

    // 3️ Buscar materiales con costo de venta mayor a un valor
    @Query("SELECT m FROM MaterialJpa m WHERE m.costoVenta > :costo")
    List<MaterialJpa> buscarPorCostoVentaMayor(@Param("costo") BigDecimal costo);*/
	
}
