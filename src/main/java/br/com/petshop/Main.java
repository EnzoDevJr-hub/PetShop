package br.com.petshop;

import br.com.petshop.legado.SistemaPetShopLegado;
import br.com.petshop.model.*;
import br.com.petshop.repository.AgendamentoRepositoryMemoria;
import br.com.petshop.service.*;
import br.com.petshop.servico.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Main {
    private static int falhas = 0;

    public static void main(String[] args) {
        CadastroService cadastro = new CadastroService();
        AgendaService agenda = new AgendaService(new AgendamentoRepositoryMemoria());
        Servico banho = new ServicoPorPorte("Banho", new BigDecimal("40"));
        Servico tosa = new ServicoPorPorte("Tosa", new BigDecimal("60"));
        Servico consulta = new ServicoPrecoFixo("Consulta", new BigDecimal("120"));

        Cliente ana = cadastro.cadastrarCliente("Ana", "13 99999-0000");
        Pet rex = cadastro.cadastrarPet("Rex", Porte.GRANDE, ana);
        LocalDateTime dez = LocalDateTime.of(2027, 1, 10, 10, 0);

        Agendamento a = agenda.agendar(rex, banho, dez);
        verificar("Banho porte grande custa 64", igual(a.valor(), "64"));
        verificar("Tosa porte médio custa 78", igual(tosa.calcularPreco(Porte.MEDIO), "78"));
        verificar("Consulta tem preço fixo", igual(consulta.calcularPreco(Porte.GRANDE), "120"));
        verificar("Impede horário duplicado", lanca(() -> agenda.agendar(rex, tosa, dez)));
        verificar("Impede cliente sem nome", lanca(() -> cadastro.cadastrarCliente(" ", "1")));

        agenda.agendar(rex, consulta, dez.minusHours(1));
        verificar("Agenda ordenada por horário",
                agenda.agendaDoDia(dez.toLocalDate()).get(0).servico() == consulta);
        agenda.cancelar(a.id());
        verificar("Cancelamento libera a agenda", agenda.agendaDoDia(dez.toLocalDate()).size() == 1);
        verificar("Cancelar id inexistente falha", lanca(() -> agenda.cancelar(999)));

        double antigo = new SistemaPetShopLegado().ag("Rex", 3, "banho", "10:00");
        verificar("Refatoração mantém o preço do legado", antigo == a.valor().doubleValue());

        System.out.println(falhas == 0 ? "TODOS OS TESTES PASSARAM" : falhas + " teste(s) falharam");
        if (falhas > 0) System.exit(1);
    }

    private static void verificar(String descricao, boolean ok) {
        if (!ok) falhas++;
        System.out.println((ok ? "[OK]    " : "[FALHA] ") + descricao);
    }

    private static boolean igual(BigDecimal valor, String esperado) {
        return valor.compareTo(new BigDecimal(esperado)) == 0;
    }

    private static boolean lanca(Runnable acao) {
        try {
            acao.run();
            return false;
        } catch (IllegalArgumentException | IllegalStateException e) {
            return true;
        }
    }
}
