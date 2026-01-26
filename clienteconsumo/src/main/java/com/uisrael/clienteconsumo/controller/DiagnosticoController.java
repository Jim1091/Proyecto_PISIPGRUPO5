package com.uisrael.clienteconsumo.controller;

	import org.springframework.stereotype.Controller;
	import org.springframework.web.bind.annotation.GetMapping;
	import org.springframework.web.bind.annotation.RequestMapping;

	@Controller
	@RequestMapping("/listardiagnosticos") // url
	public class DiagnosticoController {


	 @GetMapping
	 public String listar() {
	 return "/orden/listardiagnostico"; // ruta fisica de la pagina
	 }
		
	 @GetMapping("/nuevo")
	 public String crear() {
	 return "orden/nuevodiagnostico"; // ruta fisica de la pagina
	 }
	}

