package petshop;

import java.time.LocalDate;

public class BanhoETosa extends Servico {
    public BanhoETosa(LocalDate data, Cliente cliente, Pet pet) {
        super("Banho e Tosa", 50.0, data, cliente, pet);
    }

    
    public void executar() {
        System.out.println("Executando banho e tosa para " + pet.getNome());
    }
}
