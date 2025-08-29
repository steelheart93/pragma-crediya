package com.crediya.autenticacion.infrastructure.controller.mapper;

import com.crediya.autenticacion.domain.model.Usuario;
import com.crediya.autenticacion.infrastructure.controller.dto.UsuarioDTO;

public class UsuarioMapper {

    public static Usuario toDomain(UsuarioDTO dto) {
        return new Usuario(
                dto.nombres(),
                dto.apellidos(),
                dto.fechaNacimiento(),
                dto.direccion(),
                dto.telefono(),
                dto.correoElectronico(),
                dto.salarioBase()
        );
    }

    public static UsuarioDTO toDTO(Usuario usuario) {
        return new UsuarioDTO(
                usuario.getNombres(),
                usuario.getApellidos(),
                usuario.getFechaNacimiento(),
                usuario.getDireccion(),
                usuario.getTelefono(),
                usuario.getCorreoElectronico(),
                usuario.getSalarioBase()
        );
    }
}
