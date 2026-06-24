package com.example.Calculadorap.Obra_JoaoN.Torres.dto;

import java.util.List;

import com.example.Calculadorap.Obra_JoaoN.Torres.model.Parede;

public class CalculoVolumeRequest {
    private List<Parede> arestas; // A lista de paredes
    private double alturaViga;    // A altura informada pelo usuário
    public List<Parede> getArestas() {
        return arestas;
    }
    public void setArestas(List<Parede> arestas) {
        this.arestas = arestas;
    }
    public double getAlturaViga() {
        return alturaViga;
    }
    public void setAlturaViga(double alturaViga) {
        this.alturaViga = alturaViga;
    }

   
}
