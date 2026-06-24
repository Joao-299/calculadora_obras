package com.example.Calculadorap.Obra_JoaoN.Torres.model;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;

@Entity
public class Parede {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private double espessura;

    private double comprimento;
    
    public double getComprimento() {
        return comprimento;
    }

    public void setComprimento(double comprimento) {
        this.comprimento = comprimento;
    }

    // Relação Grafo: Uma parede liga um pilar a outro
    @ManyToOne
    private Pilar pilarOrigem;
    
    @ManyToOne
    private Pilar pilarDestino;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public double getEspessura() {
        return espessura;
    }

    public void setEspessura(double espessura) {
        this.espessura = espessura;
    }

    public Pilar getPilarOrigem() {
        return pilarOrigem;
    }

    public void setPilarOrigem(Pilar pilarOrigem) {
        this.pilarOrigem = pilarOrigem;
    }

    public Pilar getPilarDestino() {
        return pilarDestino;
    }

    public void setPilarDestino(Pilar pilarDestino) {
        this.pilarDestino = pilarDestino;
    }

    public List<Abertura> getAberturas() {
        return aberturas;
    }

    public void setAberturas(List<Abertura> aberturas) {
        this.aberturas = aberturas;
    }


    @OneToMany(cascade = CascadeType.ALL)
    private List<Abertura> aberturas;

    
}