package com.crediya.autenticacion.infrastructure.repository;

import com.crediya.autenticacion.infrastructure.entity.UsuarioEntity;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Mono;

public interface ReactiveUsuarioRepository extends ReactiveCrudRepository<UsuarioEntity, Long> {
    Mono<UsuarioEntity> findByCorreoElectronico(String correoElectronico);
}
