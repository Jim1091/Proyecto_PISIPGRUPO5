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
		
		List<ClienteResponseDTO> resultado= clienteServicio.listarCliente(); //traer info de la BD utilizando el api
		model.addAttribute("listacliente",resultado); //addAttribute(nombre_del_objeto_para_html, objeto)
		return "/cliente/listarcliente"; //ruta fisica de la pagina
	}
	
	@GetMapping("/nuevo")
    public String crear() {
        return "cliente/nuevocliente"; // ruta fisica de la pagina
    }
}