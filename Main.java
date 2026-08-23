public class Main {
    public static void main(String[] args) {
        // Caso 1
        Autor autor1 = new Autor("George Orwell", "Britânico");
        Livro livro1 = new Livro("1984", 1949, autor1);

        // Caso 2
        Autor autor2 = new Autor("Machado de Assis", "Brasileiro");
        Livro livro2 = new Livro("Dom Casmurro", 1899, autor2);

        // Exibindo diretamente os objetos com System.out.println()
        System.out.println(livro1);
        System.out.println(livro2);
    }
}