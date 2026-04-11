package org.example.conectamente.repository;

import org.example.conectamente.enums.TipoUsuario;
import org.example.conectamente.model.UsuarioModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UsuarioRepository extends JpaRepository<UsuarioModel, Long> {
    List<UsuarioModel> findByTipo(TipoUsuario tipo);
}
