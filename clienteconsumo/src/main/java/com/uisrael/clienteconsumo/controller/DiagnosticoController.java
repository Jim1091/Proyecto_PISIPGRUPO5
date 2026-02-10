package com.uisrael.clienteconsumo.controller;

	import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
	import org.springframework.web.bind.annotation.RequestMapping;

import com.uisrael.clienteconsumo.model.dto.response.DiagnosticoResponseDTO;
import com.uisrael.clienteconsumo.service.IDiagnosticoServicio;

	@Controller
	@RequestMapping("/diagnosticos") // 
	public class DiagnosticoController {
		   @Autowired
		    private IDiagnosticoServicio diagnosticoServicio;

	 @GetMapping
	 public String listar(Model model) {
		 List<DiagnosticoResponseDTO> resultado = diagnosticoServicio.listarDiagnostico();
	        model.addAttribute("listadiagnostico", resultado);
	 return "orden/listardiagnostico"; 
	 }
		
	 @GetMapping("/nuevo")
	 public String crear() {
	 return "orden/nuevodiagnostico"; 
	 }
	}

