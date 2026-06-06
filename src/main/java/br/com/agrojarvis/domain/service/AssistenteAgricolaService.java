package br.com.agrojarvis.domain.service;

import br.com.agrojarvis.domain.entity.Consulta;
import br.com.agrojarvis.domain.repository.ConsultaRepository;

public class AssistenteAgricolaService {

    private final AnaliseAgricolaService analiseAgricolaService;
    private final ConsultaRepository consultaRepository;

    public AssistenteAgricolaService(
            AnaliseAgricolaService analiseAgricolaService,
            ConsultaRepository consultaRepository) {

        this.analiseAgricolaService = analiseAgricolaService;
        this.consultaRepository = consultaRepository;
    }

    public String responderConsulta(Consulta consulta) {

        if (consulta == null) {
            return "Consulta inválida.";
        }

        if (!consulta.validarConsulta()) {
            return "Pergunta inválida.";
        }

        consultaRepository.salvar(consulta);

        return analiseAgricolaService.consultarResultado(
                consulta.getTipoConsulta());
    }
}