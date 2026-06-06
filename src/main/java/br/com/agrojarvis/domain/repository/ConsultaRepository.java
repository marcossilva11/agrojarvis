package br.com.agrojarvis.domain.repository;

import br.com.agrojarvis.domain.entity.Consulta;

import java.util.List;

public interface ConsultaRepository {

    void salvar(Consulta consulta);

    List<Consulta> listarConsultas();

}