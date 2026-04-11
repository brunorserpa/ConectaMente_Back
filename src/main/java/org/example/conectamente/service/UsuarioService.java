package org.example.conectamente.service;

import org.example.conectamente.dto.UsuarioRequestDTO;
import org.example.conectamente.dto.UsuarioResponseDTO;
import org.example.conectamente.enums.TipoUsuario;
import org.example.conectamente.model.UsuarioModel;
import org.example.conectamente.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    public UsuarioModel cadastrarUsuario(UsuarioRequestDTO dto) {
        UsuarioModel usuarioModel = new UsuarioModel();
        usuarioModel.setNome(dto.nome());
        usuarioModel.setEmail(dto.email());
        usuarioModel.setSenha(dto.senha());
        usuarioModel.setTipo(dto.tipo());

        return usuarioRepository.save(usuarioModel);
    }

    public List<UsuarioResponseDTO> listarPsicologos() {
        return usuarioRepository.findByTipo(TipoUsuario.PSICOLOGO).stream()
                .map(UsuarioResponseDTO::new)
                .toList();
    }
}
