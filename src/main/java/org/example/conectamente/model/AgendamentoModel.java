package org.example.conectamente.model;

import jakarta.persistence.*;
import lombok.Data;
import org.example.conectamente.enums.StatusAgendamento;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "agendamentos")
@Data
public class AgendamentoModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "paciente_id", nullable = false)
    private UsuarioModel paciente;

    @ManyToOne
    @JoinColumn(name = "psicologo_id", nullable = false)
    private UsuarioModel psicologo;

    @Column(nullable = false)
    private LocalDateTime dataHora;

    @Column(name = "data_criacao", updatable = false)
    @CreationTimestamp
    private LocalDateTime dataCriacao;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatusAgendamento status;

    @Column(name = "link_reuniao")
    private String linkReuniao;
}