package com.uisrael.clienteconsumo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.uisrael.clienteconsumo.model.dto.response.ProveedorResponseDTO;
import com.uisrael.clienteconsumo.service.IProveedorServicio;

@Controller
@RequestMapping("/proveedores") // 
public class ProveedorController {
	
	@Autowired
	private IProveedorServicio proveedorServicio;
	
	@GetMapping
	public String listar(Model model) {
		
		List<ProveedorResponseDTO> resultado = proveedorServicio.listarProveedor();
		model.addAttribute("listaproveedor", resultado);
		return "/proveedor/listarproveedor";
	}
	
	@GetMapping("/nuevo")
    public String crear() {
        return "proveedor/nuevoproveedor";
    }
}