package org.example.conectamente.controller;

import org.example.conectamente.dto.AgendamentoRequestDTO;
import org.example.conectamente.dto.AgendamentoResponseDTO;
import org.example.conectamente.model.AgendamentoModel;
import org.example.conectamente.service.AgendamentoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/agendamentos")
public class AgendamentoController {

    @Autowired
    private AgendamentoService agendamentoService;

    @PostMapping
    public ResponseEntity<AgendamentoResponseDTO> agendar(@RequestBody AgendamentoRequestDTO dto) {
        AgendamentoResponseDTO response = agendamentoService.agendar(dto);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PatchMapping("/{id}/confirmar")
    public ResponseEntity<AgendamentoResponseDTO> confirmar(@PathVariable Long id) {
        AgendamentoResponseDTO response = agendamentoService.confirmarAgendamento(id);
        return ResponseEntity.ok(response);
    }

    @PatchMapping("/{id}/cancelar")
    public ResponseEntity<AgendamentoResponseDTO> cancelar(@PathVariable Long id) {
        AgendamentoResponseDTO response = agendamentoService.cancelarAgendamento(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<List<AgendamentoResponseDTO>> listarTodos() {
        return ResponseEntity.ok(agendamentoService.listarTodos());
    }

    @GetMapping("/psicologo/{psicologoId}")
    public ResponseEntity<List<AgendamentoResponseDTO>> listarPorPsicologo(@PathVariable Long psicologoId) {
        List<AgendamentoResponseDTO> response = agendamentoService.buscarPorPsicologo(psicologoId);
        return ResponseEntity.ok(response);
    }
}