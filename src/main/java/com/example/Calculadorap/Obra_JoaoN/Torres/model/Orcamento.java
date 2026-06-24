package com.example.Calculadorap.Obra_JoaoN.Torres.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Orcamento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    
    @Column(unique = true, nullable = false)
    private String numeroOrcamento; 

    
    @Column(nullable = false)
    private String nomeUsuario;

    private double volumeConcretoCalculado;
    private long quantidadeTijolosCalculada;
    private LocalDateTime dataSolicitacao = LocalDateTime.now();
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getNumeroOrcamento() {
        return numeroOrcamento;
    }
    public void setNumeroOrcamento(String numeroOrcamento) {
        this.numeroOrcamento = numeroOrcamento;
    }
    public String getNomeUsuario() {
        return nomeUsuario;
    }
    public void setNomeUsuario(String nomeUsuario) {
        this.nomeUsuario = nomeUsuario;
    }
    public double getVolumeConcretoCalculado() {
        return volumeConcretoCalculado;
    }
    public void setVolumeConcretoCalculado(double volumeConcretoCalculado) {
        this.volumeConcretoCalculado = volumeConcretoCalculado;
    }
    public long getQuantidadeTijolosCalculada() {
        return quantidadeTijolosCalculada;
    }
    public void setQuantidadeTijolosCalculada(long quantidadeTijolosCalculada) {
        this.quantidadeTijolosCalculada = quantidadeTijolosCalculada;
    }
    public LocalDateTime getDataSolicitacao() {
        return dataSolicitacao;
    }
    public void setDataSolicitacao(LocalDateTime dataSolicitacao) {
        this.dataSolicitacao = dataSolicitacao;
    }

}