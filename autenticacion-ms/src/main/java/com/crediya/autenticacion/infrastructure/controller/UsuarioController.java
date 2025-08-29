package com.crediya.autenticacion.infrastructure.controller;

import com.crediya.autenticacion.application.UsuarioService;
import com.crediya.autenticacion.domain.model.Usuario;
import com.crediya.autenticacion.infrastructure.controller.dto.UsuarioDTO;
import com.crediya.autenticacion.infrastructure.controller.mapper.UsuarioMapper;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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
    public Mono<ResponseEntity<UsuarioDTO>> crearUsuario(@Valid @RequestBody UsuarioDTO dto) {
        Usuario usuario = UsuarioMapper.toDomain(dto);

        return usuarioService.crearUsuario(usuario)
                .map(u -> ResponseEntity
                        .status(HttpStatus.CREATED)
                        .body(UsuarioMapper.toDTO(u)));
    }

    @GetMapping
    public Flux<UsuarioDTO> listarUsuarios() {
        return usuarioService.listarUsuarios()
                .map(UsuarioMapper::toDTO);
    }
}
