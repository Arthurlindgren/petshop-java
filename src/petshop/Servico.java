package petshop;

import java.time.LocalDate;

public abstract class Servico {
    protected String nome;
    protected double preco;
    protected LocalDate data;
    protected Cliente cliente;
    protected Pet pet;

    public Servico(String nome, double preco, LocalDate data, Cliente cliente, Pet pet) {
        this.nome = nome;
        this.preco = preco;
        this.data = data;
        this.cliente = cliente;
        this.pet = pet;
    }

    public abstract void executar();

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    public LocalDate getData() {
        return data;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public Pet getPet() {
        return pet;
    }
}
