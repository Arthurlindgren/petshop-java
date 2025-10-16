package petshop;

import java.util.ArrayList;
import java.util.List;

public class Cliente {
    private List<Pet> pets = new ArrayList<>();

    public Cliente(String nome, String telefone, String email) {
    }

    public void adicionarPet(Pet pet) {
        pets.add(pet);
    }

    public void removerPet(Pet pet) {
        pets.remove(pet);
    }

    public List<Pet> getPets() {
        return pets;
    }

    // Getters e Setters
}
