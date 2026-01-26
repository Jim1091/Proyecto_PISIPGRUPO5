package com.uisrael.clienteconsumo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

	@Controller
	@RequestMapping("/listarproveedores") // url
	public class ProveedorController {


		    @GetMapping
		    public String listar() {
		        return "proveedor/listarproveedor"; // ruta fisica de la pagina
		    }

		    @GetMapping("/nuevo")
		    public String crear() {
		        return "proveedor/nuevoproveedor"; // ruta fisica de la pagina
		    }
		}
