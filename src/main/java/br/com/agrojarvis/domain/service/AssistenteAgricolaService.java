package br.com.agrojarvis.domain.service;

import br.com.agrojarvis.domain.entity.Consulta;

public class AssistenteAgricolaService {

    private final AnaliseAgricolaService analiseAgricolaService;

    public AssistenteAgricolaService(
            AnaliseAgricolaService analiseAgricolaService) {

        this.analiseAgricolaService = analiseAgricolaService;
    }

    public String responderConsulta(Consulta consulta) {

        if (consulta == null) {
            return "Consulta inválida.";
        }

        if (!consulta.validarConsulta()) {
            return "Pergunta inválida.";
        }

        return analiseAgricolaService.consultarResultado(
                consulta.getTipoConsulta());
    }
}