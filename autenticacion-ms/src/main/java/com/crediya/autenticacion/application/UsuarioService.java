package com.crediya.autenticacion.application;

import com.crediya.autenticacion.domain.model.Usuario;
import com.crediya.autenticacion.domain.repository.UsuarioRepository;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public Mono<Usuario> crearUsuario(Usuario usuario) {
        return usuarioRepository.buscarPorCorreo(usuario.getCorreoElectronico())
                .flatMap(existing -> Mono.<Usuario>error(new IllegalArgumentException("El usuario ya existe con ese correo")))
                .switchIfEmpty(Mono.defer(() -> usuarioRepository.guardar(usuario)));
    }

    public Flux<Usuario> listarUsuarios() {
        return usuarioRepository.listarTodos();
    }
}
