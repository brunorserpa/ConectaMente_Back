package org.example.conectamente.controller;

import org.example.conectamente.dto.UsuarioRequestDTO;
import org.example.conectamente.dto.UsuarioResponseDTO;
import org.example.conectamente.model.UsuarioModel;
import org.example.conectamente.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    @PostMapping("/cadastro")
    public ResponseEntity<UsuarioModel> cadastrar(@RequestBody UsuarioRequestDTO dto) {
        UsuarioModel novoUsuario = usuarioService.cadastrarUsuario(dto);
        return new ResponseEntity<>(novoUsuario, HttpStatus.CREATED);
    }

    @GetMapping("/profissionais")
    public ResponseEntity<List<UsuarioResponseDTO>> listarProfissionais() {
        return ResponseEntity.ok(usuarioService.listarPsicologos());
    }
}
