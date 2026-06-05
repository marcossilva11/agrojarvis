package br.com.agrojarvis.domain.repository;

import br.com.agrojarvis.domain.entity.Plantacao;

import java.util.List;

public interface PlantacaoRepository {
    Plantacao buscarPorId(int id);
    List<Plantacao> listarTodas();
}
