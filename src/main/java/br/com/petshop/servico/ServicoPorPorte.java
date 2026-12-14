package br.com.petshop.servico;

import br.com.petshop.model.Porte;
import java.math.BigDecimal;

public record ServicoPorPorte(String nome, BigDecimal precoBase) implements Servico {
    @Override
    public BigDecimal calcularPreco(Porte porte) {
        return precoBase.multiply(porte.fator());
    }
}
