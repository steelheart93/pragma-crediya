package com.crediya.autenticacion.infrastructure.controller.dto;

import java.time.LocalDate;

public record UsuarioDTO(
        String nombres,
        String apellidos,
        LocalDate fechaNacimiento,
        String direccion,
        String telefono,
        String correoElectronico,
        Double salarioBase
) {}
