package org.example.conectamente.controller;

import org.example.conectamente.model.EspecialidadeModel;
import org.example.conectamente.repository.EspecialidadeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/especialidades")
public class EspecialidadeController {

    @Autowired
    private EspecialidadeRepository especialidadeRepository;

    @PostMapping
    public ResponseEntity<EspecialidadeModel> criar(@RequestBody EspecialidadeModel especialidade) {
        EspecialidadeModel nova = especialidadeRepository.save(especialidade);
        return new ResponseEntity<>(nova, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<EspecialidadeModel>> listar() {
        return ResponseEntity.ok(especialidadeRepository.findAll());
    }
}