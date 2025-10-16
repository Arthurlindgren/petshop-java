package petshop;


import java.time.LocalDate;

public class Hospedagem extends Servico {

    public Hospedagem(LocalDate data, Cliente cliente, Pet pet) {
        super("Hospedagem", 80.0, data, cliente, pet);
    }

    public void executar() {
        System.out.println("Executando hospedagem para " + pet.getNome());
    }
}

