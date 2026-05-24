package org.example.conectamente.dto;

import org.example.conectamente.enums.TipoUsuario;
import org.example.conectamente.model.EspecialidadeModel;
import org.example.conectamente.model.UsuarioModel;
import java.math.BigDecimal;
import java.util.List;

public record UsuarioResponseDTO(
        Long id,
        String nome,
        String email,
        TipoUsuario tipo,
        String crp,
        String biografia,
        BigDecimal preco,
        List<String> especialidades
) {
    // Construtor que transforma a Model do banco no DTO de resposta
    public UsuarioResponseDTO(UsuarioModel model) {
        this(
                model.getId(),
                model.getNome(),
                model.getEmail(),
                model.getTipo(),
                model.getDadosPsicologo() != null ? model.getDadosPsicologo().getCrp() : null,
                model.getDadosPsicologo() != null ? model.getDadosPsicologo().getBiografia() : null,
                model.getDadosPsicologo() != null ? model.getDadosPsicologo().getPreco() : null,
                model.getDadosPsicologo() != null && model.getDadosPsicologo().getEspecialidades() != null
                        ? model.getDadosPsicologo().getEspecialidades().stream().map(EspecialidadeModel::getNome).toList()
                        : List.of()
        );
    }
}