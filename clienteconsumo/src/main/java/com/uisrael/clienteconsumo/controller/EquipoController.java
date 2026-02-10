package com.uisrael.clienteconsumo.controller;

import java.util.List;	

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.uisrael.clienteconsumo.model.dto.request.EquipoRequestDTO;
import com.uisrael.clienteconsumo.model.dto.response.EquipoResponseDTO;
import com.uisrael.clienteconsumo.model.dto.response.OrdenResponseDTO;
import com.uisrael.clienteconsumo.service.IEquipoServicio;
import com.uisrael.clienteconsumo.service.IOrdenServicio;

@Controller
@RequestMapping("/equipos") // url
public class EquipoController {

	@Autowired
	private IEquipoServicio equipoServicio;
	
	@Autowired
	private IOrdenServicio ordenServicio;
	
	@GetMapping
	public String listar(Model model) {
		List<EquipoResponseDTO> resultado= equipoServicio.listarEquipo();
		model.addAttribute("listaequipo",resultado);
		return "equipo/listarequipo"; 
	}
	
	@GetMapping("/nuevo") //url
	public String crear(Model model) {
		List<OrdenResponseDTO> resultado= ordenServicio.listarOrden(); //trae los datos del comno tipo cliente
		model.addAttribute("equipo", new EquipoRequestDTO()); //crea el objeto cliente y envia al html
		model.addAttribute("listarOrden", resultado); //envia la lista de tipo al html
		return "/equipo/nuevoequipo"; //ruta fisica de la pagina
	}
	
	@PostMapping ("guardar")
	public String guardarEquipo(@ModelAttribute("equipo") EquipoRequestDTO dto) {
		equipoServicio.crearEquipo(dto);
		return "redirect:/equipos";
	}
}
