package com.example.sistemaorganizacionalApiAv2.service;

import com.example.sistemaorganizacionalApiAv2.dto.*;
import com.example.sistemaorganizacionalApiAv2.model.Usuario;
import com.example.sistemaorganizacionalApiAv2.repository.UsuarioRepository;
import com.example.sistemaorganizacionalApiAv2.security.JwtService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class AuthService {

    private final UsuarioRepository usuarioRepo;
    private final PasswordEncoder encoder;
    private final JwtService jwtService;

    public AuthService(UsuarioRepository usuarioRepo, PasswordEncoder encoder, JwtService jwtService) {
        this.usuarioRepo = usuarioRepo;
        this.encoder = encoder;
        this.jwtService = jwtService;
    }

    public Usuario registrar(UsuarioRegistroDTO dto) throws Exception {
        if (usuarioRepo.existsByEmail(dto.getEmail()))
            throw new Exception("Email já cadastrado.");

        Usuario novo = new Usuario();
        novo.setNome(dto.getNome());
        novo.setEmail(dto.getEmail());
        novo.setSenha(encoder.encode(dto.getSenha()));

        return usuarioRepo.save(novo);
    }

    public Map<String, Object> login(UsuarioLoginDTO dto) throws Exception {
        var user = usuarioRepo.findByEmail(dto.getEmail())
                .orElseThrow(() -> new Exception("Usuário não encontrado."));

        if (!encoder.matches(dto.getSenha(), user.getSenha()))
            throw new Exception("Senha incorreta.");

        String token = jwtService.gerarToken(user.getEmail());

        Map<String, Object> resposta = new HashMap<>();
        resposta.put("id", user.getId());
        resposta.put("nome", user.getNome());
        resposta.put("token", token);

        return resposta;
    }
}
