package com.uisrael.clienteconsumo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;


	@Controller
	@RequestMapping("/listarordenes") // url
	public class OrdenController {


		    @GetMapping
		    public String listar() {
		        return "orden/listarorden"; // ruta fisica de la pagina
		    }

		    @GetMapping("/nuevo")
		    public String crear() {
		        return "orden/nuevaorden"; // ruta fisica de la pagina
		    }
		}
