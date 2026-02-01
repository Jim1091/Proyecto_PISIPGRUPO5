package com.uisrael.clienteconsumo.controller;	

import java.util.List;	

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.uisrael.clienteconsumo.model.dto.response.UsuarioResponseDTO;
import com.uisrael.clienteconsumo.service.IUsuarioServicio;

@Controller
@RequestMapping("/usuarios")
public class UsuarioController {
	@Autowired
	private IUsuarioServicio usuarioServicio;

	@GetMapping
	public String listar(Model model) {
		List<UsuarioResponseDTO> resultado = usuarioServicio.listarUsuario();
		model.addAttribute("listausuario", resultado);
		return "/usuario/listarusuario";
	}

	@GetMapping("/nuevo")
	public String crear() {
		return "usuario/nuevousuario";
	}
}
