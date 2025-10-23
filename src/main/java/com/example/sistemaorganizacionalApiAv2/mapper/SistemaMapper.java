package com.example.sistemaorganizacionalApiAv2.mapper;

import com.example.sistemaorganizacionalApiAv2.dto.SistemaResponseDTO;
import com.example.sistemaorganizacionalApiAv2.model.SistemaOrganizacional;

public class SistemaMapper {

    public static SistemaResponseDTO toDTO(SistemaOrganizacional entidade) {
        SistemaResponseDTO dto = new SistemaResponseDTO();
        dto.setId(entidade.getId());
        dto.setSaldoInicial(entidade.getSaldoInicial());
        dto.setDescricoes(entidade.getDescricoes());
        dto.setValores(entidade.getValores());
        dto.setQuantidades(entidade.getQuantidades());
        dto.setUsuarioId(entidade.getUsuario().getId());
        return dto;
    }
}
