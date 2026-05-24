package org.example.conectamente.dto;

import org.example.conectamente.enums.StatusAgendamento;
import org.example.conectamente.model.AgendamentoModel;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record AgendamentoResponseDTO(
        Long id,
        LocalDateTime dataHora,
        StatusAgendamento status,
        Long idPaciente,
        String nomePaciente,
        Long idPsicologo,
        String nomePsicologo,
        BigDecimal precoConsultas,
        String linkReuniao
) {
    public AgendamentoResponseDTO(AgendamentoModel model) {
        this(
                model.getId(),
                model.getDataHora(),
                model.getStatus(),
                model.getPaciente().getId(),
                model.getPaciente().getNome(),
                model.getPsicologo().getId(),
                model.getPsicologo().getNome(),
                model.getPsicologo().getDadosPsicologo() != null ? model.getPsicologo().getDadosPsicologo().getPreco() : BigDecimal.ZERO,
                model.getLinkReuniao()
        );
    }
}