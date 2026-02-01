package com.uisrael.proyectoapi.infraestructura.repositorios;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.uisrael.proyectoapi.infraestructura.persistencia.jpa.UsuarioJpa;

public interface IUsuarioJpaRepositorio extends JpaRepository<UsuarioJpa, Integer>{

	/*// 1️ Listar usuarios activos
    @Query("SELECT u FROM UsuarioJpa u WHERE u.estado = true")
    List<UsuarioJpa> listarUsuariosActivos();

    // 2️ Buscar usuarios por rol
    @Query("SELECT u FROM UsuarioJpa u WHERE u.rol = :rol")
    List<UsuarioJpa> buscarPorRol(@Param("rol") String rol);

    // 3️ Buscar usuario por nombre de usuario
    @Query("SELECT u FROM UsuarioJpa u WHERE u.usuario = :usuario")
    UsuarioJpa buscarPorUsuario(@Param("usuario") String usuario);*/
	
}
