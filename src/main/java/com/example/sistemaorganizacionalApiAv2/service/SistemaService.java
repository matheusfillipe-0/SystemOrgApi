package com.example.sistemaorganizacionalApiAv2.service;

import com.example.sistemaorganizacionalApiAv2.dto.*;
import com.example.sistemaorganizacionalApiAv2.mapper.SistemaMapper;
import com.example.sistemaorganizacionalApiAv2.model.SistemaOrganizacional;
import com.example.sistemaorganizacionalApiAv2.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.*;

@Service
public class SistemaService {

    private final SistemaOrganizacionalRepository sistemaRepo;
    private final UsuarioRepository usuarioRepo;

    public SistemaService(SistemaOrganizacionalRepository sistemaRepo, UsuarioRepository usuarioRepo) {
        this.sistemaRepo = sistemaRepo;
        this.usuarioRepo = usuarioRepo;
    }

    @Transactional
    public SistemaResponseDTO criar(SistemaDTO dto) throws Exception {
        var usuario = usuarioRepo.findById(dto.getUsuarioId())
                .orElseThrow(() -> new Exception("Usuário não encontrado."));

        SistemaOrganizacional sistema = new SistemaOrganizacional();
        sistema.setUsuario(usuario);
        sistema.setSaldoInicial(dto.getSaldoInicial());
        sistema.setDescricoes(dto.getDescricoes());
        sistema.setValores(dto.getValores());
        sistema.setQuantidades(dto.getQuantidades());

        SistemaOrganizacional salvo = sistemaRepo.save(sistema);
        return SistemaMapper.toDTO(salvo);
    }

    public List<SistemaResponseDTO> listarPorUsuario(Long usuarioId) {
        return sistemaRepo.findByUsuarioId(usuarioId)
                .stream()
                .map(SistemaMapper::toDTO)
                .toList();
    }

    @Transactional
    public SistemaResponseDTO atualizar(Long id, SistemaDTO dto) throws Exception {
        SistemaOrganizacional existente = sistemaRepo.findById(id)
                .orElseThrow(() -> new Exception("Registro não encontrado."));

        existente.setSaldoInicial(dto.getSaldoInicial());
        existente.setDescricoes(dto.getDescricoes());
        existente.setValores(dto.getValores());
        existente.setQuantidades(dto.getQuantidades());

        SistemaOrganizacional atualizado = sistemaRepo.save(existente);
        return SistemaMapper.toDTO(atualizado);
    }

    public void deletar(Long id) throws Exception {
        if (!sistemaRepo.existsById(id))
            throw new Exception("Registro não encontrado.");
        sistemaRepo.deleteById(id);
    }
}
