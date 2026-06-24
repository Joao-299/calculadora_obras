package com.example.Calculadorap.Obra_JoaoN.Torres.service;

import org.springframework.stereotype.Service;

import com.example.Calculadorap.Obra_JoaoN.Torres.dto.CalculoTijoloRequest;
import com.example.Calculadorap.Obra_JoaoN.Torres.dto.CalculoVolumeRequest;
import com.example.Calculadorap.Obra_JoaoN.Torres.model.Parede;

@Service
public class CalculadoraService {

    public double calcularVolumeBaldrame(CalculoVolumeRequest request) {
        double volumeTotal = 0.0;

        // Percorre todas as arestas (paredes) da lista
        for (Parede parede : request.getArestas()) {
            // Volume = Largura (espessura) * Comprimento * Altura
            double volumeParede = parede.getEspessura() * parede.getComprimento() * request.getAlturaViga();
            volumeTotal += volumeParede;
        }

        return volumeTotal;
    }
    public double calcularQuantidadeTijolos(CalculoTijoloRequest request) {
        double areaTotalParedes = 0.0;

        for (Parede parede : request.getArestas()) {
            // Área base da parede
            double areaParede = parede.getComprimento() * request.getAlturaParede();

            // Descontar portas e janelas (se a parede tiver)
            if (parede.getAberturas() != null) {
                for (var abertura : parede.getAberturas()) {
                    areaParede -= (abertura.getAltura() * abertura.getComprimento());
                }
            }
            areaTotalParedes += areaParede;
        }

        // Área da face do tijolo (assumindo que as medidas inseridas serão em metros)
        double areaTijolo = request.getAlturaTijolo() * request.getComprimentoTijolo();

        // Quantidade = Área total útil das paredes dividida pela área de um tijolo
        return areaTotalParedes / areaTijolo;
    }
}
