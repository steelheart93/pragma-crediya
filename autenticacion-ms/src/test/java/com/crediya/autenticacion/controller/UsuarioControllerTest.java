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
        String requestJson = """
            {
              "nombres": "Ana",
              "apellidos": "Gómez",
              "fechaNacimiento": "1990-05-10",
              "direccion": "Calle 123",
              "telefono": "3001234567",
              "correoElectronico": "ana@test.com",
              "salarioBase": 2500000
            }
            """;

        webTestClient.post()
                .uri("/usuarios")
                .header("Content-Type", "application/json")
                .bodyValue(requestJson)
                .exchange()
                .expectStatus().isCreated()
                .expectBody()
                .jsonPath("$.nombres").isEqualTo("Ana")
                .jsonPath("$.correoElectronico").isEqualTo("ana@test.com");
    }
}
