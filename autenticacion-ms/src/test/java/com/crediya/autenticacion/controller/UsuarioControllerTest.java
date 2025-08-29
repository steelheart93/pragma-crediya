package com.crediya.autenticacion.controller;

import com.crediya.autenticacion.AutenticacionMsApplication;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.reactive.AutoConfigureWebTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.reactive.server.WebTestClient;

@SpringBootTest(classes = AutenticacionMsApplication.class,
        webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureWebTestClient
class UsuarioControllerTest {

    @Autowired
    private WebTestClient webTestClient;

    @Test
    void crearUsuario_endpointDebeRetornar201() {
        // Generar correo único
        String emailUnico = "ana" + System.currentTimeMillis() + "@test.com";

        String usuarioJson = """
            {
              "nombres": "Ana",
              "apellidos": "Gómez",
              "fechaNacimiento": "1995-05-20",
              "direccion": "Calle 123",
              "telefono": "123456789",
              "correoElectronico": "%s",
              "salarioBase": 1200000
            }
            """.formatted(emailUnico);

        webTestClient.post()
                .uri("/usuarios")
                .bodyValue(usuarioJson)
                .header("Content-Type", "application/json")
                .exchange()
                .expectStatus().isCreated()
                .expectBody()
                .jsonPath("$.correoElectronico").isEqualTo(emailUnico)
                .jsonPath("$.nombres").isEqualTo("Ana");
    }
}
