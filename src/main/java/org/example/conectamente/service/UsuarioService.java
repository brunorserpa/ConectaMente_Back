package org.example.conectamente.service;

import org.example.conectamente.dto.UsuarioDTO;
import org.example.conectamente.model.UsuarioModel;
import org.example.conectamente.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    public UsuarioModel cadastrarUsuario(UsuarioDTO dto) {
        UsuarioModel usuarioModel = new UsuarioModel();
        usuarioModel.setNome(dto.getNome());
        usuarioModel.setEmail(dto.getEmail());
        usuarioModel.setSenha(dto.getSenha());
        usuarioModel.setTipo(dto.getTipo());

        return usuarioRepository.save(usuarioModel);
    }
}
