package com.crediya.autenticacion.infrastructure.controller;

import com.crediya.autenticacion.domain.model.Usuario;
import com.crediya.autenticacion.application.UsuarioService;
import com.crediya.autenticacion.infrastructure.controller.dto.UsuarioDTO;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @PostMapping
    public Mono<UsuarioDTO> crearUsuario(@Valid @RequestBody UsuarioDTO dto) {
        Usuario usuario = new Usuario(
                dto.nombres(),
                dto.apellidos(),
                dto.fechaNacimiento(),
                dto.direccion(),
                dto.telefono(),
                dto.correoElectronico(),
                dto.salarioBase()
        );

        return usuarioService.crearUsuario(usuario)
                .map(u -> new UsuarioDTO(
                        u.getNombres(),
                        u.getApellidos(),
                        u.getFechaNacimiento(),
                        u.getDireccion(),
                        u.getTelefono(),
                        u.getCorreoElectronico(),
                        u.getSalarioBase()
                ));
    }

    @GetMapping
    public Flux<UsuarioDTO> listarUsuarios() {
        return usuarioService.listarUsuarios()
                .map(u -> new UsuarioDTO(
                        u.getNombres(),
                        u.getApellidos(),
                        u.getFechaNacimiento(),
                        u.getDireccion(),
                        u.getTelefono(),
                        u.getCorreoElectronico(),
                        u.getSalarioBase()
                ));
    }
}