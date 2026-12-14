package br.com.petshop.model;

public record Cliente(int id, String nome, String telefone) {
    public Cliente {
        nome = Validar.texto(nome, "Nome do cliente");
        telefone = Validar.texto(telefone, "Telefone");
    }
}
