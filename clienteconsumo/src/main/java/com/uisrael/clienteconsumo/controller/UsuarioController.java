package com.uisrael.clienteconsumo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/listarusuarios") // url
public class UsuarioController {


 @GetMapping
 public String listar() {
 return "usuario/listarusuario"; // ruta fisica de la pagina
 }
	
 @GetMapping("/nuevo")
 public String crear() {
 return "usuario/nuevousuario"; // ruta fisica de la pagina
 }
}
