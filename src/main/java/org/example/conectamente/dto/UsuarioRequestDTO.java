package org.example.conectamente.dto;

import org.example.conectamente.enums.TipoUsuario;

import java.math.BigDecimal;
import java.util.List;

public record UsuarioRequestDTO(
        String nome,
        String email,
        String senha,
        TipoUsuario tipo,
        String crp,
        String biografia,
        BigDecimal preco,
        List<Long> especialidadesIds
) {}
