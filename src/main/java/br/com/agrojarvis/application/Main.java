package br.com.agrojarvis.application;

import br.com.agrojarvis.domain.entity.Consulta;
import br.com.agrojarvis.domain.repository.ConsultaRepository;
import br.com.agrojarvis.domain.repository.ResultadoAnaliseRepository;
import br.com.agrojarvis.domain.service.AnaliseAgricolaService;
import br.com.agrojarvis.domain.service.AssistenteAgricolaService;
import br.com.agrojarvis.infrastructure.repository.ConsultaRepositoryMock;
import br.com.agrojarvis.infrastructure.repository.ResultadoAnaliseRepositoryMock;

import java.time.LocalDateTime;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        ResultadoAnaliseRepository resultadoRepository =
                new ResultadoAnaliseRepositoryMock();

        ConsultaRepository consultaRepository =
                new ConsultaRepositoryMock();

        AnaliseAgricolaService analiseAgricolaService =
                new AnaliseAgricolaService(
                        resultadoRepository);

        AssistenteAgricolaService assistenteAgricolaService =
                new AssistenteAgricolaService(
                        analiseAgricolaService,
                        consultaRepository);

        Scanner scanner = new Scanner(System.in);

        int opcao;

        do {

            System.out.println("\n=================================");
            System.out.println("         AGROJARVIS");
            System.out.println("=================================");
            System.out.println("1 - Variabilidade de pesticidas");
            System.out.println("2 - Concentração geográfica");
            System.out.println("3 - Valores extremos (Outliers)");
            System.out.println("4 - Distribuição assimétrica");
            System.out.println("5 - Agricultura de precisão");
            System.out.println("6 - Economia espacial");
            System.out.println("7 - Variabilidade entre países");
            System.out.println("8 - Estatística descritiva");
            System.out.println("9 - Correlação");
            System.out.println("10 - Tomada de decisão");
            System.out.println("0 - Encerrar");

            System.out.print("\nEscolha uma opção: ");

            opcao = scanner.nextInt();

            if (opcao == 0) {
                System.out.println("\nEncerrando AgroJARVIS...");
                break;
            }

            String tipoConsulta = obterTipoConsulta(opcao);

            Consulta consulta = new Consulta(
                    opcao,
                    "Consulta AgroJARVIS",
                    tipoConsulta,
                    LocalDateTime.now()
            );

            String resposta =
                    assistenteAgricolaService
                            .responderConsulta(consulta);

            System.out.println("\nResposta:");
            System.out.println(resposta);

        } while (true);

        scanner.close();
    }

    private static String obterTipoConsulta(int opcao) {

        return switch (opcao) {

            case 1 -> "VARIABILIDADE_PESTICIDAS";

            case 2 -> "CONCENTRACAO_GEOGRAFICA";

            case 3 -> "OUTLIERS";

            case 4 -> "ASSIMETRIA";

            case 5 -> "AGRICULTURA_PRECISAO";

            case 6 -> "ECONOMIA_ESPACIAL";

            case 7 -> "VARIABILIDADE_PAISES";

            case 8 -> "ESTATISTICA_DESCRITIVA";

            case 9 -> "CORRELACAO";

            case 10 -> "TOMADA_DECISAO";

            default -> "";
        };
    }
}