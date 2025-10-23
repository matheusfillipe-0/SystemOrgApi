package com.example.sistemaorganizacionalApiAv2.repository;

import com.example.sistemaorganizacionalApiAv2.model.SistemaOrganizacional;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface SistemaOrganizacionalRepository extends JpaRepository<SistemaOrganizacional, Long> {
    List<SistemaOrganizacional> findByUsuarioId(Long usuarioId);
}
