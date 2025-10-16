package petshop;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class PacoteServicos extends Servico {
    private List<Servico> servicosInclusos = new ArrayList<>();
    private double desconto; // percentual, ex: 0.1 para 10%

    public PacoteServicos(String nome, LocalDate data, Cliente cliente, Pet pet, double desconto) {
        super(nome, 0.0, data, cliente, pet);
        this.desconto = desconto;
    }

    public void adicionarServico(Servico servico) {
        servicosInclusos.add(servico);
        preco += servico.preco;
    }

    public void executar() {
        System.out.println("Executando pacote: " + nome);
        for (Servico s : servicosInclusos) {
            s.executar();
        }
    }

    public double calcularPrecoComDesconto() {
        return preco * (1 - desconto);
    }

    // Getters
}

