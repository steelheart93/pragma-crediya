package com.crediya.autenticacion.controller;

import com.crediya.autenticacion.AutenticacionMsApplication;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.reactive.AutoConfigureWebTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.reactive.server.WebTestClient;

@SpringBootTest(classes = AutenticacionMsApplication.class, webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureWebTestClient
class UsuarioControllerTest {

    @Autowired
    private WebTestClient webTestClient;

    @Test
    void crearUsuario_endpointDebeRetornar201() {
        String jsonUsuario = """
        {
          "nombres": "Ana",
          "apellidos": "Gómez",
          "fechaNacimiento": "1995-08-20",
          "direccion": "Calle Falsa 123",
          "telefono": "3009876543",
          "correoElectronico": "ana@test.com",
          "ingresos": 1800.0
        }
        """;

        webTestClient.post()
                .uri("/usuarios")
                .bodyValue(jsonUsuario)
                .header("Content-Type", "application/json")
                .exchange()
                .expectStatus().isCreated()
                .expectBody()
                .jsonPath("$.nombres").isEqualTo("Ana")
                .jsonPath("$.correoElectronico").isEqualTo("ana@test.com");
    }
}
