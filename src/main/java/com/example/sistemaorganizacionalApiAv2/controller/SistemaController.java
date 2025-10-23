package com.example.sistemaorganizacionalApiAv2.controller;

import com.example.sistemaorganizacionalApiAv2.dto.*;
import com.example.sistemaorganizacionalApiAv2.service.SistemaService;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/sistema")
public class SistemaController {

    private final SistemaService sistemaService;

    public SistemaController(SistemaService sistemaService) {
        this.sistemaService = sistemaService;
    }

    @PostMapping
    public ResponseEntity<?> criar(@Valid @RequestBody SistemaDTO dto) {
        try {
            SistemaResponseDTO salvo = sistemaService.criar(dto);
            return ResponseEntity.status(HttpStatus.CREATED).body(salvo);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/{usuarioId}")
    public ResponseEntity<List<SistemaResponseDTO>> listar(@PathVariable Long usuarioId) {
        List<SistemaResponseDTO> lista = sistemaService.listarPorUsuario(usuarioId);
        return ResponseEntity.ok(lista);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> atualizar(@PathVariable Long id, @Valid @RequestBody SistemaDTO dto) {
        try {
            SistemaResponseDTO atualizado = sistemaService.atualizar(id, dto);
            return ResponseEntity.ok(atualizado);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deletar(@PathVariable Long id) {
        try {
            sistemaService.deletar(id);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }
}
