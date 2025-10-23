package com.example.sistemaorganizacionalApiAv2.controller;

import com.example.sistemaorganizacionalApiAv2.dto.*;
import com.example.sistemaorganizacionalApiAv2.model.Usuario;
import com.example.sistemaorganizacionalApiAv2.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<?> registrar(@Valid @RequestBody UsuarioRegistroDTO dto) {
        try {
            Usuario novo = authService.registrar(dto);
            novo.setSenha(null); // não devolver a senha
            return ResponseEntity.ok(novo);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody UsuarioLoginDTO dto) {
        try {
            Map<String, Object> resposta = authService.login(dto);
            return ResponseEntity.ok(resposta);
        } catch (Exception e) {
            return ResponseEntity.status(401).body(e.getMessage());
        }
    }
}
