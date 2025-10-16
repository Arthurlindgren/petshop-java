package petshop;

import java.time.LocalDate;

public class Adestramento extends Servico {

    public Adestramento(LocalDate data, Cliente cliente, Pet pet) {
        super("Adestramento", 100.0, data, cliente, pet);
    }

    public void executar() {
        System.out.println("Executando adestramento para " + pet.getNome());
    }
}

