package br.com.agrojarvis.domain.event;

import java.time.LocalDateTime;

public class PerguntaRecebida {

    private final String pergunta;
    private final LocalDateTime dataHora;

    public PerguntaRecebida(
            String pergunta,
            LocalDateTime dataHora) {

        this.pergunta = pergunta;
        this.dataHora = dataHora;
    }

    public String getPergunta() {
        return pergunta;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }
}