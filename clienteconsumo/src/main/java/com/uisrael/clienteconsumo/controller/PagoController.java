package com.uisrael.clienteconsumo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
	@Controller
	@RequestMapping("/listarpagos") // url
	public class PagoController {


		    @GetMapping
		    public String listar() {
		        return "orden/listarpago"; // ruta fisica de la pagina
		    }

		    @GetMapping("/nuevo")
		    public String crear() {
		    	 return "orden/nuevopago";  // ruta fisica de la pagina
		    }
}
