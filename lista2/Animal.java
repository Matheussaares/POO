package lista2;

import java.util.ArrayList;

public class Animal {
    protected long id;
    protected String nome;
    protected int idade;
    protected double peso;
    protected ArrayList<String> habilidades;

    // Construtor da superclasse Animal
    public Animal(long id, String nome, int idade, double peso) {
        this.id = id;
        this.nome = nome;
        this.idade = idade;
        this.peso = peso;
        this.habilidades = new ArrayList<>();
    }

    // Método emitirSom base
    public String emitirSom() {
        return "som desconhecido";
    }

    // Método para testar habilidade
    public String realizarHabilidade(String habilidade) {
        if (this.habilidades.contains(habilidade)) {
            return this.nome + " consegue " + habilidade;
        } else {
            return this.nome + " não consegue " + habilidade;
        }
    }

    // Métodos Get
    public long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }

    public double getPeso() {
        return peso;
    }

    public ArrayList<String> getHabilidades() {
        return habilidades;
    }
}