package br.com.agrojarvis.domain.event;

import java.time.LocalDateTime;

public class DadosConsultados {

    private final String tipoConsulta;
    private final LocalDateTime dataHora;

    public DadosConsultados(
            String tipoConsulta,
            LocalDateTime dataHora) {

        this.tipoConsulta = tipoConsulta;
        this.dataHora = dataHora;
    }

    public String getTipoConsulta() {
        return tipoConsulta;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }
}