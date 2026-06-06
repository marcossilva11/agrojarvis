package br.com.agrojarvis.domain.service;

import br.com.agrojarvis.domain.entity.Consulta;
import br.com.agrojarvis.domain.event.DadosConsultados;
import br.com.agrojarvis.domain.event.PerguntaRecebida;
import br.com.agrojarvis.domain.event.RespostaGerada;
import br.com.agrojarvis.domain.repository.ConsultaRepository;

import java.time.LocalDateTime;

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

        PerguntaRecebida perguntaRecebida =
                new PerguntaRecebida(
                        consulta.getPergunta(),
                        consulta.getDataHora());

        System.out.println("[EVENTO] PerguntaRecebida");

        DadosConsultados dadosConsultados =
                new DadosConsultados(
                        consulta.getTipoConsulta(),
                        LocalDateTime.now());

        System.out.println("[EVENTO] DadosConsultados");

        String resposta =
                analiseAgricolaService.consultarResultado(
                        consulta.getTipoConsulta());

        RespostaGerada respostaGerada =
                new RespostaGerada(
                        resposta,
                        LocalDateTime.now());

        System.out.println("[EVENTO] RespostaGerada");

        return resposta;
    }
}