package com.uisrael.clienteconsumo.controller;

import java.util.List;	

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.uisrael.clienteconsumo.model.dto.response.MaterialResponseDTO;
import com.uisrael.clienteconsumo.service.IMaterialServicio;

@Controller
@RequestMapping("/materiales") //url
public class MaterialController {
	
	@Autowired
	private IMaterialServicio materialServicio;
	
	@GetMapping
	public String listar(Model model) {
		
		List<MaterialResponseDTO> resultado= materialServicio.listarMaterial();
		model.addAttribute("listamaterial",resultado);
		return "/inventario/material/listarmaterial"; 
	}
	
	@GetMapping("/nuevo")
    public String crear() {
        return "/inventario/material/nuevomaterial"; 
    }
}
