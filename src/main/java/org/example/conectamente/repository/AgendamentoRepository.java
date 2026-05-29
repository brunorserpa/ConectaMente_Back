package org.example.conectamente.repository;

import org.example.conectamente.enums.StatusAgendamento;
import org.example.conectamente.model.AgendamentoModel;
import org.example.conectamente.model.UsuarioModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface AgendamentoRepository extends JpaRepository<AgendamentoModel, Long> {
    @Query("SELECT a FROM AgendamentoModel a WHERE a.psicologo = :psicologo " +
            "AND a.dataHora > :inicio AND a.dataHora < :fim " +
            "AND a.status <> :statusCancelado")
    Optional<AgendamentoModel> buscarConflitoPsicologo(
            @Param("psicologo") UsuarioModel psicologo,
            @Param("inicio") LocalDateTime inicio,
            @Param("fim") LocalDateTime fim,
            @Param("statusCancelado") StatusAgendamento statusCancelado);


    List<AgendamentoModel> findByPsicologoId(Long psicologoId);

    //List<AgendamentoModel> findByStatusAndDataHoraBefore(StatusAgendamento status, LocalDateTime dataHora);
}

