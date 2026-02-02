package com.uisrael.clienteconsumo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.uisrael.clienteconsumo.model.dto.response.EntregaResponseDTO;
import com.uisrael.clienteconsumo.service.IEntregaServicio;

@Controller
@RequestMapping("/entregas")
public class EntregaController {

    @Autowired
    private IEntregaServicio entregaServicio;

    @GetMapping
    public String listar(Model model) {

        List<EntregaResponseDTO> resultado = entregaServicio.listarEntrega();
        model.addAttribute("listaentrega", resultado);

        return "/Orden/listarentrega";
    }

    @GetMapping("/nuevo")
    public String crear() {
        return "Orden/nuevaentrega";
    }
}
