package com.uisrael.clienteconsumo.controller;

import java.util.List;	

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.uisrael.clienteconsumo.model.dto.response.EquipoResponseDTO;
import com.uisrael.clienteconsumo.service.IEquipoServicio;

@Controller
@RequestMapping("/equipos") // url
public class EquipoController {

	@Autowired
	private IEquipoServicio equipoServicio;
	
	@GetMapping
	public String listar(Model model) {
		
		List<EquipoResponseDTO> resultado= equipoServicio.listarEquipo();
		model.addAttribute("listaequipo",resultado);
		return "/equipo/listarequipo"; 
	}
	
	@GetMapping("/nuevo")
    public String crear() {
        return "equipo/nuevoequipo"; 
    }
}
