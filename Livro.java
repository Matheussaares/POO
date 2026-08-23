public class Livro {
    String titulo;
    int anoPublicacao;
    Autor autor; // Associação: o livro possui um objeto Autor

    // Construtor recebendo a associação
    public Livro(String titulo, int anoPublicacao, Autor autor) {
        this.titulo = titulo;
        this.anoPublicacao = anoPublicacao;
        this.autor = autor;
    }

    // Sobrescrita do toString() chamando o toString() do autor associado
    @Override
    public String toString() {
        return "Título: " + titulo + " | Ano de Publicação: " + anoPublicacao + " | " + autor.toString();
    }
}