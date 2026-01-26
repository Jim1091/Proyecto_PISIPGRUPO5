package com.uisrael.clienteconsumo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;


	@Controller
	@RequestMapping("/listarmateriales") // url
	public class MaterialController {


		    @GetMapping
		    public String listar() {
		        return "inventario/material/listarmaterial"; // ruta fisica de la pagina
		    }

		    @GetMapping("/nuevo")
		    public String crear() {
		        return "inventario/material/nuevomaterial"; // ruta fisica de la pagina
		    }
		}

