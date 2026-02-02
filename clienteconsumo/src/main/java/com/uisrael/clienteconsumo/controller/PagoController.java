package com.uisrael.clienteconsumo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.uisrael.clienteconsumo.model.dto.response.PagoResponseDTO;
import com.uisrael.clienteconsumo.service.IPagoServicio;
	@Controller
	@RequestMapping("/pagos") 
	public class PagoController {
		@Autowired
		private IPagoServicio pagoServicio;

		    @GetMapping
		    public String listar(Model model) {
		    	List<PagoResponseDTO> resultado = pagoServicio.listarPago();
				model.addAttribute("listapago", resultado);
		        return "orden/listarpago"; 
		    }

		    @GetMapping("/nuevo")
		    public String crear() {
		    	 return "orden/nuevopago"; 
		    }
}
