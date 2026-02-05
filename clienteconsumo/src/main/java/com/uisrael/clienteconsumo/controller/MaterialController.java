package com.uisrael.clienteconsumo.controller;

import java.util.List;		

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.uisrael.clienteconsumo.model.dto.request.MaterialRequestDTO;
import com.uisrael.clienteconsumo.model.dto.response.MaterialResponseDTO;

import com.uisrael.clienteconsumo.model.dto.response.ProveedorResponseDTO;
import com.uisrael.clienteconsumo.service.IMaterialServicio;
import com.uisrael.clienteconsumo.service.IProveedorServicio;

@Controller
@RequestMapping("/materiales") //url
public class MaterialController {
	
	@Autowired
	private IMaterialServicio materialServicio;
	
	@Autowired
	private IProveedorServicio proveedorServicio;
	
	@GetMapping
	public String listar(Model model) {
		List<MaterialResponseDTO> resultado= materialServicio.listarMaterial();
		model.addAttribute("listamaterial",resultado);
		return "/inventario/material/listarmaterial"; 
	}
	
	@GetMapping("/nuevo") //url
	public String crear(Model model) {
		List<ProveedorResponseDTO> resultado= proveedorServicio.listarProveedor(); //trae los datos del comno tipo cliente
		model.addAttribute("material", new MaterialRequestDTO()); //crea el objeto cliente y envia al html
		model.addAttribute("listarProveedor", resultado); //envia la lista de tipo al html
		return "inventario/material/nuevomaterial"; //ruta fisica de la pagina
	}
	
	@PostMapping("/guardar")
    public String guardarMaterial(@ModelAttribute("material") MaterialRequestDTO dto) {
		materialServicio.crearMaterial(dto);
        return "redirect:/materiales"; 
    }
}
