package com.crediya.autenticacion.infrastructure.adapter;

import com.crediya.autenticacion.domain.model.Usuario;
import com.crediya.autenticacion.domain.repository.UsuarioRepository;
import com.crediya.autenticacion.infrastructure.entity.UsuarioEntity;
import com.crediya.autenticacion.infrastructure.repository.ReactiveUsuarioRepository;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Component
public class UsuarioRepositoryAdapter implements UsuarioRepository {

    private final ReactiveUsuarioRepository reactiveUsuarioRepository;

    public UsuarioRepositoryAdapter(ReactiveUsuarioRepository reactiveUsuarioRepository) {
        this.reactiveUsuarioRepository = reactiveUsuarioRepository;
    }

    @Override
    public Mono<Usuario> guardar(Usuario usuario) {
        return reactiveUsuarioRepository.save(toEntity(usuario))
                .map(this::toDomain);
    }

    @Override
    public Mono<Usuario> buscarPorCorreo(String correoElectronico) {
        return reactiveUsuarioRepository.findByCorreoElectronico(correoElectronico)
                .map(this::toDomain);
    }

    @Override
    public Flux<Usuario> listarTodos() {
        return reactiveUsuarioRepository.findAll().map(this::toDomain);
    }

    // --- Mappers ---
    private UsuarioEntity toEntity(Usuario usuario) {
        UsuarioEntity entity = new UsuarioEntity();
        entity.setNombres(usuario.getNombres());
        entity.setApellidos(usuario.getApellidos());
        entity.setFechaNacimiento(usuario.getFechaNacimiento());
        entity.setDireccion(usuario.getDireccion());
        entity.setTelefono(usuario.getTelefono());
        entity.setCorreoElectronico(usuario.getCorreoElectronico());
        entity.setSalarioBase(usuario.getSalarioBase());
        return entity;
    }

    private Usuario toDomain(UsuarioEntity entity) {
        return new Usuario(
                entity.getNombres(),
                entity.getApellidos(),
                entity.getFechaNacimiento(),
                entity.getDireccion(),
                entity.getTelefono(),
                entity.getCorreoElectronico(),
                entity.getSalarioBase()
        );
    }
}
