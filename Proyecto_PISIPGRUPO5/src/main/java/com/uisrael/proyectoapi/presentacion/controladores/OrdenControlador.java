package com.uisrael.proyectoapi.presentacion.controladores;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.uisrael.proyectoapi.aplicacion.casosuso.entradas.IOrdenCasoUso;
import com.uisrael.proyectoapi.infraestructura.persistencia.jpa.projection.IOrdenDashboardProjection;
import com.uisrael.proyectoapi.infraestructura.repositorios.IOrdenJpaRepositorio;
import com.uisrael.proyectoapi.presentacion.dto.request.OrdenRequestDTO;
import com.uisrael.proyectoapi.presentacion.dto.response.OrdenResponseDTO;
import com.uisrael.proyectoapi.presentacion.mapeadores.IOrdenDtoMapper;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/orden")
public class OrdenControlador {
	private final IOrdenCasoUso ordenCasoUso;
	private final IOrdenDtoMapper mapper;
	private final IOrdenJpaRepositorio ordenJpaRepositorio; // AGREGAR ESTA LÍNEA
	
	// ACTUALIZAR EL CONSTRUCTOR
	public OrdenControlador(IOrdenCasoUso ordenCasoUso, IOrdenDtoMapper mapper, 
	                        IOrdenJpaRepositorio ordenJpaRepositorio) {
		this.ordenCasoUso = ordenCasoUso;
		this.mapper = mapper;
		this.ordenJpaRepositorio = ordenJpaRepositorio; // AGREGAR
	}
	
	@GetMapping
	public List<OrdenResponseDTO> listar() {
		return ordenCasoUso.listarTodos().stream().map(mapper::toResponseDto).toList();
	}
	
	// AGREGAR ESTE NUEVO ENDPOINT
	@GetMapping("/dashboard")
	public List<IOrdenDashboardProjection> dashboardOrdenes() {
		return ordenJpaRepositorio.dashboardOrdenes();
	}
	
	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public OrdenResponseDTO crear(@Valid @RequestBody OrdenRequestDTO request) {
		return mapper.toResponseDto(ordenCasoUso.crear(mapper.toDomain(request)));
	}
}