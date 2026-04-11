package org.example.conectamente.dto;

import org.example.conectamente.enums.TipoUsuario;

public record UsuarioRequestDTO(
        String nome,
        String email,
        String senha,
        TipoUsuario tipo
) {}
