package br.com.agrojarvis.domain.repository;

import br.com.agrojarvis.domain.entity.Regiao;

import java.util.List;

public interface RegiaoRepository {
    Regiao buscarPorId(int id);
    List<Regiao> listarTodas();
}
