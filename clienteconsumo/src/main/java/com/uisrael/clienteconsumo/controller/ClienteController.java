package com.uisrael.clienteconsumo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;	
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.uisrael.clienteconsumo.model.dto.response.ClienteResponseDTO;
import com.uisrael.clienteconsumo.service.IClienteServicio;

@Controller
@RequestMapping("/clientes") //url
public class ClienteController {
	
	@Autowired
	private IClienteServicio clienteServicio;
	
	@GetMapping
	public String listar(Model model) {
		
		List<ClienteResponseDTO> resultado= clienteServicio.listarCliente();
		model.addAttribute("listacliente",resultado);
		return "/cliente/listarcliente"; 
	}
	
	@GetMapping("/nuevo")
    public String crear() {
        return "cliente/nuevocliente"; 
    }
}