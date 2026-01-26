package com.uisrael.clienteconsumo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
@Controller
@RequestMapping("/listarequipos") // url
public class EquipoController {


	    @GetMapping
	    public String listar() {
	        return "equipo/listarequipo"; // ruta fisica de la pagina
	    }

	    @GetMapping("/nuevo")
	    public String crear() {
	        return "equipo/nuevoequipo"; // ruta fisica de la pagina
	    }
	}

