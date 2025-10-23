package com.example.sistemaorganizacionalApiAv2.dto;

import jakarta.validation.constraints.NotNull;
import java.util.List;

public class SistemaDTO {

    @NotNull(message = "O saldo inicial é obrigatório.")
    private Double saldoInicial;

    private List<String> descricoes;
    private List<Double> valores;
    private List<Integer> quantidades;

    @NotNull(message = "O ID do usuário é obrigatório.")
    private Long usuarioId;


    public Double getSaldoInicial() { return saldoInicial; }
    public void setSaldoInicial(Double saldoInicial) { this.saldoInicial = saldoInicial; }

    public List<String> getDescricoes() { return descricoes; }
    public void setDescricoes(List<String> descricoes) { this.descricoes = descricoes; }

    public List<Double> getValores() { return valores; }
    public void setValores(List<Double> valores) { this.valores = valores; }

    public List<Integer> getQuantidades() { return quantidades; }
    public void setQuantidades(List<Integer> quantidades) { this.quantidades = quantidades; }

    public Long getUsuarioId() { return usuarioId; }
    public void setUsuarioId(Long usuarioId) { this.usuarioId = usuarioId; }
}
