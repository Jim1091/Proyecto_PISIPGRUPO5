package com.uisrael.proyectoapi.infraestructura.repositorios;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.uisrael.proyectoapi.infraestructura.persistencia.jpa.PagoJpa;

public interface IPagoJpaRepositorio extends JpaRepository<PagoJpa, Integer> {

	/*// 1️ Buscar pagos por orden
    @Query("SELECT p FROM PagoJpa p WHERE p.fkOrden.idOrden = :idOrden")
    List<PagoJpa> buscarPorOrden(@Param("idOrden") int idOrden);

    // 2️ Buscar pagos por método de pago
    @Query("SELECT p FROM PagoJpa p WHERE p.metodoPago = :metodo")
    List<PagoJpa> buscarPorMetodo(@Param("metodo") String metodo);

    // 3️ Buscar pagos mayores a un monto
    @Query("SELECT p FROM PagoJpa p WHERE p.monto > :monto")
    List<PagoJpa> buscarPorMontoMayor(@Param("monto") BigDecimal monto);*/
	
}
