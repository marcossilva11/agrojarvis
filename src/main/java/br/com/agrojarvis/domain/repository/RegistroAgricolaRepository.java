package br.com.agrojarvis.domain.repository;

import br.com.agrojarvis.domain.entity.RegistroAgricola;

import java.util.List;

public interface RegistroAgricolaRepository {
    List<RegistroAgricola> listarTodas();
    List<RegistroAgricola> buscarPorPlantacao(String nomePlantacao);
    List<RegistroAgricola> buscarPorRegiao(String nomeRegiao);
}
