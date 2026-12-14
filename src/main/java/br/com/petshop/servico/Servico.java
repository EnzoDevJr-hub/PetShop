package br.com.petshop.servico;

import br.com.petshop.model.Porte;
import java.math.BigDecimal;

/** Strategy: cada serviço define o próprio cálculo de preço. */
public interface Servico {
    String nome();
    BigDecimal calcularPreco(Porte porte);
}
