package br.com.agrojarvis.domain.entity;

import br.com.agrojarvis.domain.valueobject.CondicaoClimatica;

public class RegistroAgricola {
    private int id;
    private int ano;
    private Double produtividade;
    private Double quantidadePesticidas;
    private Plantacao plantacao;
    private Regiao regiao;
    private CondicaoClimatica condicaoClimatica;

    public RegistroAgricola(int id, int ano, Double produtividade, Double quantidadePesticidas, Plantacao plantacao, Regiao regiao, CondicaoClimatica condicaoClimatica) {
        this.id = id;
        this.ano = ano;
        this.produtividade = produtividade;
        this.quantidadePesticidas = quantidadePesticidas;
        this.plantacao = plantacao;
        this.regiao = regiao;
        this.condicaoClimatica = condicaoClimatica;
    }

    public boolean possuiDadosValidos(){
        return produtividade > 0 && quantidadePesticidas > 0 && condicaoClimatica.validarCondicoes();
    }

    // Getters


    public int getId() {
        return id;
    }

    public int getAno() {
        return ano;
    }

    public Double getProdutividade() {
        return produtividade;
    }

    public Double getQuantidadePesticidas() {
        return quantidadePesticidas;
    }

    public Plantacao getPlantacao() {
        return plantacao;
    }

    public Regiao getRegiao() {
        return regiao;
    }

    public CondicaoClimatica getCondicaoClimatica() {
        return condicaoClimatica;
    }
}
