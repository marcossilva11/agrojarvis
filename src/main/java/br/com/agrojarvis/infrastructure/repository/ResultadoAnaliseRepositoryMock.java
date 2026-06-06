package br.com.agrojarvis.infrastructure.repository;

import br.com.agrojarvis.domain.repository.ResultadoAnaliseRepository;

import java.util.HashMap;
import java.util.Map;

public class ResultadoAnaliseRepositoryMock implements ResultadoAnaliseRepository {
    private final Map<String, String> respostas;

    public ResultadoAnaliseRepositoryMock() {

        respostas = new HashMap<>();

        respostas.put(
                "VARIABILIDADE_PESTICIDAS",
                "Os registros mostram que o uso de pesticidas varia significativamente entre países e anos."
        );

        respostas.put(
                "CONCENTRACAO_GEOGRAFICA",
                "Poucos países concentram grande parte do uso total de pesticidas."
        );

        respostas.put(
                "OUTLIERS",
                "Foram identificados diversos valores extremos na base."
        );

        respostas.put(
                "ASSIMETRIA",
                "A distribuição dos dados é assimétrica à direita."
        );

        respostas.put(
                "AGRICULTURA_PRECISAO",
                "Dados agrícolas podem apoiar decisões mais eficientes."
        );

        respostas.put(
                "ECONOMIA_ESPACIAL",
                "A economia espacial fornece dados úteis para o setor agrícola."
        );

        respostas.put(
                "VARIABILIDADE_PAISES",
                "Existem diferenças relevantes entre os países analisados."
        );

        respostas.put(
                "ESTATISTICA_DESCRITIVA",
                "A estatística descritiva facilita a compreensão dos dados."
        );

        respostas.put(
                "CORRELACAO",
                "Correlação não implica causalidade."
        );

        respostas.put(
                "TOMADA_DECISAO",
                "Os dados podem apoiar decisões mais informadas."
        );
    }

    @Override
    public String buscarResposta(String tipoConsulta) {

        return respostas.getOrDefault(
                tipoConsulta,
                "Nenhuma resposta encontrada."
        );
    }
}
