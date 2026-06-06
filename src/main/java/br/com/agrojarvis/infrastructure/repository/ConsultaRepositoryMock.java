package br.com.agrojarvis.infrastructure.repository;

import br.com.agrojarvis.domain.entity.Consulta;
import br.com.agrojarvis.domain.repository.ConsultaRepository;

import java.util.ArrayList;
import java.util.List;

public class ConsultaRepositoryMock
        implements ConsultaRepository {

    private final List<Consulta> consultas;

    public ConsultaRepositoryMock() {
        this.consultas = new ArrayList<>();
    }

    @Override
    public void salvar(Consulta consulta) {

        consultas.add(consulta);
    }

    @Override
    public List<Consulta> listarConsultas() {

        return consultas;
    }
}