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
                "A análise identificou uma grande variação no uso de pesticidas entre os países e períodos avaliados. Enquanto algumas regiões apresentam consumo relativamente baixo, outras registram volumes muito superiores, indicando comportamentos agrícolas bastante distintos."
        );

        respostas.put(
                "CONCENTRACAO_GEOGRAFICA",
                "Os dados mostram que o uso de pesticidas não está distribuído de forma uniforme. Um pequeno grupo de países concentra uma parcela significativa do consumo total, enquanto a maioria apresenta níveis mais moderados."
        );

        respostas.put(
                "OUTLIERS",
                "A análise detectou registros com valores muito acima do padrão observado na maior parte da base. Esses casos merecem atenção, pois podem influenciar significativamente indicadores como média e desvio padrão."
        );

        respostas.put(
                "ASSIMETRIA",
                "Os resultados indicam uma distribuição assimétrica, caracterizada por muitos registros com valores menores e poucos casos com valores extremamente elevados. Esse comportamento sugere a presença de uma concentração de observações em faixas inferiores."
        );

        respostas.put(
                "AGRICULTURA_PRECISAO",
                "Os padrões identificados reforçam o potencial da agricultura de precisão. O uso estratégico dos dados pode auxiliar na otimização de recursos, reduzindo desperdícios e apoiando decisões mais eficientes no campo."
        );

        respostas.put(
                "ECONOMIA_ESPACIAL",
                "Tecnologias espaciais, como satélites e sistemas de observação da Terra, podem complementar análises agrícolas ao fornecer informações atualizadas sobre condições ambientais, produtividade e uso do solo."
        );

        respostas.put(
                "VARIABILIDADE_PAISES",
                "A comparação entre os países analisados revela diferenças significativas nos indicadores agrícolas. Esses resultados sugerem que fatores locais e características regionais influenciam diretamente os padrões observados."
        );

        respostas.put(
                "ESTATISTICA_DESCRITIVA",
                "A aplicação de técnicas de estatística descritiva permitiu resumir grandes volumes de informação em indicadores mais simples, facilitando a identificação de padrões e tendências presentes nos dados."
        );

        respostas.put(
                "CORRELACAO",
                "Embora algumas variáveis apresentem associação estatística, os resultados não permitem concluir relações de causa e efeito. As evidências devem ser interpretadas como indícios de comportamento e não como comprovação causal."
        );

        respostas.put(
                "TOMADA_DECISAO",
                "As análises realizadas demonstram como o uso de dados pode apoiar processos de planejamento e monitoramento. As informações obtidas servem como suporte para decisões mais embasadas em ambientes agrícolas e tecnológicos."
        );
    }

    @Override
    public String buscarResposta(String tipoConsulta) {

        return respostas.getOrDefault(
                tipoConsulta,
                "Nenhuma análise foi encontrada para a consulta informada."
        );
    }
}