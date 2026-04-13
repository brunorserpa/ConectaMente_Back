package org.example.conectamente.dto;

import java.time.LocalDateTime;

public record AgendamentoRequestDTO(
        Long pacienteId,
        Long psicologoId,
        LocalDateTime dataHora
) {}