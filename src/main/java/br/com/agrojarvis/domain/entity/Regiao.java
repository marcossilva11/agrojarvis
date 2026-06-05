package br.com.agrojarvis.domain.entity;

public class Regiao {
    private int id;
    private String nome;

    public Regiao(int id, String nome) {
        this.id = id;
        this.nome = nome;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }
}
