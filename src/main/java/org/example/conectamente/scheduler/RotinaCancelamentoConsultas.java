package org.example.conectamente.scheduler;

import org.example.conectamente.enums.StatusAgendamento;
import org.example.conectamente.model.AgendamentoModel;
import org.example.conectamente.repository.AgendamentoRepository; // Ajuste o import para o seu repositório
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
/*
@Component
public class RotinaCancelamentoConsultas {

    @Autowired
    private AgendamentoRepository agendamentoRepository;

    // Roda de hora em hora (Sempre no minuto 0 de cada hora)
    @Scheduled(cron = "0 0 * * * *")
    @Transactional
    public void cancelarConsultasNaoConfirmadas() {
        // Calcula a linha de corte: o momento atual mais 24 horas
        LocalDateTime limite24h = LocalDateTime.now().plusHours(24);

        // Busca agendamentos PENDENTES que acontecem ANTES do limite das próximas 24h
        // Nota: Certifique-se de ter esse método declarado na sua AgendamentoRepository
        List<AgendamentoModel> pendentesCriticas = agendamentoRepository
                .findByStatusAndDataHoraBefore(StatusAgendamento.PENDENTE, limite24h);

        for (AgendamentoModel agendamento : pendentesCriticas) {
            agendamento.setStatus(StatusAgendamento.CANCELADO);
            agendamentoRepository.save(agendamento);
        }

        if (!pendentesCriticas.isEmpty()) {
            System.out.println("LOG CONECTAMENTE: " + pendentesCriticas.size() + " consultas pendentes foram canceladas automaticamente (limite de 24h excedido).");
        }
    }
}
*/