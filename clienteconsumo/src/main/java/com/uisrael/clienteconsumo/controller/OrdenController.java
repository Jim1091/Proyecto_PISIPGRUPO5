package com.uisrael.clienteconsumo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.uisrael.clienteconsumo.model.dto.response.OrdenResponseDTO;
import com.uisrael.clienteconsumo.model.dto.response.PagoResponseDTO;
import com.uisrael.clienteconsumo.service.IOrdenServicio;
import com.uisrael.clienteconsumo.service.IPagoServicio;


	@Controller
	@RequestMapping("/ordenes")
	public class OrdenController {
		@Autowired
		private IOrdenServicio ordenServicio;

		    @GetMapping
		    public String listar(Model model) {
		    	List<OrdenResponseDTO> resultado = ordenServicio.listarOrden();
				model.addAttribute("listaorden", resultado);
		        return "orden/listarorden"; 
		    }

		    @GetMapping("/nuevo")
		    public String crear() {
		        return "orden/nuevaorden"; 
		    }
		}
