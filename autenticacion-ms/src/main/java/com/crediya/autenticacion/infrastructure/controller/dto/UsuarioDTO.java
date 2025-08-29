package com.crediya.autenticacion.infrastructure.controller.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDate;

public record UsuarioDTO(
        @NotBlank(message = "El nombre es obligatorio")
        String nombres,

        @NotBlank(message = "El apellido es obligatorio")
        String apellidos,

        @NotNull(message = "La fecha de nacimiento es obligatoria")
        LocalDate fechaNacimiento,

        @NotBlank(message = "La dirección es obligatoria")
        String direccion,

        @NotBlank(message = "El teléfono es obligatorio")
        String telefono,

        @Email(message = "El correo electrónico no es válido")
        @NotBlank(message = "El correo electrónico es obligatorio")
        String correoElectronico,

        @NotNull(message = "El salario base es obligatorio")
        @Positive(message = "El salario base debe ser positivo")
        Double salarioBase
) {}
