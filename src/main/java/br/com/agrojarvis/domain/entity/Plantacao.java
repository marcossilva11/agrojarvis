package br.com.agrojarvis.domain.entity;

public class Plantacao {
    private int id;
    private String nome;
    private String tipo;

    public Plantacao(int id, String nome, String tipo) {
        this.id = id;
        this.nome = nome;
        this.tipo = tipo;
    }

    public void atualizarTipo(String tipo) {
        this.tipo = tipo;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getTipo() {
        return tipo;
    }
}
