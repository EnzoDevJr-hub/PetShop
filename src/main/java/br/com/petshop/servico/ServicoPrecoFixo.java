package br.com.petshop.servico;

import br.com.petshop.model.Porte;
import java.math.BigDecimal;

public record ServicoPrecoFixo(String nome, BigDecimal preco) implements Servico {
    @Override
    public BigDecimal calcularPreco(Porte porte) { return preco; }
}
