package com.uisrael.proyectoapi.infraestructura.repositorios;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.uisrael.proyectoapi.infraestructura.persistencia.jpa.ProveedorJpa;

public interface IProveedorJpaRepositorio extends JpaRepository<ProveedorJpa, Integer>{
	
	/*// 1️ Listar proveedores activos
    @Query("SELECT p FROM ProveedorJpa p WHERE p.estado = true")
    List<ProveedorJpa> listarProveedoresActivos();

    // 2️ Buscar proveedor por nombre
    @Query("SELECT p FROM ProveedorJpa p WHERE p.proveedor LIKE %:nombre%")
    List<ProveedorJpa> buscarPorNombre(String nombre);

    // 3️ Listar proveedores con materiales registrados
    @Query("SELECT DISTINCT p FROM ProveedorJpa p JOIN p.material m")
    List<ProveedorJpa> listarProveedoresConMateriales();*/
	
}