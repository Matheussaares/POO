package lista3;

public class Livro {
    private String titulo;
    private int exemplaresDisponiveis;

    public Livro(String titulo, int exemplaresDisponiveis) {
        this.titulo = titulo;
        this.exemplaresDisponiveis = exemplaresDisponiveis;
    }

    public String getTitulo() {
        return titulo;
    }

    public int getExemplaresDisponiveis() {
        return exemplaresDisponiveis;
    }

    public void emprestar() throws LivroIndisponivelException {
        if (exemplaresDisponiveis <= 0) {
            throw new LivroIndisponivelException(
                "Não há exemplares disponíveis para o livro \"" + titulo + "\"."
            );
        }
        exemplaresDisponiveis--;
        System.out.println(
            "Empréstimo realizado com sucesso para \"" + titulo +
            "\". Exemplares restantes: " + exemplaresDisponiveis
        );
    }
}