package lista2;

public class Gato extends Animal {

    public Gato(long id, String nome, int idade, double peso) {
        super(id, nome, idade, peso);
        this.habilidades.add("agilidade"); // Habilidade específica do gato
    }

    @Override
    public String emitirSom() {
        return "miau";
    }
}