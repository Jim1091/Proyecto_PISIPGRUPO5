package com.uisrael.proyectoapi.presentacion.controladores;

import java.util.List;	

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.uisrael.proyectoapi.infraestructura.persistencia.jpa.projection.IOrdenDashboardProjection;
import com.uisrael.proyectoapi.infraestructura.repositorios.IOrdenJpaRepositorio;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

  private final IOrdenJpaRepositorio ordenRepo;

  public DashboardController(IOrdenJpaRepositorio ordenRepo) {
    this.ordenRepo = ordenRepo;
  }

  @GetMapping("/orden")
  public List<OrdenDashboardResponseDTO> listarOrdenesDashboard() {
    return ordenRepo.dashboardOrdenes().stream().map(r -> {
      OrdenDashboardResponseDTO dto = new OrdenDashboardResponseDTO();
      dto.setIdOrden(r.getIdOrden() == null ? 0 : r.getIdOrden());
      dto.setFechaIngreso(r.getFechaIngreso());

      OrdenDashboardResponseDTO.EstadoOrdenDTO e = new OrdenDashboardResponseDTO.EstadoOrdenDTO();
      e.setIdEstado(r.getIdEstado() == null ? 0 : r.getIdEstado());
      e.setNombre(r.getNombreEstado() == null ? "" : r.getNombreEstado());

      dto.setFkEstadoOrden(e);
      return dto;
    }).toList();
  }

  public static class OrdenDashboardResponseDTO {
    private int idOrden;
    private java.time.LocalDateTime fechaIngreso;
    private EstadoOrdenDTO fkEstadoOrden;

    public int getIdOrden() { return idOrden; }
    public void setIdOrden(int idOrden) { this.idOrden = idOrden; }
    public java.time.LocalDateTime getFechaIngreso() { return fechaIngreso; }
    public void setFechaIngreso(java.time.LocalDateTime fechaIngreso) { this.fechaIngreso = fechaIngreso; }
    public EstadoOrdenDTO getFkEstadoOrden() { return fkEstadoOrden; }
    public void setFkEstadoOrden(EstadoOrdenDTO fkEstadoOrden) { this.fkEstadoOrden = fkEstadoOrden; }

    public static class EstadoOrdenDTO {
      private int idEstado;
      private String nombre;

      public int getIdEstado() { return idEstado; }
      public void setIdEstado(int idEstado) { this.idEstado = idEstado; }
      public String getNombre() { return nombre; }
      public void setNombre(String nombre) { this.nombre = nombre; }
    }
  }
}
