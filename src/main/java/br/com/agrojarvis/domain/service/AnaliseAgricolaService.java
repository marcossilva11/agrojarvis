package br.com.agrojarvis.domain.service;

import br.com.agrojarvis.domain.repository.ResultadoAnaliseRepository;

public class AnaliseAgricolaService {

    private final ResultadoAnaliseRepository resultadoRepository;

    public AnaliseAgricolaService(
            ResultadoAnaliseRepository resultadoRepository) {

        this.resultadoRepository = resultadoRepository;
    }

    public String consultarResultado(String tipoConsulta) {

        if (tipoConsulta == null || tipoConsulta.isBlank()) {
            return "Tipo de consulta inválido.";
        }

        return resultadoRepository.buscarResposta(tipoConsulta);
    }
}