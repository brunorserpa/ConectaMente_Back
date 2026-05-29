package org.example.conectamente.service;

import org.example.conectamente.dto.AgendamentoRequestDTO;
import org.example.conectamente.dto.AgendamentoResponseDTO;
import org.example.conectamente.enums.StatusAgendamento;
import org.example.conectamente.model.AgendamentoModel;
import org.example.conectamente.model.UsuarioModel;
import org.example.conectamente.repository.AgendamentoRepository;
import org.example.conectamente.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class AgendamentoService {

    @Autowired
    private AgendamentoRepository agendamentoRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    public AgendamentoResponseDTO agendar(AgendamentoRequestDTO dto) {
        LocalDateTime limiteMinimo = LocalDateTime.now().plusHours(24);
        //if (dto.dataHora().isBefore(limiteMinimo)) {
        //    throw new RuntimeException("Agendamentos devem ser feitos com no mínimo 24 horas de antecedência.");
        //}

        UsuarioModel psicologo = usuarioRepository.findById(dto.psicologoId())
                .orElseThrow(() -> new RuntimeException("Psicólogo não encontrado."));

        LocalDateTime inicio = dto.dataHora().minusMinutes(29);
        LocalDateTime fim = dto.dataHora().plusMinutes(29);

        var conflito = agendamentoRepository.buscarConflitoPsicologo(psicologo, inicio, fim, StatusAgendamento.CANCELADO);
        if (conflito.isPresent()) {
            throw new RuntimeException("O psicólogo já possui agendamento neste horário.");
        }

        UsuarioModel paciente = usuarioRepository.findById(dto.pacienteId())
                .orElseThrow(() -> new RuntimeException("Paciente não encontrado."));

        AgendamentoModel agendamento = new AgendamentoModel();
        agendamento.setPaciente(paciente);
        agendamento.setPsicologo(psicologo);
        agendamento.setDataHora(dto.dataHora());
        agendamento.setStatus(StatusAgendamento.PENDENTE);

        AgendamentoModel salvo = agendamentoRepository.save(agendamento);

        return new AgendamentoResponseDTO(salvo);
    }

    public AgendamentoResponseDTO confirmarAgendamento(Long id) {
        AgendamentoModel agendamento = agendamentoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Agendamento não encontrado."));

        if (agendamento.getStatus() != StatusAgendamento.PENDENTE) {
            throw new RuntimeException("Apenas agendamentos pendentes podem ser confirmados.");
        }

        agendamento.setStatus(StatusAgendamento.CONFIRMADO);

        String hashSeguro = UUID.randomUUID().toString();

        String linkSala = "https://meet.jit.si/ConectaMente_" + hashSeguro;

        agendamento.setLinkReuniao(linkSala);

        AgendamentoModel atualizado = agendamentoRepository.save(agendamento);

        return new AgendamentoResponseDTO(atualizado);
    }

    public AgendamentoResponseDTO cancelarAgendamento(Long id) {
        AgendamentoModel agendamento = agendamentoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Agendamento não encontrado."));

        if (agendamento.getStatus() == StatusAgendamento.CONCLUIDO) {
            throw new RuntimeException("Não é possível cancelar um agendamento que já foi concluído.");
        }

        agendamento.setStatus(StatusAgendamento.CANCELADO);

        AgendamentoModel atualizado = agendamentoRepository.save(agendamento);
        return new AgendamentoResponseDTO(atualizado);
    }

    public List<AgendamentoResponseDTO> listarTodos() {
        return agendamentoRepository.findAll().stream()
                .map(AgendamentoResponseDTO::new)
                .toList();
    }

    public List<AgendamentoResponseDTO> buscarPorPsicologo(Long psicologoId) {
        List<AgendamentoModel> agendamentos = agendamentoRepository.findByPsicologoId(psicologoId);

        return agendamentos.stream()
                .map(AgendamentoResponseDTO::new)
                .toList();
    }
}