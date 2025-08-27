package com.crediya.autenticacion.domain.repository;

import com.crediya.autenticacion.domain.model.Usuario;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Puerto de salida (Outbound Port) para persistencia de usuarios.
 * La infraestructura (adaptador a Postgres, por ejemplo) implementará esta interfaz.
 */
public interface UsuarioRepository {

    Mono<Usuario> guardar(Usuario usuario);

    Mono<Usuario> buscarPorCorreo(String correoElectronico);

    Flux<Usuario> listarTodos();
}
