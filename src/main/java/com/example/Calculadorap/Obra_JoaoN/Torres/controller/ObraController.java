package com.example.Calculadorap.Obra_JoaoN.Torres.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Calculadorap.Obra_JoaoN.Torres.dto.CalculoTijoloRequest;
import com.example.Calculadorap.Obra_JoaoN.Torres.dto.CalculoVolumeRequest;
import com.example.Calculadorap.Obra_JoaoN.Torres.service.CalculadoraService;


    @RestController
@RequestMapping("/api/obras")
public class ObraController {

    @Autowired
    private CalculadoraService calculadoraService;

    @PostMapping("/calcular-volume")
    public String calcularVolume(@RequestBody CalculoVolumeRequest request) {
        double resultado = calculadoraService.calcularVolumeBaldrame(request);
        return "O volume total de concreto para a viga baldrame é: " + resultado + " m³";
    }
    @PostMapping("/calcular-tijolos")
    public String calcularTijolos(@RequestBody CalculoTijoloRequest request) {
        double quantidade = calculadoraService.calcularQuantidadeTijolos(request);
        
        // Usamos Math.ceil para arredondar para cima (não dá pra comprar meio tijolo)
        long quantidadeArredondada = (long) Math.ceil(quantidade);
        
        return "A quantidade estimada de tijolos é: " + quantidadeArredondada + " unidades";
    }
}

