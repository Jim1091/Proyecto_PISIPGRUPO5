package com.uisrael.clienteconsumo.controller;

import java.util.List;	

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import com.uisrael.clienteconsumo.model.dto.request.ClienteRequestDTO;
import com.uisrael.clienteconsumo.model.dto.request.OrdenRequestDTO;
import com.uisrael.clienteconsumo.model.dto.request.UsuarioRequestDTO;
import com.uisrael.clienteconsumo.model.dto.response.ClienteResponseDTO;
import com.uisrael.clienteconsumo.model.dto.response.OrdenResponseDTO;
import com.uisrael.clienteconsumo.model.dto.response.UsuarioResponseDTO;
import com.uisrael.clienteconsumo.service.IClienteServicio;
import com.uisrael.clienteconsumo.service.IOrdenServicio;
import com.uisrael.clienteconsumo.service.IUsuarioServicio;

@Controller
@RequestMapping("/ordenes")
public class OrdenController {

  @Autowired
  private IOrdenServicio ordenServicio;

  @Autowired
  private IClienteServicio clienteServicio;

  @Autowired
  private IUsuarioServicio usuarioServicio;

  @GetMapping
  public String listar(Model model) {
    List<OrdenResponseDTO> resultado = ordenServicio.listarOrden();
    model.addAttribute("listaorden", resultado);
    return "orden/listarorden";
  }


	@GetMapping("/nuevo") 
	public String crear(Model model) {
		List<ClienteResponseDTO> resultadoCliente= clienteServicio.listarCliente(); 
		List<UsuarioResponseDTO> resultadoUsuario= usuarioServicio.listarUsuario(); 
		
		OrdenRequestDTO orden = new OrdenRequestDTO();
		orden.setFkCliente(new ClienteRequestDTO());
		orden.setFkUsuario(new UsuarioRequestDTO());
		
		model.addAttribute("orden",orden);
		model.addAttribute("listarCliente", resultadoCliente); 
		model.addAttribute("listarUsuario", resultadoUsuario); 
		return "/orden/nuevaorden"; 
	}
	
	
	@PostMapping("/guardar")
	public String guardarOrden(@ModelAttribute("orden") OrdenRequestDTO dto) {
				
	    // Validar antes de enviar
	    if (dto.getFkCliente() == null || dto.getFkCliente().getIdCliente() <= 0) {
	        return "redirect:/ordenes/nuevo?errorCliente";
	    }
	    if (dto.getFkUsuario() == null || dto.getFkUsuario().getIdUsuario() <= 0) {
	        return "redirect:/ordenes/nuevo?errorUsuario";
	    }
	    // Evitar errores si el backend lo exige
	    if (dto.getObservaciones() == null || dto.getObservaciones().isBlank()) {
	        dto.setObservaciones("Sin observaciones");
	    }
	    // 3) Enviar
	    ordenServicio.crearOrden(dto);
	    return "redirect:/ordenes";
	}
}