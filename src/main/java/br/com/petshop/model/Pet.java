package br.com.petshop.model;

import java.util.Objects;

public record Pet(int id, String nome, Porte porte, Cliente dono) {
    public Pet {
        nome = Validar.texto(nome, "Nome do pet");
        Objects.requireNonNull(porte, "porte");
        Objects.requireNonNull(dono, "dono");
    }
}
