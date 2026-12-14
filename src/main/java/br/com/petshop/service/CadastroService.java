package br.com.petshop.service;

import br.com.petshop.model.Cliente;
import br.com.petshop.model.Pet;
import br.com.petshop.model.Porte;

public class CadastroService {
    private int proximoCliente = 1;
    private int proximoPet = 1;

    public Cliente cadastrarCliente(String nome, String telefone) {
        return new Cliente(proximoCliente++, nome, telefone);
    }

    public Pet cadastrarPet(String nome, Porte porte, Cliente dono) {
        return new Pet(proximoPet++, nome, porte, dono);
    }
}
