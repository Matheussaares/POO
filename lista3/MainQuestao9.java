package lista3;

public class MainQuestao9 {
    public static void main(String[] args) {
        Livro livro = new Livro("Clean Code", 2);

        for (int i = 1; i <= 3; i++) {
            System.out.println("Tentativa de empréstimo #" + i + ":");
            try {
                livro.emprestar();
            } catch (LivroIndisponivelException e) {
                System.out.println("Falha no empréstimo: " + e.getMessage());
            }
        }
    }
}