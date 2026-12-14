package br.com.petshop.model;

import java.math.BigDecimal;

public enum Porte {
    PEQUENO("1.0"), MEDIO("1.3"), GRANDE("1.6");

    private final BigDecimal fator;

    Porte(String fator) { this.fator = new BigDecimal(fator); }

    public BigDecimal fator() { return fator; }
}
