package com.example.Calculadorap.Obra_JoaoN.Torres.bean;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.RequestScope;

import com.example.Calculadorap.Obra_JoaoN.Torres.model.Orcamento;
import com.example.Calculadorap.Obra_JoaoN.Torres.repository.OrcamentoRepository;

// Outros imports necessários (como List, ArrayList, etc)

@Component
@RequestScope
public class OrcamentoBean {
    // ... resto do seu código

    @Autowired
    private OrcamentoRepository orcamentoRepository;

    // Variáveis que vão receber o que o usuário digitar na tela
    private String nomeUsuario;
    private String numeroOrcamento;
    private double alturaViga;
    private double comprimentoParede;
    private double espessuraParede;

    private String mensagem;

    public void calcularESalvar() {
        try {
            double volumeCalculado = alturaViga * comprimentoParede * espessuraParede;

            Orcamento novoOrcamento = new Orcamento();
            novoOrcamento.setNomeUsuario(nomeUsuario);
            novoOrcamento.setNumeroOrcamento(numeroOrcamento);
            novoOrcamento.setVolumeConcretoCalculado(volumeCalculado);

            // Salva no banco de dados
            orcamentoRepository.save(novoOrcamento);

            this.mensagem = "Orçamento " + numeroOrcamento + " salvo com sucesso! Volume: " + volumeCalculado + " m³";
            
            // Limpa os campos da tela
            nomeUsuario = "";
            numeroOrcamento = "";
        } catch (Exception e) {
            this.mensagem = "Erro ao salvar: O número do orçamento já existe ou dados inválidos.";
        }
    }

    public OrcamentoRepository getOrcamentoRepository() {
        return orcamentoRepository;
    }

    public void setOrcamentoRepository(OrcamentoRepository orcamentoRepository) {
        this.orcamentoRepository = orcamentoRepository;
    }

    public String getNomeUsuario() {
        return nomeUsuario;
    }

    public void setNomeUsuario(String nomeUsuario) {
        this.nomeUsuario = nomeUsuario;
    }

    public String getNumeroOrcamento() {
        return numeroOrcamento;
    }

    public void setNumeroOrcamento(String numeroOrcamento) {
        this.numeroOrcamento = numeroOrcamento;
    }

    public double getAlturaViga() {
        return alturaViga;
    }

    public void setAlturaViga(double alturaViga) {
        this.alturaViga = alturaViga;
    }

    public double getComprimentoParede() {
        return comprimentoParede;
    }

    public void setComprimentoParede(double comprimentoParede) {
        this.comprimentoParede = comprimentoParede;
    }

    public double getEspessuraParede() {
        return espessuraParede;
    }

    public void setEspessuraParede(double espessuraParede) {
        this.espessuraParede = espessuraParede;
    }

    public String getMensagem() {
        return mensagem;
    }

    public void setMensagem(String mensagem) {
        this.mensagem = mensagem;
    }
}