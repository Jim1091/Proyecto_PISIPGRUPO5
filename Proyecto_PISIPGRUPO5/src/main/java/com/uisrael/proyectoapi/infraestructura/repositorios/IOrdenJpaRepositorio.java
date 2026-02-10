package com.uisrael.proyectoapi.infraestructura.repositorios;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.uisrael.proyectoapi.infraestructura.persistencia.jpa.OrdenJpa;
import com.uisrael.proyectoapi.infraestructura.persistencia.jpa.projection.IOrdenDashboardProjection;

public interface IOrdenJpaRepositorio extends JpaRepository<OrdenJpa, Integer> {

  @Query(value = """
    SELECT
      o.id_orden        AS "idOrden",
      o.fecha_ingreso   AS "fechaIngreso",
      e.id_estado       AS "idEstado",
      e.nombre          AS "nombreEstado",
      o.estado          AS "estado"
    FROM public.orden o
    JOIN public.estados_orden e ON e.id_estado = o.fk_estado_orden
  """, nativeQuery = true)
  List<IOrdenDashboardProjection> dashboardOrdenes();
}
