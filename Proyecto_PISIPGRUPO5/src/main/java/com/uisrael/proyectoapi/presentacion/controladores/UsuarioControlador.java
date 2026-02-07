package com.uisrael.proyectoapi.presentacion.controladores;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.uisrael.proyectoapi.aplicacion.casosuso.entradas.IUsuarioCasoUso;
import com.uisrael.proyectoapi.dominio.entidades.Usuario;
import com.uisrael.proyectoapi.presentacion.dto.request.UsuarioRequestDTO;
import com.uisrael.proyectoapi.presentacion.dto.response.UsuarioResponseDTO;
import com.uisrael.proyectoapi.presentacion.mapeadores.IUsuarioDtoMapper;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/usuario")
public class UsuarioControlador {

    private final IUsuarioCasoUso usuarioCasoUso;
    private final IUsuarioDtoMapper mapper;

    public UsuarioControlador(IUsuarioCasoUso usuarioCasoUso, IUsuarioDtoMapper mapper) {
        this.usuarioCasoUso = usuarioCasoUso;
        this.mapper = mapper;
    }

    // ✅ LISTAR
    @GetMapping
    public List<UsuarioResponseDTO> listar() {
        return usuarioCasoUso.listarTodos()
                .stream()
                .map(mapper::toResponseDto)
                .toList();
    }

    // ✅ BUSCAR POR ID
    @GetMapping("/{id}")
    public UsuarioResponseDTO buscarPorId(@PathVariable int id) {
        Usuario u = usuarioCasoUso.buscarPorId(id);
        return mapper.toResponseDto(u);
    }

    // ✅ CREAR
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UsuarioResponseDTO crear(@Valid @RequestBody UsuarioRequestDTO request) {
        Usuario dom = mapper.toDomain(request); // password viene en dom.passwordHash (texto plano)
        Usuario guardado = usuarioCasoUso.guardar(dom); // aquí se aplica bcrypt si hace falta
        return mapper.toResponseDto(guardado);
    }

    // ✅ ACTUALIZAR (EDITAR)
    @PutMapping("/{id}")
    public UsuarioResponseDTO actualizar(@PathVariable int id, @Valid @RequestBody UsuarioRequestDTO request) {

        // construimos usuario con el id que viene por URL, porque tu entidad es inmutable
        Usuario domSinId = mapper.toDomain(request);

        Usuario domConId = new Usuario(
                id,
                domSinId.getUsuario(),
                domSinId.getNombre(),
                domSinId.getApellido(),
                domSinId.getRol(),
                domSinId.getTelefono(),
                domSinId.getCorreo(),
                domSinId.getCreadoEn(),
                domSinId.isEstado(),
                domSinId.getPasswordHash()
        );

        Usuario actualizado = usuarioCasoUso.guardar(domConId);
        return mapper.toResponseDto(actualizado);
    }

    // ✅ ELIMINAR
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable int id) {
        usuarioCasoUso.eliminar(id);
    }
}
