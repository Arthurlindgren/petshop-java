package petshop;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Cliente cliente = new Cliente("João", "123456789", "joao@email.com");

        Pet pet = new Pet("Rex", "Cachorro", "Labrador", 3, 25.0);
        cliente.adicionarPet(pet);

        BanhoETosa banho = new BanhoETosa(LocalDate.now(), cliente, pet);
        banho.executar();

        ConsultaVeterinaria consulta = new ConsultaVeterinaria(LocalDate.now(), cliente, pet);
        consulta.executar();

        PacoteServicos pacote = new PacoteServicos("Pacote Básico", LocalDate.now(), cliente, pet, 0.1);
        pacote.adicionarServico(banho);
        pacote.adicionarServico(consulta);

        System.out.println("Preço do pacote com desconto: " + pacote.calcularPrecoComDesconto());

        pacote.executar();
    }
}
