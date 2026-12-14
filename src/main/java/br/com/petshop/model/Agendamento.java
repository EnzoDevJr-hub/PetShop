package br.com.petshop.model;

import br.com.petshop.servico.Servico;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public record Agendamento(int id, Pet pet, Servico servico, LocalDateTime dataHora) {
    public BigDecimal valor() { return servico.calcularPreco(pet.porte()); }
}
