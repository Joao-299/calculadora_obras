package com.example.Calculadorap.Obra_JoaoN.Torres.dto;

import java.util.List;

import com.example.Calculadorap.Obra_JoaoN.Torres.model.Parede;

public class CalculoTijoloRequest {
    private List<Parede> arestas; // As paredes
    private double alturaParede;  // Altura do cômodo/parede
    private double alturaTijolo;
    private double comprimentoTijolo;
    private double larguraTijolo;
    public List<Parede> getArestas() {
        return arestas;
    }
    public void setArestas(List<Parede> arestas) {
        this.arestas = arestas;
    }
    public double getAlturaParede() {
        return alturaParede;
    }
    public void setAlturaParede(double alturaParede) {
        this.alturaParede = alturaParede;
    }
    public double getAlturaTijolo() {
        return alturaTijolo;
    }
    public void setAlturaTijolo(double alturaTijolo) {
        this.alturaTijolo = alturaTijolo;
    }
    public double getComprimentoTijolo() {
        return comprimentoTijolo;
    }
    public void setComprimentoTijolo(double comprimentoTijolo) {
        this.comprimentoTijolo = comprimentoTijolo;
    }
    public double getLarguraTijolo() {
        return larguraTijolo;
    }
    public void setLarguraTijolo(double larguraTijolo) {
        this.larguraTijolo = larguraTijolo;
    } 
    
}
