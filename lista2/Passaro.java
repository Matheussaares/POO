package lista2;

public class Passaro extends Animal {

    public Passaro(long id, String nome, int idade, double peso) {
        super(id, nome, idade, peso);
        this.habilidades.add("voar"); // Habilidade específica do pássaro
    }

    @Override
    public String emitirSom() {
        return "piu";
    }
}