package br.com.petshop.service;

import br.com.petshop.model.Agendamento;
import br.com.petshop.model.Pet;
import br.com.petshop.repository.AgendamentoRepository;
import br.com.petshop.servico.Servico;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;

public class AgendaService {
    private final AgendamentoRepository repositorio;
    private int proximoId = 1;

    public AgendaService(AgendamentoRepository repositorio) {
        this.repositorio = repositorio;
    }

    public Agendamento agendar(Pet pet, Servico servico, LocalDateTime dataHora) {
        validarHorarioLivre(dataHora);
        Agendamento novo = new Agendamento(proximoId++, pet, servico, dataHora);
        repositorio.salvar(novo);
        return novo;
    }

    public void cancelar(int id) {
        if (!repositorio.remover(id)) {
            throw new IllegalArgumentException("Agendamento não encontrado: " + id);
        }
    }

    public List<Agendamento> agendaDoDia(LocalDate dia) {
        return repositorio.listar().stream()
                .filter(a -> a.dataHora().toLocalDate().equals(dia))
                .sorted(Comparator.comparing(Agendamento::dataHora))
                .toList();
    }

    private void validarHorarioLivre(LocalDateTime dataHora) {
        boolean ocupado = repositorio.listar().stream()
                .anyMatch(a -> a.dataHora().equals(dataHora));
        if (ocupado) {
            throw new IllegalStateException("Horário já ocupado: " + dataHora);
        }
    }
}
