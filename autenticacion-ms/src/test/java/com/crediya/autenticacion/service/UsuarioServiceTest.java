package com.crediya.autenticacion.service;

import com.crediya.autenticacion.application.UsuarioService;
import com.crediya.autenticacion.domain.model.Usuario;
import com.crediya.autenticacion.domain.repository.UsuarioRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.time.LocalDate;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

class UsuarioServiceTest {

    @Mock
    private UsuarioRepository usuarioRepository;

    @InjectMocks
    private UsuarioService usuarioService;

    private Usuario usuario;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        usuario = new Usuario(
                "Juan",                // nombres
                "Pérez",                       // apellidos
                LocalDate.of(1990, 5, 20),     // fechaNacimiento
                "Calle 123",                   // direccion
                "3001234567",                  // telefono
                "juan@correo.com",             // correoElectronico
                2500.0                         // ingresos (Double, no double primitivo)
        );
    }

    @Test
    void crearUsuario_exitoso() {
        // cuando se busca el correo, no existe
        when(usuarioRepository.buscarPorCorreo("juan@correo.com")).thenReturn(Mono.empty());
        // cuando se guarda, retorna el usuario
        when(usuarioRepository.guardar(any(Usuario.class))).thenReturn(Mono.just(usuario));

        StepVerifier.create(usuarioService.crearUsuario(usuario))
                .expectNextMatches(u -> u.getCorreoElectronico().equals("juan@correo.com"))
                .verifyComplete();
    }

    @Test
    void crearUsuario_usuarioYaExiste() {
        // cuando se busca el correo, ya existe
        when(usuarioRepository.buscarPorCorreo("juan@correo.com")).thenReturn(Mono.just(usuario));

        StepVerifier.create(usuarioService.crearUsuario(usuario))
                .expectErrorMatches(throwable -> throwable instanceof IllegalArgumentException &&
                        throwable.getMessage().equals("El usuario ya existe con ese correo"))
                .verify();
    }

    @Test
    void listarUsuarios_exitoso() {
        when(usuarioRepository.listarTodos()).thenReturn(Flux.just(usuario));

        StepVerifier.create(usuarioService.listarUsuarios())
                .expectNextMatches(u -> u.getNombres().equals("Juan"))
                .verifyComplete();
    }
}
