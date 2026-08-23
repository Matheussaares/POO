public class Autor {
    String nome;
    String nacionalidade;

    // Construtor usando this
    public Autor(String nome, String nacionalidade) {
        this.nome = nome;
        this.nacionalidade = nacionalidade;
    }

    // Sobrescrita do toString() exigida pelo enunciado
    @Override
    public String toString() {
        return "Nome: " + nome + ", Nacionalidade: " + nacionalidade;
    }
}