package com.uisrael.proyectoapi.infraestructura.repositorios;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.uisrael.proyectoapi.infraestructura.persistencia.jpa.ClienteJpa;

public interface IClienteJpaRepositorio extends JpaRepository<ClienteJpa, Integer>{
	
	/*// 1️ 1: Clientes activos (por estado)
    @Query("SELECT c FROM ClienteJpa c WHERE c.estado = true")
    List<ClienteJpa> listarClientesActivos();


    // 2️ Buscar clientes por apellido (LIKE)
    @Query("SELECT c FROM ClienteJpa c WHERE c.apellido LIKE %:apellido%")
    List<ClienteJpa> buscarPorApellido(@Param("apellido") String apellido);


    // 3️ Buscar cliente por cédula (CI)
    @Query("SELECT c FROM ClienteJpa c WHERE c.correo = :correo AND c.estado = true")
    ClienteJpa buscarClienteActivoPorCorreo(@Param("correo") String correo);*/
}
