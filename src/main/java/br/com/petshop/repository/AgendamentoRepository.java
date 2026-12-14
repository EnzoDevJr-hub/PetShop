package br.com.petshop.repository;

import br.com.petshop.model.Agendamento;
import java.util.List;

public interface AgendamentoRepository {
    void salvar(Agendamento agendamento);
    boolean remover(int id);
    List<Agendamento> listar();
}
