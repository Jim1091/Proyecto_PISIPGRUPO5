package com.uisrael.proyectoapi.infraestructura.repositorios;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.uisrael.proyectoapi.infraestructura.persistencia.jpa.EntregaJpa;

public interface IEntregaJpaRepositorio extends JpaRepository<EntregaJpa, Integer> {

	/*// 1️ Entregas realizadas por un usuario específico
    @Query("SELECT e FROM EntregaJpa e WHERE e.entregadoPor = :idUsuario")
    List<EntregaJpa> buscarPorEntregadoPor(@Param("idUsuario") int idUsuario);

    // 2️ Entregas dentro de un rango de fechas
    @Query("SELECT e FROM EntregaJpa e WHERE e.fechaEntrega BETWEEN :inicio AND :fin")
    List<EntregaJpa> buscarPorRangoFechas(
        @Param("inicio") LocalDateTime inicio,
        @Param("fin") LocalDateTime fin
    );

    // 3️ Entregas asociadas a una orden específica
    @Query("SELECT e FROM EntregaJpa e WHERE e.fkOrden.idOrden = :idOrden")
    List<EntregaJpa> buscarPorOrden(@Param("idOrden") int idOrden);*/
	
}
