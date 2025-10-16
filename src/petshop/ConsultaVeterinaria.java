package petshop;


import java.time.LocalDate;

public class ConsultaVeterinaria extends Servico {
    public ConsultaVeterinaria(LocalDate data, Cliente cliente, Pet pet) {
        super("Consulta Veterinária", 120.0, data, cliente, pet);
    }

    public void executar() {
        System.out.println("Executando consulta para " + pet.getNome());
    }
}
