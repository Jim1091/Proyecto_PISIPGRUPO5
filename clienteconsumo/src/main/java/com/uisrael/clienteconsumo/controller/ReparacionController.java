	package com.uisrael.clienteconsumo.controller;

	import org.springframework.stereotype.Controller;
	import org.springframework.web.bind.annotation.GetMapping;
	import org.springframework.web.bind.annotation.RequestMapping;


		@Controller
		@RequestMapping("/listarreparaciones") // url
		public class ReparacionController {


			    @GetMapping
			    public String listar() {
			        return "orden/listarreparacion"; // ruta fisica de la pagina
			    }

			    @GetMapping("/nuevo")
			    public String crear() {
			        return "orden/nuevareparacion"; // ruta fisica de la pagina
			    }
			}

