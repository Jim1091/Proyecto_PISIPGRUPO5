package com.uisrael.clienteconsumo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;	
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.uisrael.clienteconsumo.model.dto.request.ClienteRequestDTO;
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
    public String nuevo(@RequestParam(value = "returnTo", required = false) String returnTo,Model model) {
        model.addAttribute("cliente", new ClienteRequestDTO());
        model.addAttribute("returnTo", returnTo);
        return "/cliente/nuevocliente";
    }
	
	@GetMapping("/editar")
	public String editar(int idCliente, Model model) {
	    ClienteResponseDTO cliente = null;
	    for (ClienteResponseDTO editarCliente : clienteServicio.listarCliente()) {
	        if (editarCliente.getIdCliente() == idCliente) {
	            cliente = editarCliente;
	            break;
	        }
	    }
	    if (cliente == null) {
	        return "redirect:/clientes";
	    }
	    model.addAttribute("cliente", cliente);
	    return "/cliente/nuevocliente";
	}
	
	
	@PostMapping("/guardar")
    public String guardarCliente(@ModelAttribute("cliente") ClienteRequestDTO dto,@RequestParam(required=false)String returnTo) {
		clienteServicio.crearCliente(dto);
		 if (returnTo != null && !returnTo.isBlank()) {
		        return "redirect:" + returnTo;
		    }
        return "redirect:/clientes"; 
    }
	
	@GetMapping("/eliminar")
	public String eliminar(int idCliente) {
	    clienteServicio.eliminarCliente(idCliente);
	    return "redirect:/clientes";
	}
	
}