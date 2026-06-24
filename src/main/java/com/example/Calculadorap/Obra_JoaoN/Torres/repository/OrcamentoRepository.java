package com.example.Calculadorap.Obra_JoaoN.Torres.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.Calculadorap.Obra_JoaoN.Torres.model.Orcamento;

@Repository
public interface OrcamentoRepository extends JpaRepository<Orcamento, Long> {
    
    List<Orcamento> findByNumeroOrcamentoOrNomeUsuario(String numeroOrcamento, String nomeUsuario);
}