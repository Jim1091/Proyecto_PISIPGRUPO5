package com.uisrael.clienteconsumo.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.uisrael.clienteconsumo.model.dto.response.ReparacionResponseDTO;
import com.uisrael.clienteconsumo.service.IReparacionServicio;
 
@Controller
@RequestMapping("/reparaciones")
public class ReparacionController {

    private final IReparacionServicio reparacionServicio;

    public ReparacionController(IReparacionServicio reparacionServicio) {
        this.reparacionServicio = reparacionServicio;
    }

    @GetMapping
    public String listar(Model model) {

        List<ReparacionResponseDTO> resultado =
                reparacionServicio.listarReparacion();

        model.addAttribute("listareparacion", resultado);

        return "orden/listarreparacion"; 
        
    }

    @GetMapping("/nuevo")
    public String nuevo() {
        return "orden/nuevareparacion";
    }
} 