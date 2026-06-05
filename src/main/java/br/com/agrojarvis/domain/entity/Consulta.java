package br.com.agrojarvis.domain.entity;

import java.time.LocalDateTime;

public class Consulta {
    private int id;
    private String pergunta;
    private String tipoConsulta;
    private LocalDateTime dataHora;

    public Consulta(int id, String pergunta, String tipoConsulta, LocalDateTime dataHora) {
        this.id = id;
        this.pergunta = pergunta;
        this.tipoConsulta = tipoConsulta;
        this.dataHora = dataHora;
    }

    public boolean validarConsulta(){
        return pergunta != null && !pergunta.isBlank();
    }

    // Getters

    public int getId() {
        return id;
    }

    public String getPergunta() {
        return pergunta;
    }

    public String getTipoConsulta() {
        return tipoConsulta;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }
}
