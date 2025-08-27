package com.crediya.autenticacion.domain.model;

import java.time.LocalDate;
import java.util.Objects;

/**
 * Entidad de dominio que representa un Usuario dentro del sistema.
 * Esta clase no debe tener anotaciones de infraestructura (@Entity, @Table, etc.),
 * porque estamos trabajando bajo arquitectura hexagonal.
 */
public class Usuario {

    private final String nombres;
    private final String apellidos;
    private final LocalDate fechaNacimiento;
    private final String direccion;
    private final String telefono;
    private final String correoElectronico;
    private final Double salarioBase;

    // Constructor con validaciones
    public Usuario(String nombres, String apellidos, LocalDate fechaNacimiento,
                   String direccion, String telefono, String correoElectronico, Double salarioBase) {

        if (nombres == null || nombres.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede ser nulo o vacío");
        }
        if (apellidos == null || apellidos.isBlank()) {
            throw new IllegalArgumentException("El apellido no puede ser nulo o vacío");
        }
        if (correoElectronico == null || correoElectronico.isBlank()) {
            throw new IllegalArgumentException("El correo electrónico no puede ser nulo o vacío");
        }
        if (salarioBase == null || salarioBase < 0 || salarioBase > 15_000_000) {
            throw new IllegalArgumentException("El salario base debe estar entre 0 y 15,000,000");
        }

        this.nombres = nombres;
        this.apellidos = apellidos;
        this.fechaNacimiento = fechaNacimiento;
        this.direccion = direccion;
        this.telefono = telefono;
        this.correoElectronico = correoElectronico;
        this.salarioBase = salarioBase;
    }

    // Getters (solo lectura, inmutabilidad)
    public String getNombres() { return nombres; }
    public String getApellidos() { return apellidos; }
    public LocalDate getFechaNacimiento() { return fechaNacimiento; }
    public String getDireccion() { return direccion; }
    public String getTelefono() { return telefono; }
    public String getCorreoElectronico() { return correoElectronico; }
    public Double getSalarioBase() { return salarioBase; }

    // equals y hashCode (importantes si se usan en colecciones o comparaciones)
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Usuario usuario)) return false;
        return Objects.equals(correoElectronico, usuario.correoElectronico);
    }

    @Override
    public int hashCode() {
        return Objects.hash(correoElectronico);
    }

    @Override
    public String toString() {
        return "Usuario{" +
                "nombres='" + nombres + '\'' +
                ", apellidos='" + apellidos + '\'' +
                ", correoElectronico='" + correoElectronico + '\'' +
                ", salarioBase=" + salarioBase +
                '}';
    }
}
