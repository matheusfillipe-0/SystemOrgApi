package com.example.sistemaorganizacionalApiAv2.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class SistemaOrganizacional {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Double saldoInicial;

    @ElementCollection
    private List<String> descricoes;

    @ElementCollection
    private List<Double> valores;

    @ElementCollection
    private List<Integer> quantidades;

    @ManyToOne
    @JoinColumn(name = "usuario_id")
    private Usuario usuario;

    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Double getSaldoInicial() { return saldoInicial; }
    public void setSaldoInicial(Double saldoInicial) { this.saldoInicial = saldoInicial; }

    public List<String> getDescricoes() { return descricoes; }
    public void setDescricoes(List<String> descricoes) { this.descricoes = descricoes; }

    public List<Double> getValores() { return valores; }
    public void setValores(List<Double> valores) { this.valores = valores; }

    public List<Integer> getQuantidades() { return quantidades; }
    public void setQuantidades(List<Integer> quantidades) { this.quantidades = quantidades; }

    public Usuario getUsuario() { return usuario; }
    public void setUsuario(Usuario usuario) { this.usuario = usuario; }
}
