package org.example.conectamente.dto;

import org.example.conectamente.enums.TipoUsuario;
import org.example.conectamente.model.UsuarioModel;

public record UsuarioResponseDTO(Long id, String nome, String email, TipoUsuario tipo) {
    public UsuarioResponseDTO(UsuarioModel model) {
        this
                (
                        model.getId(),
                        model.getNome(),
                        model.getEmail(),
                        model.getTipo());
    }
}
