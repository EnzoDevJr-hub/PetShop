package br.com.petshop.repository;

import br.com.petshop.model.Agendamento;
import java.util.ArrayList;
import java.util.List;

public class AgendamentoRepositoryMemoria implements AgendamentoRepository {
    private final List<Agendamento> dados = new ArrayList<>();

    @Override
    public void salvar(Agendamento agendamento) { dados.add(agendamento); }

    @Override
    public boolean remover(int id) { return dados.removeIf(a -> a.id() == id); }

    @Override
    public List<Agendamento> listar() { return List.copyOf(dados); }
}
