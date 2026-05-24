package org.example.conectamente.service;

import jakarta.transaction.Transactional;
import org.example.conectamente.dto.UsuarioRequestDTO;
import org.example.conectamente.dto.UsuarioResponseDTO;
import org.example.conectamente.enums.TipoUsuario;
import org.example.conectamente.model.DadosPsicologoModel;
import org.example.conectamente.model.EspecialidadeModel;
import org.example.conectamente.model.UsuarioModel;
import org.example.conectamente.repository.EspecialidadeRepository;
import org.example.conectamente.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private EspecialidadeRepository  especialidadeRepository;

    @Transactional
    public UsuarioResponseDTO cadastrarUsuario(UsuarioRequestDTO dto) {
        UsuarioModel usuario = new UsuarioModel();
        usuario.setNome(dto.nome());
        usuario.setEmail(dto.email());
        usuario.setSenha(dto.senha());
        usuario.setTipo(dto.tipo());

        if (dto.tipo() == TipoUsuario.PSICOLOGO) {
            DadosPsicologoModel dadosPsi = new DadosPsicologoModel();
            dadosPsi.setCrp(dto.crp());
            dadosPsi.setBiografia(dto.biografia());
            dadosPsi.setPreco(dto.preco());
            dadosPsi.setUsuario(usuario);

            if (dto.especialidadesIds() != null && !dto.especialidadesIds().isEmpty()) {
                List<EspecialidadeModel> especialidades = especialidadeRepository.findAllById(dto.especialidadesIds());
                dadosPsi.setEspecialidades(especialidades);
            }

            usuario.setDadosPsicologo(dadosPsi);
        }

        UsuarioModel usuarioSalvo = usuarioRepository.save(usuario);
        return new UsuarioResponseDTO(usuarioSalvo);
    }

    public List<UsuarioResponseDTO> listarPsicologos() {
        List<UsuarioModel> usuarios = usuarioRepository.findByTipo(TipoUsuario.PSICOLOGO);
        return usuarios.stream().map(UsuarioResponseDTO::new).toList();
    }

    public UsuarioResponseDTO buscarPorId(Long id) {
        UsuarioModel usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado com o ID: " + id));
        return new UsuarioResponseDTO(usuario);
    }
}