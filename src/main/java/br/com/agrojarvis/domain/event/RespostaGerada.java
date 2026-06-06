package br.com.agrojarvis.domain.event;

import java.time.LocalDateTime;

public class RespostaGerada {

    private final String resposta;
    private final LocalDateTime dataHora;

    public RespostaGerada(
            String resposta,
            LocalDateTime dataHora) {

        this.resposta = resposta;
        this.dataHora = dataHora;
    }

    public String getResposta() {
        return resposta;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }
}