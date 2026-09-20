package lista2;

import java.util.ArrayList;

public class Zoologico {
    private ArrayList<Animal> animais;

    public Zoologico() {
        this.animais = new ArrayList<>();
    }

    // Adiciona um animal garantindo que o ID é único
    public boolean adicionarAnimal(Animal animal) {
        // Verifica se já existe um animal com o mesmo ID
        for (Animal a : animais) {
            if (a.getId() == animal.getId()) {
                return false; // ID já cadastrado
            }
        }
        animais.add(animal);
        return true;
    }

    // Retorna a lista contendo todos os animais
    public ArrayList<Animal> listarAnimais() {
        return animais;
    }

    // Procura um animal pelo ID
    public Animal buscarAnimal(long id) {
        for (Animal a : animais) {
            if (a.getId() == id) {
                return a;
            }
        }
        return null; // Não encontrado
    }

    // Remove o animal pelo ID especificado
    public boolean removerAnimal(long id) {
        Animal animal = buscarAnimal(id);
        if (animal != null) {
            animais.remove(animal);
            return true;
        }
        return false;
    }
}