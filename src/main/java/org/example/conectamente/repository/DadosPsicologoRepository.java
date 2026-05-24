package org.example.conectamente.repository;

import org.example.conectamente.model.DadosPsicologoModel;
import org.example.conectamente.model.UsuarioModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface DadosPsicologoRepository extends JpaRepository<DadosPsicologoModel, Long> {
    Optional<DadosPsicologoModel> findByUsuario(UsuarioModel usuario);

    Optional<DadosPsicologoModel> findByUsuarioId(Long usuarioId);
}